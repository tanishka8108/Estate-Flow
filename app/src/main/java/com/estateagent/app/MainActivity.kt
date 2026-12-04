package com.estateagent.app

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.SystemClock
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.lifecycleScope
import com.estateagent.app.reminders.ReminderScheduler
import com.estateagent.app.ui.auth.AuthScreen
import com.estateagent.app.ui.lock.LockScreen
import com.estateagent.app.ui.navigation.AppNav
import com.estateagent.app.ui.theme.EstateTheme
import com.estateagent.app.util.AccountManager
import com.estateagent.app.util.AppLock
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : FragmentActivity() {
    @Inject lateinit var reminders: ReminderScheduler
    @Inject lateinit var appLock: AppLock
    @Inject lateinit var accountManager: AccountManager
    private var loggedIn by mutableStateOf(false)
    private var locked by mutableStateOf(false)
    private var stoppedAt = 0L
    private val notifPermission = registerForActivityResult(ActivityResultContracts.RequestPermission()) {}

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Light app: always dark status/navigation bar icons, whatever the phone's dark-mode setting.
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
        )
        if (Build.VERSION.SDK_INT >= 33 &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) notifPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
        // Alarms are lost after a reboot or app update, so re-create them every launch.
        lifecycleScope.launch { reminders.rescheduleAll() }
        loggedIn = accountManager.isLoggedIn
        locked = loggedIn && appLock.enabled
        setContent {
            EstateTheme {
                if (!loggedIn) {
                    AuthScreen(
                        accountManager = accountManager,
                        onAuthenticated = {
                            loggedIn = true
                            locked = false
                        },
                    )
                } else {
                    // The app stays composed under the lock screen so you return to exactly where you were.
                    Box(Modifier.fillMaxSize()) {
                        AppNav(
                            onLogout = {
                                accountManager.logout()
                                loggedIn = false
                                locked = false
                            },
                        )
                        if (locked) LockScreen(appLock, onUnlocked = { locked = false })
                    }
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        if (loggedIn && appLock.enabled && stoppedAt > 0 && SystemClock.elapsedRealtime() - stoppedAt > 60_000) locked = true
    }

    override fun onStop() {
        super.onStop()
        stoppedAt = SystemClock.elapsedRealtime()
    }

    fun lockNow() { if (loggedIn && appLock.enabled) locked = true }
}
