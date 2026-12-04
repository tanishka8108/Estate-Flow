package com.estateagent.app.ui.share

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.estateagent.app.data.local.*
import com.estateagent.app.util.buildMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ShareViewModel @Inject constructor(
    @ApplicationContext ctx: Context,
    propertyDao: PropertyDao,
    mediaDao: MediaDao,
    private val historyDao: ShareHistoryDao,
    savedState: SavedStateHandle,
) : ViewModel() {
    private val id: String = checkNotNull(savedState["id"])
    private val prefs = ctx.getSharedPreferences("agent", Context.MODE_PRIVATE)

    val property: StateFlow<PropertyEntity?> = propertyDao.observeById(id)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
    val media: StateFlow<List<PropertyMediaEntity>?> = mediaDao.observe(id)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
    val shareCount: StateFlow<Int> = historyDao.observe(id).map { it.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

    var agentPhone by mutableStateOf(prefs.getString("phone", "") ?: "")
    var customNote by mutableStateOf("")
    var message by mutableStateOf("")
    val selected = mutableStateListOf<String>()   // ordered media ids = send order
    private var ready = false

    fun prepare(p: PropertyEntity, m: List<PropertyMediaEntity>) {
        if (ready) return
        ready = true
        message = buildMessage(p, agentPhone, customNote)
        selected.addAll(m.filter { it.type == MediaType.PHOTO || it.type == MediaType.VIDEO }
            .sortedByDescending { it.isCover }.map { it.id })
    }

    fun regenerate(p: PropertyEntity) {
        prefs.edit().putString("phone", agentPhone).apply()
        message = buildMessage(p, agentPhone, customNote)
    }

    fun toggle(mediaId: String) { if (!selected.remove(mediaId)) selected.add(mediaId) }

    fun move(index: Int, delta: Int) {
        val j = index + delta
        if (index in selected.indices && j in selected.indices) {
            val t = selected[index]; selected[index] = selected[j]; selected[j] = t
        }
    }

    fun mediaPaths(): List<String> =
        selected.mapNotNull { sid -> media.value?.firstOrNull { it.id == sid }?.localUri }

    // Records that the share sheet was opened. WhatsApp gives no delivery confirmation.
    fun logShare(kind: String) {
        prefs.edit().putString("phone", agentPhone).apply()
        viewModelScope.launch {
            historyDao.upsert(ShareHistoryEntity(
                propertyId = id, targetLabel = kind,
                mediaCount = if (kind == "media") selected.size else 0,
                message = if (kind == "details") message else "",
            ))
        }
    }
}
