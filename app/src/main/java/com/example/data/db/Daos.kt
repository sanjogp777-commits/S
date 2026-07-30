package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
  @Query("SELECT * FROM user_settings WHERE id = 1")
  fun getUserSettings(): Flow<UserSettingsEntity?>

  @Query("SELECT * FROM user_settings WHERE id = 1")
  suspend fun getUserSettingsDirect(): UserSettingsEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun saveUserSettings(settings: UserSettingsEntity)
}

@Dao
interface ChatDao {
  @Query("SELECT * FROM chat_messages ORDER BY timestamp ASC")
  fun getAllMessages(): Flow<List<ChatMessageEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertMessage(message: ChatMessageEntity)

  @Query("DELETE FROM chat_messages")
  suspend fun clearChat()
}

@Dao
interface ChallengeDao {
  @Query("SELECT * FROM weekly_challenges")
  fun getChallenges(): Flow<List<ChallengeEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertChallenges(challenges: List<ChallengeEntity>)

  @Query("UPDATE weekly_challenges SET currentProgress = :progress, isCompleted = :completed WHERE id = :id")
  suspend fun updateProgress(id: String, progress: Int, completed: Boolean)
}
