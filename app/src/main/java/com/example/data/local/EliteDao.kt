package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EliteDao {
  @Query("SELECT * FROM guides ORDER BY sortOrder ASC")
  fun observeGuides(): Flow<List<GuideEntity>>

  @Query("SELECT COUNT(*) FROM guides")
  suspend fun countGuides(): Int

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertGuides(items: List<GuideEntity>)

  @Query("SELECT * FROM characters ORDER BY name ASC")
  fun observeCharacters(): Flow<List<CharacterEntity>>

  @Query("SELECT COUNT(*) FROM characters")
  suspend fun countCharacters(): Int

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertCharacters(items: List<CharacterEntity>)

  @Query("SELECT * FROM vehicles ORDER BY category ASC, name ASC")
  fun observeVehicles(): Flow<List<VehicleEntity>>

  @Query("SELECT COUNT(*) FROM vehicles")
  suspend fun countVehicles(): Int

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertVehicles(items: List<VehicleEntity>)

  @Query("SELECT * FROM weapons ORDER BY category ASC, name ASC")
  fun observeWeapons(): Flow<List<WeaponEntity>>

  @Query("SELECT COUNT(*) FROM weapons")
  suspend fun countWeapons(): Int

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertWeapons(items: List<WeaponEntity>)

  @Query("SELECT * FROM pets ORDER BY rarity ASC, name ASC")
  fun observePets(): Flow<List<PetEntity>>

  @Query("SELECT COUNT(*) FROM pets")
  suspend fun countPets(): Int

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertPets(items: List<PetEntity>)

  @Query("SELECT * FROM emotes ORDER BY rarity ASC, name ASC")
  fun observeEmotes(): Flow<List<EmoteEntity>>

  @Query("SELECT COUNT(*) FROM emotes")
  suspend fun countEmotes(): Int

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertEmotes(items: List<EmoteEntity>)

  @Query("SELECT * FROM favorites ORDER BY createdAt DESC")
  fun observeFavorites(): Flow<List<FavoriteEntity>>

  @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE compositeKey = :compositeKey)")
  suspend fun isFavorite(compositeKey: String): Boolean

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertFavorite(favorite: FavoriteEntity)

  @Query("DELETE FROM favorites WHERE compositeKey = :compositeKey")
  suspend fun deleteFavorite(compositeKey: String)

  @Query("DELETE FROM favorites")
  suspend fun clearFavorites()

  @Query("SELECT * FROM app_settings WHERE id = 1")
  fun observeSettings(): Flow<AppSettingsEntity?>

  @Query("SELECT * FROM app_settings WHERE id = 1")
  suspend fun getSettingsOnce(): AppSettingsEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun saveSettings(settings: AppSettingsEntity)
}
