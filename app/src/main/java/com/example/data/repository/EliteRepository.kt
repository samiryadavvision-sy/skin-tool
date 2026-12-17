package com.example.data.repository

import com.example.data.local.AppSettingsEntity
import com.example.data.local.CharacterEntity
import com.example.data.local.EliteDao
import com.example.data.local.EmoteEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.GuideEntity
import com.example.data.local.ItemType
import com.example.data.local.PetEntity
import com.example.data.local.VehicleEntity
import com.example.data.local.WeaponEntity
import com.example.data.seed.EliteSeedData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class EliteRepository(private val dao: EliteDao) {

  val guides: Flow<List<GuideEntity>> = dao.observeGuides()
  val characters: Flow<List<CharacterEntity>> = dao.observeCharacters()
  val vehicles: Flow<List<VehicleEntity>> = dao.observeVehicles()
  val weapons: Flow<List<WeaponEntity>> = dao.observeWeapons()
  val pets: Flow<List<PetEntity>> = dao.observePets()
  val emotes: Flow<List<EmoteEntity>> = dao.observeEmotes()
  val favorites: Flow<List<FavoriteEntity>> = dao.observeFavorites()
  val favoriteKeys: Flow<Set<String>> =
    dao.observeFavorites().map { list -> list.map { it.compositeKey }.toSet() }
  val settings: Flow<AppSettingsEntity> =
    dao.observeSettings().map { it ?: AppSettingsEntity() }

  suspend fun ensureSeeded() {
    if (dao.countGuides() == 0) {
      dao.insertGuides(EliteSeedData.guides)
    }
    if (dao.countCharacters() == 0) {
      dao.insertCharacters(EliteSeedData.characters)
    }
    if (dao.countVehicles() == 0) {
      dao.insertVehicles(EliteSeedData.vehicles)
    }
    if (dao.countWeapons() == 0) {
      dao.insertWeapons(EliteSeedData.weapons)
    }
    if (dao.countPets() == 0) {
      dao.insertPets(EliteSeedData.pets)
    }
    if (dao.countEmotes() == 0) {
      dao.insertEmotes(EliteSeedData.emotes)
    }
    if (dao.getSettingsOnce() == null) {
      dao.saveSettings(AppSettingsEntity())
    }
  }

  suspend fun toggleFavorite(itemType: ItemType, itemId: String) {
    val key = compositeKey(itemType, itemId)
    if (dao.isFavorite(key)) {
      dao.deleteFavorite(key)
    } else {
      dao.insertFavorite(
        FavoriteEntity(
          compositeKey = key,
          itemType = itemType.name,
          itemId = itemId
        )
      )
    }
  }

  suspend fun clearAllFavorites() {
    dao.clearFavorites()
  }

  suspend fun updateSettings(settings: AppSettingsEntity) {
    dao.saveSettings(settings)
  }

  companion object {
    fun compositeKey(itemType: ItemType, itemId: String): String = "${itemType.name}:$itemId"
  }
}
