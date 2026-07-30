package com.example.data.repository

import com.example.data.db.ChallengeDao
import com.example.data.db.ChatDao
import com.example.data.db.ChatMessageEntity
import com.example.data.db.ChallengeEntity
import com.example.data.db.UserDao
import com.example.data.db.UserSettingsEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

data class LeaderboardPlayer(
  val rank: Int,
  val playerName: String,
  val headshotRate: Int, // e.g. 98%
  val deviceModel: String,
  val points: Int,
  val badge: String,
  val avatarColorHex: String
)

data class RecordingClip(
  val id: String,
  val title: String,
  val duration: String,
  val timestamp: String,
  val fileSize: String,
  val headshotsCount: Int
)

class SanjogRepository(
  private val userDao: UserDao,
  private val chatDao: ChatDao,
  private val challengeDao: ChallengeDao
) {
  val userSettings: Flow<UserSettingsEntity?> = userDao.getUserSettings()
  val chatMessages: Flow<List<ChatMessageEntity>> = chatDao.getAllMessages()
  val weeklyChallenges: Flow<List<ChallengeEntity>> = challengeDao.getChallenges()

  suspend fun ensureInitialData() {
    val existing = userDao.getUserSettingsDirect()
    if (existing == null) {
      userDao.saveUserSettings(UserSettingsEntity())
    }

    val existingChallenges = challengeDao.getChallenges().firstOrNull()
    if (existingChallenges.isNullOrEmpty()) {
      challengeDao.insertChallenges(
        listOf(
          ChallengeEntity(
            id = "c1",
            title = "Headshot Master 95%",
            description = "Land 50 headshots using 200 Max Sensitivity mode",
            rewardTitle = "Hologram Green Crosshair Skin + 500 XP",
            currentProgress = 38,
            maxProgress = 50
          ),
          ChallengeEntity(
            id = "c2",
            title = "Realme Pad Optimizer",
            description = "Play 5 matches in Ultra Lag-Free 90 FPS performance mode",
            rewardTitle = "Anti-Ban Shield Badge + 300 XP",
            currentProgress = 4,
            maxProgress = 5
          ),
          ChallengeEntity(
            id = "c3",
            title = "Spectator Threat Defense",
            description = "Detect 15 incoming gameplay spectators with HUD Alert",
            rewardTitle = "Threat Radar Aura + 400 XP",
            currentProgress = 12,
            maxProgress = 15
          ),
          ChallengeEntity(
            id = "c4",
            title = "Squad Tactical Chat",
            description = "Send 10 voice or callout messages in Squad Chat",
            rewardTitle = "Tactical Leader Title + 250 XP",
            currentProgress = 7,
            maxProgress = 10
          )
        )
      )
    }

    val existingChat = chatDao.getAllMessages().firstOrNull()
    if (existingChat.isNullOrEmpty()) {
      val now = System.currentTimeMillis()
      chatDao.insertMessage(
        ChatMessageEntity(
          senderName = "System",
          messageText = "Anti-Ban & Anti-Blacklist Protection Shield V2.104 active on Realme Pad 2 Lite.",
          senderBadge = "Shield System",
          isSystemMessage = true,
          timestamp = now - 600000
        )
      )
      chatDao.insertMessage(
        ChatMessageEntity(
          senderName = "Aman_Pro",
          messageText = "Yo Sanjog! Is your 200 sensitivity set up for 95% headshots?",
          senderBadge = "PRO",
          timestamp = now - 300000
        )
      )
      chatDao.insertMessage(
        ChatMessageEntity(
          senderName = "Rohan_FF",
          messageText = "Enemies rotating to Clock Tower! Use green hologram ping!",
          senderBadge = "Sniper",
          timestamp = now - 120000
        )
      )
    }
  }

  suspend fun updateUserSettings(settings: UserSettingsEntity) {
    userDao.saveUserSettings(settings)
  }

  suspend fun sendChatMessage(sender: String, message: String, badge: String) {
    chatDao.insertMessage(
      ChatMessageEntity(
        senderName = sender,
        messageText = message,
        senderBadge = badge,
        isSystemMessage = false
      )
    )
  }

  suspend fun completeChallenge(id: String) {
    val challenges = challengeDao.getChallenges().firstOrNull() ?: return
    val target = challenges.find { it.id == id } ?: return
    challengeDao.updateProgress(id, target.maxProgress, true)
    
    // Also give XP and level up
    val currentSettings = userDao.getUserSettingsDirect() ?: UserSettingsEntity()
    val newXp = currentSettings.playerXp + 500
    val newLevel = (newXp / 500) + 1
    userDao.saveUserSettings(
      currentSettings.copy(
        playerXp = newXp,
        playerLevel = newLevel
      )
    )
  }

  fun getGlobalLeaderboard(): List<LeaderboardPlayer> {
    return listOf(
      LeaderboardPlayer(1, "Sanjog_RMP2402", 98, "Realme Pad 2 Lite", 14850, "Headshot God", "#00FF88"),
      LeaderboardPlayer(2, "Viper_AimFF", 97, "Realme Pad 2 Lite", 13920, "Hologram Master", "#00E5FF"),
      LeaderboardPlayer(3, "Ghost_Killer", 96, "Realme GT Neo", 12800, "Anti-Ban Shield", "#FF5722"),
      LeaderboardPlayer(4, "Alpha_Headshot", 95, "Realme 11 Pro+", 11950, "95% Auto-Aim", "#8B5CF6"),
      LeaderboardPlayer(5, "Shadow_Sniper", 95, "Realme Pad 2", 11200, "OBB Verified", "#10B981"),
      LeaderboardPlayer(6, "Neon_Gamer", 94, "Realme Narzo 60", 10400, "Squad Leader", "#EAB308"),
      LeaderboardPlayer(7, "Ranger_X", 93, "Realme Pad 2 Lite", 9800, "Sanjog Fan", "#3B82F6"),
      LeaderboardPlayer(8, "Titan_Aim", 92, "Realme C55", 9100, "Crosshair Pro", "#EC4899")
    )
  }

  fun getSampleRecordings(): List<RecordingClip> {
    return listOf(
      RecordingClip("rec_1", "Clutch 1v4 Headshot Rampage", "00:45", "10 mins ago", "34.2 MB", 4),
      RecordingClip("rec_2", "Clock Tower Hologram Green 95% Drag", "01:12", "1 hour ago", "58.1 MB", 6),
      RecordingClip("rec_3", "AWM Scope 200 Sens Long Shot", "00:28", "3 hours ago", "21.5 MB", 2),
      RecordingClip("rec_4", "Squad Final Circle Victory", "02:05", "Yesterday", "92.0 MB", 8)
    )
  }
}
