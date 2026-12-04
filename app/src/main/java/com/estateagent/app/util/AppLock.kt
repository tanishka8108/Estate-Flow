package com.estateagent.app.util

import android.content.Context
import android.content.ContextWrapper
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import dagger.hilt.android.qualifiers.ApplicationContext
import java.security.MessageDigest
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/** Local app lock. The PIN is never stored, only a salted SHA-256 hash. */
@Singleton
class AppLock @Inject constructor(@ApplicationContext ctx: Context) {
    private val p = ctx.getSharedPreferences("security", Context.MODE_PRIVATE)
    val enabled: Boolean get() = p.getString("hash", null) != null
    var biometric: Boolean get() = p.getBoolean("bio", false); set(v) { p.edit().putBoolean("bio", v).apply() }

    fun setPin(pin: String) {
        val salt = UUID.randomUUID().toString()
        p.edit().putString("salt", salt).putString("hash", hash(salt, pin)).apply()
    }
    fun verify(pin: String): Boolean {
        val h = p.getString("hash", null) ?: return true
        return hash(p.getString("salt", "") ?: "", pin) == h
    }
    fun clear() { p.edit().clear().apply() }

    private fun hash(salt: String, pin: String) =
        MessageDigest.getInstance("SHA-256").digest((salt + pin).toByteArray()).joinToString("") { "%02x".format(it) }
}

fun Context.findActivity(): FragmentActivity? {
    var c: Context = this
    while (c is ContextWrapper) {
        if (c is FragmentActivity) return c
        c = c.baseContext
    }
    return null
}

object Biometrics {
    fun available(ctx: Context) = BiometricManager.from(ctx)
        .canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_WEAK) == BiometricManager.BIOMETRIC_SUCCESS

    fun prompt(activity: FragmentActivity, onSuccess: () -> Unit) {
        val prompt = BiometricPrompt(activity, ContextCompat.getMainExecutor(activity), object : BiometricPrompt.AuthenticationCallback() {
            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) { onSuccess() }
        })
        prompt.authenticate(
            BiometricPrompt.PromptInfo.Builder().setTitle("Unlock EstateFlow").setNegativeButtonText("Use PIN")
                .setAllowedAuthenticators(BiometricManager.Authenticators.BIOMETRIC_WEAK).build()
        )
    }
}
