package com.estateagent.app.ui.property

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.estateagent.app.data.local.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class PropertyViewModel @Inject constructor(private val dao: PropertyDao) : ViewModel() {
    val query = MutableStateFlow("")
    val properties: StateFlow<List<PropertyEntity>> = query.flatMapLatest { dao.observe(it.trim()) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun save(p: PropertyEntity) = viewModelScope.launch { dao.upsert(p.copy(updatedAt = now(), syncStatus = SyncStatus.PENDING)) }
    fun archive(id: String) = viewModelScope.launch { dao.archive(id) }
}
