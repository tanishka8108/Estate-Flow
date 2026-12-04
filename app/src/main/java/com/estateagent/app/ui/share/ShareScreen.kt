package com.estateagent.app.ui.share

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.estateagent.app.data.local.MediaType
import com.estateagent.app.ui.common.*
import com.estateagent.app.ui.theme.SubtleDivider
import com.estateagent.app.ui.theme.WhatsAppGreen
import com.estateagent.app.util.WhatsApp

@Composable
fun ShareScreen(onBack: () -> Unit, vm: ShareViewModel = hiltViewModel()) {
    val property by vm.property.collectAsStateWithLifecycle()
    val media by vm.media.collectAsStateWithLifecycle()
    val shareCount by vm.shareCount.collectAsStateWithLifecycle()
    val ctx = LocalContext.current
    val p = property
    val m = media
    LaunchedEffect(p != null, m != null) { if (p != null && m != null) vm.prepare(p, m) }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { AppTopBar("Share on WhatsApp", onBack) },
        bottomBar = {
            if (p != null && m != null) {
                StickyBottomBar {
                    OutlinedButton(
                        enabled = vm.selected.isNotEmpty(),
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        onClick = { WhatsApp.shareMedia(ctx, vm.mediaPaths()); vm.logShare("media") },
                    ) {
                        Icon(Icons.Default.PhotoLibrary, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Media (${vm.selected.size})")
                    }
                    Button(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen),
                        onClick = { WhatsApp.shareText(ctx, vm.message); vm.logShare("details") },
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Send, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Send text")
                    }
                }
            }
        },
    ) { pad ->
        if (p == null || m == null) return@Scaffold LoadingBox(pad, "Preparing property share...")

        val shareable = m.filter { it.type == MediaType.PHOTO || it.type == MediaType.VIDEO }
        val ordered = vm.selected.mapNotNull { sid -> shareable.firstOrNull { it.id == sid } } +
            shareable.filter { it.id !in vm.selected }

        FormColumn(pad) {
            AppCard(Modifier.fillMaxWidth()) {
                Row(
                    Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(p.title, style = MaterialTheme.typography.titleMedium)
                        if (p.location.isNotBlank()) {
                            Text(p.location, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    StatusPill("Shared ${shareCount}x", WhatsAppGreen)
                }
            }

            SectionCard("Step 1 • Select & order media", Icons.Default.PhotoLibrary) {
                if (ordered.isEmpty()) {
                    Text(
                        "No photos or videos added to this property yet.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                } else {
                    ordered.forEachIndexed { listIdx, item ->
                        val idx = vm.selected.indexOf(item.id)
                        Row(
                            Modifier.fillMaxWidth().padding(vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Checkbox(checked = idx >= 0, onCheckedChange = { vm.toggle(item.id) })
                            MediaThumb(item, 54.dp, cornerRadius = 10.dp, showCoverBadge = true)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text(
                                    if (item.type == MediaType.VIDEO) "Video" else "Photo",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium,
                                )
                                if (idx >= 0) {
                                    Text("Order #${idx + 1}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                            }
                            if (idx >= 0) {
                                IconButton(onClick = { vm.move(idx, -1) }, enabled = idx > 0) {
                                    Icon(Icons.Default.KeyboardArrowUp, "Move up")
                                }
                                IconButton(onClick = { vm.move(idx, 1) }, enabled = idx < vm.selected.lastIndex) {
                                    Icon(Icons.Default.KeyboardArrowDown, "Move down")
                                }
                            }
                        }
                        if (listIdx < ordered.lastIndex) HorizontalDivider(color = SubtleDivider)
                    }
                }
            }

            SectionCard("Step 2 • Details message", Icons.AutoMirrored.Filled.Chat) {
                AppField(
                    label = "Your contact number (saved)",
                    value = vm.agentPhone,
                    kb = KeyboardType.Phone,
                    leadingIcon = Icons.Default.Phone,
                ) { vm.agentPhone = it }
                AppField(
                    label = "Custom message (optional)",
                    value = vm.customNote,
                    placeholder = "e.g. Available from 1st next month",
                ) { vm.customNote = it }
                OutlinedButton(
                    onClick = { vm.regenerate(p) },
                    shape = RoundedCornerShape(10.dp),
                ) {
                    Icon(Icons.Default.Refresh, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Regenerate message from property")
                }
                AppField(
                    label = "Message preview (editable)",
                    value = vm.message,
                    lines = 8,
                ) { vm.message = it }
            }

            NoticeBanner(
                message = "WhatsApp opens so you can pick the chat or group. Send media first, return here, then tap Send text.",
            )

            Spacer(Modifier.height(12.dp))
        }
    }
}
