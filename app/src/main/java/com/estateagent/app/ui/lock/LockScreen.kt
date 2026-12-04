package com.estateagent.app.ui.lock

import android.os.SystemClock
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.estateagent.app.ui.common.AppCard
import com.estateagent.app.ui.common.AppLogo
import com.estateagent.app.ui.common.NoticeBanner
import com.estateagent.app.util.AppLock
import com.estateagent.app.util.Biometrics
import com.estateagent.app.util.findActivity

@Composable
fun LockScreen(lock: AppLock, onUnlocked: () -> Unit) {
    val ctx = LocalContext.current
    val activity = remember { ctx.findActivity() }
    var pin by remember { mutableStateOf("") }
    var msg by remember { mutableStateOf<String?>(null) }
    var fails by remember { mutableIntStateOf(0) }
    var blockedUntil by remember { mutableLongStateOf(0L) }
    val canBio = lock.biometric && Biometrics.available(ctx)
    BackHandler { }
    LaunchedEffect(Unit) { if (canBio && activity != null) Biometrics.prompt(activity, onUnlocked) }

    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
            AppCard(Modifier.fillMaxWidth().widthIn(max = 400.dp)) {
                Column(
                    Modifier.fillMaxWidth().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    AppLogo(size = 64.dp, cornerRadius = 18.dp)
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("EstateFlow is locked", style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center)
                        Text(
                            "Enter your PIN to access your properties and client records",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                    }

                    OutlinedTextField(
                        value = pin,
                        onValueChange = { if (it.length <= 6 && it.all { c -> c.isDigit() }) pin = it },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        label = { Text("Enter 4-6 digit PIN") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    )

                    msg?.let { NoticeBanner(it, isError = true) }

                    Button(
                        onClick = {
                            val t = SystemClock.elapsedRealtime()
                            if (t < blockedUntil) {
                                msg = "Too many attempts. Wait ${(blockedUntil - t) / 1000 + 1} seconds."
                            } else if (lock.verify(pin)) {
                                onUnlocked()
                            } else {
                                fails++; pin = ""
                                if (fails >= 5) {
                                    blockedUntil = t + 30_000; fails = 0
                                    msg = "Too many attempts. Try again in 30 seconds."
                                } else {
                                    msg = "Wrong PIN"
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                    ) { Text("Unlock") }

                    if (canBio && activity != null) {
                        OutlinedButton(
                            onClick = { Biometrics.prompt(activity, onUnlocked) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Icon(Icons.Default.Fingerprint, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Use fingerprint / face")
                        }
                    }
                }
            }
        }
    }
}
