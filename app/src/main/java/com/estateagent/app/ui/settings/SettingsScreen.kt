package com.estateagent.app.ui.settings

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.estateagent.app.MainActivity
import com.estateagent.app.data.local.SyncDao
import com.estateagent.app.reminders.ReminderScheduler
import com.estateagent.app.ui.common.*
import com.estateagent.app.ui.reports.ReportPeriod
import com.estateagent.app.ui.reports.ReportRepository
import com.estateagent.app.ui.theme.SubtleDivider
import com.estateagent.app.ui.theme.Success
import com.estateagent.app.ui.theme.Warning
import com.estateagent.app.util.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settings: AppSettings, private val lock: AppLock, private val backup: BackupManager,
    private val repo: ReportRepository, private val reminders: ReminderScheduler, syncDao: SyncDao,
    val accountManager: AccountManager,
) : ViewModel() {
    var name by mutableStateOf(settings.agentName)
    var agency by mutableStateOf(settings.agency)
    var phone by mutableStateOf(settings.phone)
    var email by mutableStateOf(settings.email)
    var followUps by mutableStateOf(settings.followUpReminders); private set
    var visits by mutableStateOf(settings.visitReminders); private set
    var leadMinutes by mutableIntStateOf(settings.visitLeadMinutes); private set
    var lockEnabled by mutableStateOf(lock.enabled); private set
    var biometric by mutableStateOf(lock.biometric); private set
    var message by mutableStateOf<String?>(null)
    var busy by mutableStateOf(false); private set
    var restored by mutableStateOf(false); private set
    val pending: StateFlow<Int> = syncDao.observePending().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

    fun saveProfile() {
        settings.agentName = name.trim(); settings.agency = agency.trim(); settings.phone = phone.trim(); settings.email = email.trim()
        message = "Profile saved"
    }
    @JvmName("updateFollowUps") fun setFollowUps(v: Boolean) { followUps = v; settings.followUpReminders = v; viewModelScope.launch { reminders.rescheduleAll() } }
    @JvmName("updateVisits") fun setVisits(v: Boolean) { visits = v; settings.visitReminders = v; viewModelScope.launch { reminders.rescheduleAll() } }
    @JvmName("updateLeadMinutes") fun setLeadMinutes(m: Int) { leadMinutes = m; settings.visitLeadMinutes = m; viewModelScope.launch { reminders.rescheduleAll() } }

    fun enableLock(pin: String) { lock.setPin(pin); lockEnabled = true; message = "App lock turned on" }
    fun disableLock(pin: String): Boolean {
        if (!lock.verify(pin)) return false
        lock.clear(); lockEnabled = false; biometric = false; message = "App lock turned off"
        return true
    }
    @JvmName("updateBiometric") fun setBiometric(v: Boolean) { biometric = v; lock.biometric = v }

    fun backupTo(uri: Uri) {
        viewModelScope.launch {
            busy = true
            message = try { backup.backupTo(uri); "Backup saved" } catch (e: Exception) { "Backup failed: ${e.message}" }
            busy = false
        }
    }
    fun restoreFrom(uri: Uri) {
        viewModelScope.launch {
            busy = true
            try { backup.restoreFrom(uri); restored = true } catch (e: Exception) { message = "Restore failed: ${e.message}" }
            busy = false
        }
    }
    fun exportAll(ctx: Context) {
        viewModelScope.launch { CsvExport.share(ctx, repo.csvFiles(repo.raw(), ReportPeriod.ALL, true)) }
    }
}

@Composable
private fun SwitchRow(title: String, subtitle: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(checked, onChange)
    }
}

