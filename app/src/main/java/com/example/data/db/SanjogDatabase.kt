package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
  entities = [
    UserSettingsEntity::class,
    ChatMessageEntity::class,
    ChallengeEntity::class
  ],
  version = 1,
  exportSchema = false
)
abstract class SanjogDatabase : RoomDatabase() {
  abstract fun userDao(): UserDao
  abstract fun chatDao(): ChatDao
  abstract fun challengeDao(): ChallengeDao

  companion object {
    @Volatile
    private var INSTANCE: SanjogDatabase? = null

    fun getDatabase(context: Context): SanjogDatabase {
      return INSTANCE ?: synchronized(this) {
        val instance = Room.databaseBuilder(
          context.applicationContext,
          SanjogDatabase::class.java,
          "sanjog_panel_db"
        ).fallbackToDestructiveMigration(dropAllTables = true).build()
        INSTANCE = instance
        instance
      }
    }
  }
}
