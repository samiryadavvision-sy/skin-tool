package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
  entities = [
    GuideEntity::class,
    CharacterEntity::class,
    VehicleEntity::class,
    WeaponEntity::class,
    PetEntity::class,
    EmoteEntity::class,
    FavoriteEntity::class,
    AppSettingsEntity::class
  ],
  version = 2,
  exportSchema = false
)
abstract class EliteDatabase : RoomDatabase() {
  abstract fun eliteDao(): EliteDao

  companion object {
    @Volatile private var INSTANCE: EliteDatabase? = null

    fun getInstance(context: Context): EliteDatabase {
      return INSTANCE ?: synchronized(this) {
        INSTANCE ?: Room.databaseBuilder(
          context.applicationContext,
          EliteDatabase::class.java,
          "elite_skin_tool.db"
        )
          .fallbackToDestructiveMigration(dropAllTables = true)
          .build()
          .also { INSTANCE = it }
      }
    }
  }
}
