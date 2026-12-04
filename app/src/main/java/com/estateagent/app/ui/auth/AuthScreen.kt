package com.estateagent.app.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.estateagent.app.ui.common.AppCard
import com.estateagent.app.ui.common.AppField
import com.estateagent.app.ui.common.AppLogo
import com.estateagent.app.ui.common.NoticeBanner
import com.estateagent.app.ui.theme.CardStroke
import com.estateagent.app.util.AccountManager

private enum class AuthMode(val label: String) {
    LOGIN("Log in"),
    REGISTER("Create account"),
}

@Composable
private fun PasswordField(
    label: String,
    value: String,
    visible: Boolean,
    onToggleVisible: () -> Unit,
    onChange: (String) -> Unit,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        leadingIcon = { Icon(Icons.Default.Lock, null, modifier = Modifier.size(20.dp)) },
        trailingIcon = {
            IconButton(onClick = onToggleVisible) {
                Icon(
                    imageVector = if (visible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                    contentDescription = if (visible) "Hide password" else "Show password",
                )
            }
        },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedBorderColor = CardStroke,
        ),
        modifier = Modifier.fillMaxWidth(),
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScreen(
    accountManager: AccountManager,
    onAuthenticated: () -> Unit,
) {
    var mode by remember { mutableStateOf(if (accountManager.hasAccounts()) AuthMode.LOGIN else AuthMode.REGISTER) }

    // Login state
    var loginEmail by remember { mutableStateOf("") }
    var loginPassword by remember { mutableStateOf("") }
    var loginPwdVisible by remember { mutableStateOf(false) }

    // Registration state
    var regName by remember { mutableStateOf("") }
    var regAgency by remember { mutableStateOf("") }
    var regPhone by remember { mutableStateOf("") }
    var regEmail by remember { mutableStateOf("") }
    var regPassword by remember { mutableStateOf("") }
    var regConfirm by remember { mutableStateOf("") }
    var regPwdVisible by remember { mutableStateOf(false) }

    var errorMsg by remember { mutableStateOf<String?>(null) }
    var successMsg by remember { mutableStateOf<String?>(null) }

    val cs = MaterialTheme.colorScheme

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = cs.background,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            Spacer(Modifier.height(4.dp))

            // Brand header with attractive new logo
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                AppLogo(size = 82.dp, cornerRadius = 22.dp)
                Text(
                    buildAnnotatedString {
                        withStyle(SpanStyle(color = Color(0xFF2C2C2A), fontWeight = FontWeight.Bold)) { append("Estate ") }
                        withStyle(SpanStyle(color = Color(0xFF4E6EFB), fontWeight = FontWeight.Bold)) { append("Flow") }
                    },
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center,
                )
                Text(
                    if (mode == AuthMode.LOGIN) "Welcome back! Log in to manage your properties & deals."
                    else "Create your agent account to get started.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = cs.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 12.dp),
                )
            }

            // Segmented Login / Create Account Switcher
            SingleChoiceSegmentedButtonRow(
                modifier = Modifier.fillMaxWidth().widthIn(max = 440.dp),
            ) {
                AuthMode.entries.forEachIndexed { idx, m ->
                    SegmentedButton(
                        selected = mode == m,
                        onClick = {
                            mode = m
                            errorMsg = null
                        },
                        shape = SegmentedButtonDefaults.itemShape(idx, AuthMode.entries.size),
                    ) {
                        Text(m.label, fontWeight = FontWeight.SemiBold)
                    }
                }
            }

            // Auth Card
            AppCard(Modifier.fillMaxWidth().widthIn(max = 440.dp)) {
                Column(
                    Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    successMsg?.let { msg ->
                        NoticeBanner(msg, isSuccess = true, onDismiss = { successMsg = null })
                    }
                    errorMsg?.let { msg ->
                        NoticeBanner(msg, isError = true, onDismiss = { errorMsg = null })
                    }

                    if (mode == AuthMode.LOGIN) {
                        AppField(
                            label = "Email address",
                            value = loginEmail,
                            kb = KeyboardType.Email,
                            leadingIcon = Icons.Default.Email,
                            placeholder = "you@agency.com",
                        ) { loginEmail = it; errorMsg = null }

                        PasswordField(
                            label = "Password",
                            value = loginPassword,
                            visible = loginPwdVisible,
                            onToggleVisible = { loginPwdVisible = !loginPwdVisible },
                            onChange = { loginPassword = it; errorMsg = null },
                        )

                        Spacer(Modifier.height(2.dp))

                        Button(
                            onClick = {
                                errorMsg = null
                                val res = accountManager.login(loginEmail, loginPassword)
                                res.onSuccess { onAuthenticated() }
                                    .onFailure { errorMsg = it.message ?: "Unable to log in" }
                            },
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Icon(Icons.AutoMirrored.Filled.Login, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Log in")
                        }

                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text("New to EstateFlow?", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                            TextButton(onClick = {
                                mode = AuthMode.REGISTER
                                errorMsg = null
                                successMsg = null
                            }) { Text("Create account") }
                        }
                    } else {
                        AppField(
                            label = "Full name *",
                            value = regName,
                            leadingIcon = Icons.Default.Person,
                            placeholder = "e.g. Rahul Sharma",
                        ) { regName = it; errorMsg = null }

                        AppField(
                            label = "Email address *",
                            value = regEmail,
                            kb = KeyboardType.Email,
                            leadingIcon = Icons.Default.Email,
                            placeholder = "you@agency.com",
                        ) { regEmail = it; errorMsg = null }

                        AppField(
                            label = "Phone number (optional)",
                            value = regPhone,
                            kb = KeyboardType.Phone,
                            leadingIcon = Icons.Default.Phone,
                        ) { regPhone = it; errorMsg = null }

                        AppField(
                            label = "Agency / business name (optional)",
                            value = regAgency,
                            leadingIcon = Icons.Default.Business,
                        ) { regAgency = it; errorMsg = null }

                        PasswordField(
                            label = "Password (min 6 characters) *",
                            value = regPassword,
                            visible = regPwdVisible,
                            onToggleVisible = { regPwdVisible = !regPwdVisible },
                            onChange = { regPassword = it; errorMsg = null },
                        )

                        PasswordField(
                            label = "Confirm password *",
                            value = regConfirm,
                            visible = regPwdVisible,
                            onToggleVisible = { regPwdVisible = !regPwdVisible },
                            onChange = { regConfirm = it; errorMsg = null },
                        )

                        Spacer(Modifier.height(2.dp))

                        Button(
                            onClick = {
                                errorMsg = null
                                successMsg = null
                                if (regPassword != regConfirm) {
                                    errorMsg = "Passwords do not match."
                                    return@Button
                                }
                                val res = accountManager.register(
                                    name = regName,
                                    agency = regAgency,
                                    phone = regPhone,
                                    email = regEmail,
                                    password = regPassword,
                                )
                                res.onSuccess { created ->
                                    loginEmail = created.email
                                    loginPassword = ""
                                    regPassword = ""
                                    regConfirm = ""
                                    mode = AuthMode.LOGIN
                                    successMsg = "Account created for ${created.email}! Please log in to continue."
                                }.onFailure {
                                    errorMsg = it.message ?: "Unable to create account"
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Icon(Icons.Default.PersonAdd, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Create account")
                        }

                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text("Already have an account?", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                            TextButton(onClick = {
                                mode = AuthMode.LOGIN
                                errorMsg = null
                            }) { Text("Log in") }
                        }
                    }
                }
            }

            Text(
                "Your data stays securely on this device and works 100% offline.",
                style = MaterialTheme.typography.bodySmall,
                color = cs.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}
