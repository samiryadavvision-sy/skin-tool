package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppSettingsEntity
import com.example.data.local.CharacterEntity
import com.example.data.local.EliteDatabase
import com.example.data.local.EmoteEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.GuideEntity
import com.example.data.local.ItemType
import com.example.data.local.PetEntity
import com.example.data.local.VehicleEntity
import com.example.data.local.WeaponEntity
import com.example.data.repository.EliteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface EliteUiState {
  data object Loading : EliteUiState

  data class Success(
    val guides: List<GuideEntity>,
    val characters: List<CharacterEntity>,
    val vehicles: List<VehicleEntity>,
    val weapons: List<WeaponEntity>,
    val pets: List<PetEntity>,
    val emotes: List<EmoteEntity>,
    val favorites: List<FavoriteEntity>,
    val favoriteKeys: Set<String>,
    val settings: AppSettingsEntity
  ) : EliteUiState
}

enum class CollectionTab(val label: String) {
  ALL("All Sections"),
  CHARACTERS("Characters"),
  VEHICLES("Vehicles"),
  WEAPONS("Weapons"),
  PETS("Pets"),
  EMOTES("Emotes")
}

class EliteViewModel(application: Application) : AndroidViewModel(application) {

  private val repository: EliteRepository =
    EliteRepository(EliteDatabase.getInstance(application).eliteDao())

  private val isSeeded = MutableStateFlow(false)

  val searchQuery = MutableStateFlow("")
  val selectedCollectionTab = MutableStateFlow(CollectionTab.ALL)

  private val collectionsFlow = combine(
    repository.guides,
    repository.characters,
    repository.vehicles,
    repository.weapons,
    repository.pets,
    repository.emotes
  ) { arr ->
    @Suppress("UNCHECKED_CAST")
    CollectionBundle(
      guides = arr[0] as List<GuideEntity>,
      characters = arr[1] as List<CharacterEntity>,
      vehicles = arr[2] as List<VehicleEntity>,
      weapons = arr[3] as List<WeaponEntity>,
      pets = arr[4] as List<PetEntity>,
      emotes = arr[5] as List<EmoteEntity>
    )
  }

  val uiState: StateFlow<EliteUiState> = combine(
    isSeeded,
    collectionsFlow,
    repository.favorites,
    repository.favoriteKeys,
    repository.settings
  ) { seeded, bundle, favorites, favKeys, settings ->
    if (!seeded && bundle.guides.isEmpty()) {
      EliteUiState.Loading
    } else {
      EliteUiState.Success(
        guides = bundle.guides,
        characters = bundle.characters,
        vehicles = bundle.vehicles,
        weapons = bundle.weapons,
        pets = bundle.pets,
        emotes = bundle.emotes,
        favorites = favorites,
        favoriteKeys = favKeys,
        settings = settings
      )
    }
  }.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = EliteUiState.Loading
  )

  init {
    viewModelScope.launch {
      repository.ensureSeeded()
      isSeeded.value = true
    }
  }

  fun toggleFavorite(itemType: ItemType, itemId: String) {
    viewModelScope.launch {
      repository.toggleFavorite(itemType, itemId)
    }
  }

  fun clearAllFavorites() {
    viewModelScope.launch {
      repository.clearAllFavorites()
    }
  }

  fun setDarkMode(enabled: Boolean) {
    val current = (uiState.value as? EliteUiState.Success)?.settings ?: AppSettingsEntity()
    viewModelScope.launch {
      repository.updateSettings(current.copy(darkModeEnabled = enabled))
    }
  }

  fun setAnimationsEnabled(enabled: Boolean) {
    val current = (uiState.value as? EliteUiState.Success)?.settings ?: AppSettingsEntity()
    viewModelScope.launch {
      repository.updateSettings(current.copy(animationsEnabled = enabled))
    }
  }

  fun setCompactGrid(enabled: Boolean) {
    val current = (uiState.value as? EliteUiState.Success)?.settings ?: AppSettingsEntity()
    viewModelScope.launch {
      repository.updateSettings(current.copy(compactGrid = enabled))
    }
  }

  fun selectCollectionTab(tab: CollectionTab) {
    selectedCollectionTab.value = tab
  }

  fun updateSearchQuery(query: String) {
    searchQuery.value = query
  }

  private data class CollectionBundle(
    val guides: List<GuideEntity>,
    val characters: List<CharacterEntity>,
    val vehicles: List<VehicleEntity>,
    val weapons: List<WeaponEntity>,
    val pets: List<PetEntity>,
    val emotes: List<EmoteEntity>
  )
}
