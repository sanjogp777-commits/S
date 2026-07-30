package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_settings")
data class UserSettingsEntity(
  @PrimaryKey val id: Int = 1,
  val playerName: String = "Sanjog Player",
  val deviceModel: String = "Realme Pad 2 Lite RMP2402",
  val sensGeneral: Float = 200f,
  val sensRedDot: Float = 200f,
  val sens2xScope: Float = 200f,
  val sens4xScope: Float = 200f,
  val sensAwmScope: Float = 200f,
  val sensFreeLook: Float = 200f,
  val crosshairStyle: String = "Hologram Cross",
  val crosshairColorHex: String = "#00FF88",
  val crosshairSizeDp: Float = 32f,
  val crosshairStrokeDp: Float = 3f,
  val crosshairOpacity: Float = 0.95f,
  val isAntiBanActive: Boolean = true,
  val isAntiBlacklistActive: Boolean = true,
  val isPerformanceModeActive: Boolean = true,
  val isHologramGreenActive: Boolean = true,
  val isObbVerified: Boolean = true,
  val isSpectatorAlertEnabled: Boolean = true,
  val targetFps: Int = 90,
  val headshotPercentage: Float = 95f,
  val playerLevel: Int = 18,
  val playerXp: Int = 4250,
  val equippedBadge: String = "Headshot God"
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
  @PrimaryKey(autoGenerate = true) val id: Int = 0,
  val senderName: String,
  val messageText: String,
  val senderBadge: String,
  val isSystemMessage: Boolean = false,
  val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "weekly_challenges")
data class ChallengeEntity(
  @PrimaryKey val id: String,
  val title: String,
  val description: String,
  val rewardTitle: String,
  val currentProgress: Int,
  val maxProgress: Int,
  val isCompleted: Boolean = false
)
