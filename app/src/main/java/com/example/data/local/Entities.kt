package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class ItemType(val label: String) {
  GUIDE("Guide"),
  CHARACTER("Character"),
  VEHICLE("Vehicle"),
  WEAPON("Weapon"),
  PET("Pet"),
  EMOTE("Emote")
}

@Entity(tableName = "guides")
data class GuideEntity(
  @PrimaryKey val id: String,
  val title: String,
  val category: String,
  val difficulty: String,
  val readMinutes: Int,
  val summary: String,
  val tacticalSteps: String, // Separated by "||"
  val proChecklist: String,  // Separated by "||"
  val recommendedLoadout: String,
  val accentColorKey: String,
  val sortOrder: Int
)

@Entity(tableName = "characters")
data class CharacterEntity(
  @PrimaryKey val id: String,
  val name: String,
  val role: String,
  val abilityName: String,
  val abilityDescription: String,
  val skillsInfo: String,
  val bestCombinations: String,
  val power: Int,
  val mobility: Int,
  val defense: Int,
  val precision: Int,
  val utility: Int,
  val description: String,
  val accentColorKey: String,
  val visualVariant: Int
)

@Entity(tableName = "vehicles")
data class VehicleEntity(
  @PrimaryKey val id: String,
  val name: String,
  val category: String,
  val speed: Int,
  val handling: Int,
  val durability: Int,
  val topSpeedLabel: String,
  val description: String,
  val accentColorKey: String,
  val visualVariant: Int
)

@Entity(tableName = "weapons")
data class WeaponEntity(
  @PrimaryKey val id: String,
  val name: String,
  val category: String,
  val damage: Int,
  val accuracy: Int,
  val range: Int,
  val reloadSpeed: Int,
  val fireRate: Int,
  val description: String,
  val bestAttachments: String,
  val accentColorKey: String,
  val visualVariant: Int
)

@Entity(tableName = "pets")
data class PetEntity(
  @PrimaryKey val id: String,
  val name: String,
  val rarity: String,
  val abilityName: String,
  val abilityDescription: String,
  val skillDescription: String,
  val petCombinations: String,
  val supportStat: Int,
  val speedStat: Int,
  val auraRange: Int,
  val cooldownStat: Int,
  val accentColorKey: String,
  val visualVariant: Int
)

@Entity(tableName = "emotes")
data class EmoteEntity(
  @PrimaryKey val id: String,
  val name: String,
  val category: String,
  val rarity: String,
  val durationSec: Float,
  val actionCue: String,
  val comboTip: String,
  val description: String,
  val styleScore: Int,
  val energyLevel: Int,
  val flairRating: Int,
  val accentColorKey: String,
  val visualVariant: Int
)

@Entity(tableName = "favorites")
data class FavoriteEntity(
  @PrimaryKey val compositeKey: String,
  val itemType: String,
  val itemId: String,
  val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "app_settings")
data class AppSettingsEntity(
  @PrimaryKey val id: Int = 1,
  val darkModeEnabled: Boolean = true,
  val animationsEnabled: Boolean = true,
  val compactGrid: Boolean = false
)
