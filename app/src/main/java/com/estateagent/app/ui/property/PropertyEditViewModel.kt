package com.estateagent.app.ui.property

import android.content.Context
import android.net.Uri
import android.webkit.MimeTypeMap
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.estateagent.app.data.local.*
import com.estateagent.app.util.Fmt
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

/** All inputs held as text so typing is smooth; converted to numbers on save. */
data class PropertyForm(
    val title: String = "", val description: String = "",
    val category: PropertyCategory = PropertyCategory.RESIDENTIAL,
    val listing: ListingType = ListingType.RENT,
    val price: String = "", val deposit: String = "",
    val location: String = "", val landmarks: String = "", val mapLink: String = "",
    val carpet: String = "", val builtUp: String = "", val plot: String = "",
    val bedrooms: String = "", val bathrooms: String = "", val balconies: String = "",
    val floor: String = "", val totalFloors: String = "",
    val furnishing: String = "", val parking: String = "", val facing: String = "",
    val amenities: Set<String> = emptySet(),
    val water: String = "", val electricity: String = "",
    val status: PropertyStatus = PropertyStatus.AVAILABLE,
)

private fun Double?.str() = this?.let { Fmt.num(it) } ?: ""
private fun Int?.str() = this?.toString() ?: ""

fun PropertyEntity.toForm() = PropertyForm(
    title, description, category, listingType, if (price > 0) Fmt.num(price) else "", if (deposit > 0) Fmt.num(deposit) else "",
    location, landmarks, mapLink, carpetArea.str(), builtUpArea.str(), plotArea.str(),
    bedrooms.str(), bathrooms.str(), balconies.str(), floorNumber.str(), totalFloors.str(),
    furnishing, parking, facing, amenities.toSet(), waterSupply, electricity, status,
)

fun PropertyForm.applyTo(b: PropertyEntity) = b.copy(
    title = title.trim(), description = description.trim(), category = category, listingType = listing,
    price = price.toDoubleOrNull() ?: 0.0,
    deposit = if (listing == ListingType.RENT) deposit.toDoubleOrNull() ?: 0.0 else 0.0,
    location = location.trim(), landmarks = landmarks.trim(), mapLink = mapLink.trim(),
    carpetArea = carpet.toDoubleOrNull(), builtUpArea = builtUp.toDoubleOrNull(), plotArea = plot.toDoubleOrNull(),
    bedrooms = bedrooms.toIntOrNull(), bathrooms = bathrooms.toIntOrNull(), balconies = balconies.toIntOrNull(),
    floorNumber = floor.toIntOrNull(), totalFloors = totalFloors.toIntOrNull(),
    furnishing = furnishing, parking = parking, facing = facing, amenities = amenities.toList(),
    waterSupply = water.trim(), electricity = electricity.trim(), status = status,
)

@HiltViewModel
class PropertyEditViewModel @Inject constructor(
    @ApplicationContext private val ctx: Context,
    private val propertyDao: PropertyDao,
    private val mediaDao: MediaDao,
    savedState: SavedStateHandle,
) : ViewModel() {
    private val argId: String = savedState.get<String>("id") ?: "new"
    val isNew = argId == "new"
    val propertyId: String = if (isNew) newId() else argId
    private var base: PropertyEntity? = null

    var form by mutableStateOf(PropertyForm())
    var loaded by mutableStateOf(isNew)

    val media: StateFlow<List<PropertyMediaEntity>> = mediaDao.observe(propertyId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        if (!isNew) viewModelScope.launch {
            propertyDao.getById(argId)?.let { base = it; form = it.toForm() }
            loaded = true
        }
    }

    /** Copies picked files into app storage (picker URIs are temporary) and records them. */
    fun addMedia(uris: List<Uri>) {
        viewModelScope.launch(Dispatchers.IO) {
            var order = mediaDao.count(propertyId)
            var hasCover = media.value.any { it.isCover }
            val dir = File(ctx.filesDir, "media").apply { mkdirs() }
            for (uri in uris) {
                val mime = ctx.contentResolver.getType(uri) ?: ""
                val isVideo = mime.startsWith("video")
                val ext = MimeTypeMap.getSingleton().getExtensionFromMimeType(mime) ?: if (isVideo) "mp4" else "jpg"
                val file = File(dir, "${newId()}.$ext")
                val input = ctx.contentResolver.openInputStream(uri) ?: continue
                input.use { i -> file.outputStream().use { o -> i.copyTo(o) } }
                val cover = !isVideo && !hasCover
                if (cover) hasCover = true
                mediaDao.upsert(
                    PropertyMediaEntity(
                        propertyId = propertyId, type = if (isVideo) MediaType.VIDEO else MediaType.PHOTO,
                        localUri = file.absolutePath, sortOrder = order++, isCover = cover,
                    )
                )
            }
        }
    }

    fun setCover(id: String) { viewModelScope.launch { mediaDao.setCover(propertyId, id) } }

    fun removeMedia(m: PropertyMediaEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            mediaDao.softDelete(m.id)
            File(m.localUri).delete()
            if (m.isCover) media.value.firstOrNull { it.id != m.id && it.type == MediaType.PHOTO }
                ?.let { mediaDao.setCover(propertyId, it.id) }
        }
    }

    fun save(onDone: () -> Unit) {
        viewModelScope.launch {
            val entity = form.applyTo(base ?: PropertyEntity(id = propertyId, title = form.title))
            propertyDao.upsert(entity.copy(updatedAt = now(), syncStatus = SyncStatus.PENDING))
            onDone()
        }
    }
}