@Composable
private fun PinDialog(title: String, confirm: Boolean, onDismiss: () -> Unit, onSubmit: (String) -> String?) {
    var pin by remember { mutableStateOf("") }
    var pin2 by remember { mutableStateOf("") }
    var err by remember { mutableStateOf<String?>(null) }
    val kb = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
    AlertDialog(
        onDismissRequest = onDismiss, title = { Text(title) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    pin,
                    { if (it.length <= 6 && it.all { c -> c.isDigit() }) pin = it },
                    label = { Text("PIN (4-6 digits)") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = kb,
                )
                if (confirm) OutlinedTextField(
                    pin2,
                    { if (it.length <= 6 && it.all { c -> c.isDigit() }) pin2 = it },
                    label = { Text("Confirm PIN") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = kb,
                )
                err?.let { NoticeBanner(it, isError = true) }
            }
        },
        confirmButton = {
            Button({
                if (pin.length !in 4..6) err = "PIN must be 4 to 6 digits"
                else if (confirm && pin != pin2) err = "PINs don't match"
                else { val e = onSubmit(pin); if (e == null) onDismiss() else err = e }
            }) { Text("Confirm") }
        },
        dismissButton = { TextButton(onDismiss) { Text("Cancel") } },
    )
}

@Composable
fun SettingsScreen(onBack: () -> Unit, onLogout: () -> Unit = {}, vm: SettingsViewModel = hiltViewModel()) {
    val ctx = LocalContext.current
    val pending by vm.pending.collectAsStateWithLifecycle()
    val currentAccount = remember { vm.accountManager.currentAccount() }
    var showSetPin by remember { mutableStateOf(false) }
    var showVerifyPin by remember { mutableStateOf(false) }
    var showLogoutConfirm by remember { mutableStateOf(false) }
    var restoreUri by remember { mutableStateOf<Uri?>(null) }

    val createDoc = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/zip")) { uri -> uri?.let { vm.backupTo(it) } }
    val openDoc = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri -> restoreUri = uri }
    val leadOptions = listOf("30 min" to 30, "1 hour" to 60, "2 hours" to 120, "1 day" to 1440)

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { AppTopBar("Settings", onBack) },
    ) { pad ->
        FormColumn(pad) {
            vm.message?.let { msg ->
                val isErr = msg.contains("failed", ignoreCase = true)
                NoticeBanner(msg, isError = isErr, isSuccess = !isErr, onDismiss = { vm.message = null })
            }
            if (vm.busy) {
                LinearProgressIndicator(Modifier.fillMaxWidth())
            }

            currentAccount?.let { acc ->
                SectionCard("Account", Icons.Default.AccountCircle) {
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        InitialAvatar(acc.name, size = 46.dp)
                        Column(Modifier.weight(1f)) {
                            Text(acc.name, style = MaterialTheme.typography.titleMedium)
                            Text(acc.email, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        StatusPill("Signed in", Success)
                    }
                    OutlinedButton(
                        onClick = { showLogoutConfirm = true },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Logout, null, Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Log out")
                    }
                }
            }

            SectionCard("Agent profile", Icons.Default.Person) {
                AppField("Your name", vm.name, leadingIcon = Icons.Default.Badge) { vm.name = it }
                AppField("Agency / business name", vm.agency, leadingIcon = Icons.Default.Business) { vm.agency = it }
                AppField("Contact number (used in WhatsApp messages)", vm.phone, kb = KeyboardType.Phone, leadingIcon = Icons.Default.Phone) { vm.phone = it }
                AppField("Email", vm.email, kb = KeyboardType.Email, leadingIcon = Icons.Default.Email) { vm.email = it }
                Button({ vm.saveProfile() }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                    Icon(Icons.Default.Check, null, Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Save profile")
                }
            }

            SectionCard("Security", Icons.Default.Lock) {
                SwitchRow("App lock (PIN)", "Ask for a PIN when opening or returning after 1 minute", vm.lockEnabled) { on ->
                    if (on) showSetPin = true else showVerifyPin = true
                }
                if (vm.lockEnabled && Biometrics.available(ctx)) {
                    HorizontalDivider(color = SubtleDivider)
                    SwitchRow("Fingerprint / face unlock", "Unlock without typing the PIN", vm.biometric) { vm.setBiometric(it) }
                }
                if (vm.lockEnabled) {
                    OutlinedButton(
                        onClick = { (ctx.findActivity() as? MainActivity)?.lockNow() },
                        shape = RoundedCornerShape(10.dp),
                    ) {
                        Icon(Icons.Default.Lock, null, Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Lock app now")
                    }
                }
                NoticeBanner(
                    "There is no PIN recovery: data is stored only on your device. Keep a backup so you never lose access.",
                    isError = false,
                )
            }

            SectionCard("Reminders", Icons.Default.NotificationsActive) {
                SwitchRow("Follow-up reminders", "Notify when a follow-up is due", vm.followUps) { vm.setFollowUps(it) }
                HorizontalDivider(color = SubtleDivider)
                SwitchRow("Site visit reminders", "Notify before a scheduled visit", vm.visits) { vm.setVisits(it) }
                if (vm.visits) {
                    ChipRow(
                        "Remind me before a visit",
                        leadOptions.map { it.first },
                        leadOptions.firstOrNull { it.second == vm.leadMinutes }?.first ?: "",
                        allowClear = false,
                    ) { s ->
                        leadOptions.firstOrNull { it.first == s }?.let { vm.setLeadMinutes(it.second) }
                    }
                }
            }

            SectionCard("Backup & restore", Icons.Default.Backup) {
                Text(
                    "Backups package all data and property photos/videos into one ZIP file. Choose Google Drive in the save dialog for a cloud copy.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Button(
                    onClick = { createDoc.launch("estate-agent-backup-${LocalDate.now()}.zip") },
                    enabled = !vm.busy,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                ) {
                    Icon(Icons.Default.CloudUpload, null, Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Create backup")
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = { openDoc.launch(arrayOf("*/*")) },
                        enabled = !vm.busy,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                    ) { Text("Restore backup") }
                    OutlinedButton(
                        onClick = { vm.exportAll(ctx) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                    ) { Text("Export CSV") }
                }
            }

            SectionCard("Data & sync", Icons.Default.Storage) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Offline storage", style = MaterialTheme.typography.titleSmall)
                    StatusPill(
                        if (pending == 0) "Up to date" else "$pending pending",
                        if (pending == 0) Success else Warning,
                    )
                }
                Text(
                    "All data is saved locally on this device and works fully offline. Cloud sync is not connected in this version.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            SectionCard("About", Icons.Default.Info) {
                InfoRow("Application", "EstateFlow")
                InfoRow("Version", "1.0.0")
            }

            Spacer(Modifier.height(16.dp))
        }
    }

    if (showSetPin) PinDialog("Set a PIN", confirm = true, onDismiss = { showSetPin = false }) { vm.enableLock(it); null }
    if (showVerifyPin) PinDialog("Enter PIN to turn off lock", confirm = false, onDismiss = { showVerifyPin = false }) { if (vm.disableLock(it)) null else "Wrong PIN" }
    restoreUri?.let { uri ->
        AlertDialog(
            onDismissRequest = { restoreUri = null }, title = { Text("Restore backup?") },
            text = { Text("This replaces ALL current data with the backup. The app will close afterwards. Make a backup of the current data first if unsure.") },
            confirmButton = { Button({ restoreUri = null; vm.restoreFrom(uri) }) { Text("Restore") } },
            dismissButton = { TextButton({ restoreUri = null }) { Text("Cancel") } },
        )
    }
    if (vm.restored) AlertDialog(
        onDismissRequest = {}, title = { Text("Restore complete") }, text = { Text("The app will close now. Open it again to see your restored data.") },
        confirmButton = { Button({ android.os.Process.killProcess(android.os.Process.myPid()) }) { Text("Close app") } },
    )
    if (showLogoutConfirm) ConfirmDialog(
        title = "Log out?",
        text = "You can log back in anytime with your email and password. All saved properties, customers, deals, and photos remain on your device.",
        confirmText = "Log out",
        isDestructive = true,
        onConfirm = { showLogoutConfirm = false; onLogout() },
        onDismiss = { showLogoutConfirm = false },
    )
}
