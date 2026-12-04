package com.estateagent.app.util

import android.content.ClipData
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import com.estateagent.app.data.local.AppDatabase
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream
import javax.inject.Inject
import javax.inject.Singleton

/** One zip file = database + all property photos/videos. Save it to Google Drive from the file picker for a cloud backup. */
@Singleton
class BackupManager @Inject constructor(@ApplicationContext private val ctx: Context, private val db: AppDatabase) {
    suspend fun backupTo(uri: Uri) = withContext(Dispatchers.IO) {
        db.openHelper.writableDatabase.query("PRAGMA wal_checkpoint(FULL)").use { it.moveToFirst() }
        val out = ctx.contentResolver.openOutputStream(uri) ?: error("Could not open the destination")
        ZipOutputStream(out.buffered()).use { zip ->
            zip.putNextEntry(ZipEntry("estate.db"))
            ctx.getDatabasePath("estate.db").inputStream().use { it.copyTo(zip) }
            zip.closeEntry()
            File(ctx.filesDir, "media").listFiles()?.forEach { f ->
                zip.putNextEntry(ZipEntry("media/${f.name}"))
                f.inputStream().use { it.copyTo(zip) }
                zip.closeEntry()
            }
        }
    }

    /** Replaces all current data. The app must be restarted afterwards. */
    suspend fun restoreFrom(uri: Uri) = withContext(Dispatchers.IO) {
        val tmp = File(ctx.cacheDir, "restore.db")
        val mediaDir = File(ctx.filesDir, "media").apply { mkdirs() }
        var foundDb = false
        val input = ctx.contentResolver.openInputStream(uri) ?: error("Could not read the file")
        ZipInputStream(input.buffered()).use { zip ->
            var e = zip.nextEntry
            while (e != null) {
                if (e.name == "estate.db") { tmp.outputStream().use { zip.copyTo(it) }; foundDb = true }
                else if (e.name.startsWith("media/") && !e.isDirectory) File(mediaDir, File(e.name).name).outputStream().use { zip.copyTo(it) }
                zip.closeEntry()
                e = zip.nextEntry
            }
        }
        if (!foundDb) error("This is not an Estate Agent backup")
        val header = ByteArray(15)
        tmp.inputStream().use { it.read(header) }
        if (String(header, Charsets.US_ASCII) != "SQLite format 3") error("The backup file is damaged")
        db.close()
        val dbFile = ctx.getDatabasePath("estate.db")
        File(dbFile.path + "-wal").delete(); File(dbFile.path + "-shm").delete()
        tmp.copyTo(dbFile, overwrite = true)
        tmp.delete()
    }
}

object CsvExport {
    private fun esc(s: String) = if (s.any { it == ',' || it == '"' || it == '\n' }) "\"" + s.replace("\"", "\"\"") + "\"" else s
    fun csv(rows: List<List<String>>) = rows.joinToString("\n") { r -> r.joinToString(",") { esc(it) } }

    /** [files] = file name -> csv text. Opens the share sheet (Drive, email, WhatsApp...). */
    fun share(ctx: Context, files: Map<String, String>) {
        val dir = File(ctx.cacheDir, "exports").apply { mkdirs() }
        dir.listFiles()?.forEach { it.delete() }
        val uris = ArrayList<Uri>(files.map { (name, text) ->
            val f = File(dir, name)
            f.writeText("\uFEFF" + text, Charsets.UTF_8)      // BOM so Excel shows rupee signs correctly
            FileProvider.getUriForFile(ctx, "${ctx.packageName}.fileprovider", f)
        })
        if (uris.isEmpty()) return
        val intent = Intent(Intent.ACTION_SEND_MULTIPLE).apply {
            type = "text/csv"
            putParcelableArrayListExtra(Intent.EXTRA_STREAM, uris)
            val clip = ClipData.newRawUri("reports", uris.first())
            uris.drop(1).forEach { clip.addItem(ClipData.Item(it)) }
            clipData = clip
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        ctx.startActivity(Intent.createChooser(intent, "Export report"))
    }
}
