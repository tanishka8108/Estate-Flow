package com.estateagent.app.util

import android.content.Context
import android.util.Patterns
import dagger.hilt.android.qualifiers.ApplicationContext
import org.json.JSONArray
import org.json.JSONObject
import java.security.MessageDigest
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

data class UserAccount(
    val id: String,
    val name: String,
    val agency: String,
    val phone: String,
    val email: String,
)

/**
 * Local offline-first account store. Passwords are never stored in plain text,
 * only as salted SHA-256 hashes. Does not alter Room database or existing data.
 */
@Singleton
class AccountManager @Inject constructor(
    @ApplicationContext ctx: Context,
    private val settings: AppSettings,
) {
    private val prefs = ctx.getSharedPreferences("accounts", Context.MODE_PRIVATE)

    fun hasAccounts(): Boolean = readArray().length() > 0

    fun currentAccount(): UserAccount? {
        val current = prefs.getString("current_email", null)?.trim()?.lowercase() ?: return null
        val arr = readArray()
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            if (o.optString("email").equals(current, ignoreCase = true)) {
                return o.toAccount()
            }
        }
        return null
    }

    val isLoggedIn: Boolean get() = currentAccount() != null

    fun register(
        name: String,
        agency: String,
        phone: String,
        email: String,
        password: String,
    ): Result<UserAccount> {
        val cleanName = name.trim()
        val cleanEmail = email.trim().lowercase()
        val cleanAgency = agency.trim()
        val cleanPhone = phone.trim()

        if (cleanName.isBlank()) return Result.failure(IllegalArgumentException("Please enter your full name."))
        if (!Patterns.EMAIL_ADDRESS.matcher(cleanEmail).matches()) {
            return Result.failure(IllegalArgumentException("Please enter a valid email address."))
        }
        if (password.length < 6) {
            return Result.failure(IllegalArgumentException("Password must be at least 6 characters."))
        }

        val arr = readArray()
        for (i in 0 until arr.length()) {
            if (arr.getJSONObject(i).optString("email").equals(cleanEmail, ignoreCase = true)) {
                return Result.failure(IllegalArgumentException("An account with this email already exists. Please log in."))
            }
        }

        val salt = UUID.randomUUID().toString()
        val id = UUID.randomUUID().toString()
        val obj = JSONObject().apply {
            put("id", id)
            put("name", cleanName)
            put("agency", cleanAgency)
            put("phone", cleanPhone)
            put("email", cleanEmail)
            put("salt", salt)
            put("hash", hash(salt, password))
        }
        arr.put(obj)
        prefs.edit().putString("list", arr.toString()).apply()

        return Result.success(obj.toAccount())
    }

    fun login(email: String, password: String): Result<UserAccount> {
        val cleanEmail = email.trim().lowercase()
        if (!Patterns.EMAIL_ADDRESS.matcher(cleanEmail).matches()) {
            return Result.failure(IllegalArgumentException("Please enter a valid email address."))
        }
        if (password.isEmpty()) {
            return Result.failure(IllegalArgumentException("Please enter your password."))
        }

        val arr = readArray()
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            if (o.optString("email").equals(cleanEmail, ignoreCase = true)) {
                val salt = o.optString("salt")
                val expectedHash = o.optString("hash")
                if (hash(salt, password) != expectedHash) {
                    return Result.failure(IllegalArgumentException("Incorrect password. Please try again."))
                }
                val account = o.toAccount()
                prefs.edit().putString("current_email", cleanEmail).apply()
                syncProfile(account)
                return Result.success(account)
            }
        }
        return Result.failure(IllegalArgumentException("No account found for this email. Create an account first."))
    }

    fun logout() {
        prefs.edit().remove("current_email").apply()
    }

    private fun syncProfile(account: UserAccount) {
        if (account.name.isNotBlank()) settings.agentName = account.name
        if (account.agency.isNotBlank()) settings.agency = account.agency
        if (account.phone.isNotBlank()) settings.phone = account.phone
        if (account.email.isNotBlank()) settings.email = account.email
    }

    private fun readArray(): JSONArray {
        val raw = prefs.getString("list", null) ?: return JSONArray()
        return try { JSONArray(raw) } catch (_: Exception) { JSONArray() }
    }

    private fun JSONObject.toAccount() = UserAccount(
        id = optString("id"),
        name = optString("name"),
        agency = optString("agency"),
        phone = optString("phone"),
        email = optString("email"),
    )

    private fun hash(salt: String, password: String): String =
        MessageDigest.getInstance("SHA-256")
            .digest((salt + password).toByteArray())
            .joinToString("") { "%02x".format(it) }
}
