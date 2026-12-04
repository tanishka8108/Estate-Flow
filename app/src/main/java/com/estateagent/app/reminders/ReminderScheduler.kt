package com.estateagent.app.reminders

import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.estateagent.app.MainActivity
import com.estateagent.app.data.local.*
import com.estateagent.app.util.formatDateTime
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

const val CHANNEL_ID = "reminders"

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(ctx: Context, i: Intent) {
        val title = i.getStringExtra("title") ?: return
        val text = i.getStringExtra("text") ?: ""
        val nm = ctx.getSystemService(NotificationManager::class.java)
        if (Build.VERSION.SDK_INT >= 26)
            nm.createNotificationChannel(NotificationChannel(CHANNEL_ID, "Reminders", NotificationManager.IMPORTANCE_HIGH))
        val open = PendingIntent.getActivity(
            ctx, 0, Intent(ctx, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP),
            PendingIntent.FLAG_IMMUTABLE,
        )
        val n = NotificationCompat.Builder(ctx, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_popup_reminder)
            .setContentTitle(title).setContentText(text)
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .setContentIntent(open).setAutoCancel(true).build()
        nm.notify(i.getIntExtra("code", 0), n)
    }
}

/** Uses inexact alarms (no special permission); they can fire a few minutes late. */
@Singleton
class ReminderScheduler @Inject constructor(
    @ApplicationContext private val ctx: Context,
    private val followUpDao: FollowUpDao,
    private val visitDao: SiteVisitDao,
    private val settings: com.estateagent.app.util.AppSettings,
) {
    private val am get() = ctx.getSystemService(AlarmManager::class.java)

    private fun pending(kind: String, id: String, title: String, text: String, flags: Int): PendingIntent? {
        val code = "$kind:$id".hashCode()
        val intent = Intent(ctx, ReminderReceiver::class.java)
            .putExtra("title", title).putExtra("text", text).putExtra("code", code)
        return PendingIntent.getBroadcast(ctx, code, intent, flags or PendingIntent.FLAG_IMMUTABLE)
    }

    private fun schedule(kind: String, id: String, whenMs: Long, title: String, text: String) {
        val pi = pending(kind, id, title, text, PendingIntent.FLAG_UPDATE_CURRENT) ?: return
        if (whenMs <= System.currentTimeMillis()) am.cancel(pi)
        else am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, whenMs, pi)
    }

    private fun cancel(kind: String, id: String) {
        pending(kind, id, "", "", PendingIntent.FLAG_NO_CREATE)?.let { am.cancel(it) }
    }

    fun scheduleFollowUp(f: FollowUpEntity, customerName: String) {
        if (!settings.followUpReminders) return cancel("fu", f.id)
        schedule("fu", f.id, f.dueAt, "Follow-up: $customerName", f.notes.ifBlank { "Follow-up due now" })
    }

    fun cancelFollowUp(id: String) = cancel("fu", id)

    fun scheduleVisit(v: SiteVisitEntity, customerName: String, propertyTitle: String) {
        val now = System.currentTimeMillis()
        if (v.scheduledAt <= now || !settings.visitReminders) return cancel("sv", v.id)
        val at = maxOf(v.scheduledAt - settings.visitLeadMinutes * 60_000L, now + 3_000)
        schedule("sv", v.id, at, "Site visit: $customerName", "$propertyTitle at ${formatDateTime(v.scheduledAt)}")
    }

    fun cancelVisit(id: String) = cancel("sv", id)

    suspend fun rescheduleAll() {
        followUpDao.pendingRows().forEach { scheduleFollowUp(it.followUp, it.customerName ?: "Customer") }
        visitDao.upcomingRows(System.currentTimeMillis())
            .forEach { scheduleVisit(it.visit, it.customerName ?: "Customer", it.propertyTitle ?: "Property") }
    }
}
