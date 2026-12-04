package com.estateagent.app.util

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/** Agent profile + reminder preferences. Same prefs file the WhatsApp share screen already reads the phone from. */
@Singleton
class AppSettings @Inject constructor(@ApplicationContext ctx: Context) {
    private val p = ctx.getSharedPreferences("agent", Context.MODE_PRIVATE)
    private fun str(k: String) = p.getString(k, "") ?: ""

    var agentName: String get() = str("name"); set(v) { p.edit().putString("name", v).apply() }
    var agency: String get() = str("agency"); set(v) { p.edit().putString("agency", v).apply() }
    var phone: String get() = str("phone"); set(v) { p.edit().putString("phone", v).apply() }
    var email: String get() = str("email"); set(v) { p.edit().putString("email", v).apply() }
    var followUpReminders: Boolean get() = p.getBoolean("rem_followup", true); set(v) { p.edit().putBoolean("rem_followup", v).apply() }
    var visitReminders: Boolean get() = p.getBoolean("rem_visit", true); set(v) { p.edit().putBoolean("rem_visit", v).apply() }
    var visitLeadMinutes: Int get() = p.getInt("visit_lead", 60); set(v) { p.edit().putInt("visit_lead", v).apply() }
}
