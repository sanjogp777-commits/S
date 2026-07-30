package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.ChallengeEntity
import com.example.data.db.ChatMessageEntity
import com.example.data.db.SanjogDatabase
import com.example.data.db.UserSettingsEntity
import com.example.data.repository.LeaderboardPlayer
import com.example.data.repository.RecordingClip
import com.example.data.repository.SanjogRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

data class SystemStatsState(
  val ramUsageMb: Int = 2840,
  val totalRamMb: Int = 6144, // 6GB RAM on Realme Pad 2 Lite
  val currentFps: Int = 89,
  val pingMs: Int = 18,
  val cpuTempCelsius: Float = 34.5f,
  val isBoosting: Boolean = false,
  val boostMessage: String? = null
)

data class SpectatorState(
  val currentCount: Int = 3,
  val threatLevel: String = "Medium Threat", // Low, Medium, Critical
  val proximityMeters: Int = 24,
  val isRadarSweeping: Boolean = true
)

data class ScreenRecorderState(
  val isRecording: Boolean = false,
  val elapsedSeconds: Int = 0,
  val resolution: String = "1080p 60FPS"
)

data class PracticeShotState(
  val totalShots: Int = 0,
  val headshots: Int = 0,
  val headshotPercentage: Int = 95,
  val lastShotType: String = "INITIALIZED"
)

data class LauncherState(
  val isLaunching: Boolean = false,
  val launchStatus: String? = null,
  val isInjectorActive: Boolean = true
)

class SanjogViewModel(application: Application) : AndroidViewModel(application) {

  private val db = SanjogDatabase.getDatabase(application)
  private val repository = SanjogRepository(
    userDao = db.userDao(),
    chatDao = db.chatDao(),
    challengeDao = db.challengeDao()
  )

  val userSettings: StateFlow<UserSettingsEntity?> = repository.userSettings
    .stateInViewModel(UserSettingsEntity())

  val chatMessages: StateFlow<List<ChatMessageEntity>> = repository.chatMessages
    .stateInViewModel(emptyList())

  val weeklyChallenges: StateFlow<List<ChallengeEntity>> = repository.weeklyChallenges
    .stateInViewModel(emptyList())

  private val _selectedTab = MutableStateFlow(0)
  val selectedTab: StateFlow<Int> = _selectedTab.asStateFlow()

  private val _systemStats = MutableStateFlow(SystemStatsState())
  val systemStats: StateFlow<SystemStatsState> = _systemStats.asStateFlow()

  private val _spectatorState = MutableStateFlow(SpectatorState())
  val spectatorState: StateFlow<SpectatorState> = _spectatorState.asStateFlow()

  private val _screenRecorderState = MutableStateFlow(ScreenRecorderState())
  val screenRecorderState: StateFlow<ScreenRecorderState> = _screenRecorderState.asStateFlow()

  private val _practiceState = MutableStateFlow(PracticeShotState())
  val practiceState: StateFlow<PracticeShotState> = _practiceState.asStateFlow()

  private val _launcherState = MutableStateFlow(LauncherState())
  val launcherState: StateFlow<LauncherState> = _launcherState.asStateFlow()

  val leaderboard: List<LeaderboardPlayer> = repository.getGlobalLeaderboard()
  val sampleRecordings: List<RecordingClip> = repository.getSampleRecordings()

  init {
    viewModelScope.launch {
      repository.ensureInitialData()
      startStatsSimulator()
      startSpectatorSimulator()
    }
  }

  fun launchFreeFireMax() {
    viewModelScope.launch {
      _launcherState.value = LauncherState(
        isLaunching = true,
        launchStatus = "Injecting Hologram Green OBB & 200 Sens into Free Fire MAX..."
      )
      delay(1500)
      _launcherState.value = LauncherState(
        isLaunching = false,
        launchStatus = "Free Fire MAX Injected! Floating Overlay & Anti-Ban Activated.",
        isInjectorActive = true
      )
    }
  }

  fun selectTab(index: Int) {
    _selectedTab.value = index
  }

  fun updateSensGeneral(value: Float) {
    updateSettings { it.copy(sensGeneral = value) }
  }

  fun updateSensRedDot(value: Float) {
    updateSettings { it.copy(sensRedDot = value) }
  }

  fun updateSens2x(value: Float) {
    updateSettings { it.copy(sens2xScope = value) }
  }

  fun updateSens4x(value: Float) {
    updateSettings { it.copy(sens4xScope = value) }
  }

  fun updateSensAwm(value: Float) {
    updateSettings { it.copy(sensAwmScope = value) }
  }

  fun updateSensFreeLook(value: Float) {
    updateSettings { it.copy(sensFreeLook = value) }
  }

  fun apply200MaxPreset() {
    updateSettings {
      it.copy(
        sensGeneral = 200f,
        sensRedDot = 200f,
        sens2xScope = 200f,
        sens4xScope = 200f,
        sensAwmScope = 200f,
        sensFreeLook = 200f,
        headshotPercentage = 95f
      )
    }
  }

  fun toggleAntiBan() {
    val current = userSettings.value ?: return
    updateSettings { it.copy(isAntiBanActive = !current.isAntiBanActive) }
  }

  fun toggleAntiBlacklist() {
    val current = userSettings.value ?: return
    updateSettings { it.copy(isAntiBlacklistActive = !current.isAntiBlacklistActive) }
  }

  fun togglePerformanceMode() {
    val current = userSettings.value ?: return
    updateSettings { it.copy(isPerformanceModeActive = !current.isPerformanceModeActive) }
  }

  fun toggleHologramGreen() {
    val current = userSettings.value ?: return
    updateSettings { it.copy(isHologramGreenActive = !current.isHologramGreenActive) }
  }

  fun toggleSpectatorAlert() {
    val current = userSettings.value ?: return
    updateSettings { it.copy(isSpectatorAlertEnabled = !current.isSpectatorAlertEnabled) }
  }

  fun updateCrosshairStyle(style: String) {
    updateSettings { it.copy(crosshairStyle = style) }
  }

  fun updateCrosshairColor(hex: String) {
    updateSettings { it.copy(crosshairColorHex = hex) }
  }

  fun updateCrosshairSize(sizeDp: Float) {
    updateSettings { it.copy(crosshairSizeDp = sizeDp) }
  }

  fun updateCrosshairStroke(strokeDp: Float) {
    updateSettings { it.copy(crosshairStrokeDp = strokeDp) }
  }

  fun updateCrosshairOpacity(opacity: Float) {
    updateSettings { it.copy(crosshairOpacity = opacity) }
  }

  fun setTargetFps(fps: Int) {
    updateSettings { it.copy(targetFps = fps) }
  }

  fun setEquippedBadge(badge: String) {
    updateSettings { it.copy(equippedBadge = badge) }
  }

  fun boostRamAndCleanLag() {
    viewModelScope.launch {
      _systemStats.value = _systemStats.value.copy(
        isBoosting = true,
        boostMessage = "Purging RAM cache & locked threads for Realme Pad 2 Lite..."
      )
      delay(1200)
      _systemStats.value = _systemStats.value.copy(
        ramUsageMb = 1850,
        currentFps = 90,
        pingMs = 14,
        isBoosting = false,
        boostMessage = "Lag-Free Ultra 90 FPS Performance Active! 1.0 GB RAM Freed."
      )
    }
  }

  fun toggleScreenRecorder() {
    viewModelScope.launch {
      val isRec = _screenRecorderState.value.isRecording
      if (!isRec) {
        _screenRecorderState.value = ScreenRecorderState(isRecording = true, elapsedSeconds = 0)
        // Timer loop
        while (_screenRecorderState.value.isRecording) {
          delay(1000)
          val secs = _screenRecorderState.value.elapsedSeconds + 1
          _screenRecorderState.value = _screenRecorderState.value.copy(elapsedSeconds = secs)
        }
      } else {
        _screenRecorderState.value = _screenRecorderState.value.copy(isRecording = false)
      }
    }
  }

  fun simulateShot(isHeadshot: Boolean) {
    val current = _practiceState.value
    val newShots = current.totalShots + 1
    val newHeadshots = current.headshots + if (isHeadshot) 1 else 0
    val pct = if (newShots > 0) ((newHeadshots.toFloat() / newShots) * 100).toInt() else 95
    _practiceState.value = PracticeShotState(
      totalShots = newShots,
      headshots = newHeadshots,
      headshotPercentage = pct,
      lastShotType = if (isHeadshot) "HEADSHOT! 95% Hologram Lock" else "Body Damage (Drag Upward!)"
    )
  }

  fun sendSquadMessage(text: String) {
    if (text.isBlank()) return
    viewModelScope.launch {
      val current = userSettings.value
      val sender = current?.playerName ?: "Sanjog Player"
      val badge = current?.equippedBadge ?: "Headshot God"
      repository.sendChatMessage(sender, text, badge)
    }
  }

  fun sendQuickCallout(callout: String) {
    sendSquadMessage("[SQUAD CALLOUT]: $callout")
  }

  fun completeChallenge(id: String) {
    viewModelScope.launch {
      repository.completeChallenge(id)
    }
  }

  private fun updateSettings(transform: (UserSettingsEntity) -> UserSettingsEntity) {
    viewModelScope.launch {
      val current = userSettings.value ?: UserSettingsEntity()
      repository.updateUserSettings(transform(current))
    }
  }

  private fun startStatsSimulator() {
    viewModelScope.launch {
      while (true) {
        delay(3000)
        if (!_systemStats.value.isBoosting) {
          val fpsVariance = (-2..2).random()
          val pingVariance = (-3..3).random()
          val targetFps = userSettings.value?.targetFps ?: 90
          val baseFps = if (userSettings.value?.isPerformanceModeActive == true) targetFps else 60
          _systemStats.value = _systemStats.value.copy(
            currentFps = (baseFps + fpsVariance).coerceIn(45, 120),
            pingMs = (18 + pingVariance).coerceIn(10, 45)
          )
        }
      }
    }
  }

  private fun startSpectatorSimulator() {
    viewModelScope.launch {
      while (true) {
        delay(7000)
        val count = (1..6).random()
        val meters = (8..45).random()
        val threat = when {
          count >= 5 -> "CRITICAL THREAT"
          count >= 3 -> "High Threat"
          else -> "Low Threat"
        }
        _spectatorState.value = SpectatorState(
          currentCount = count,
          threatLevel = threat,
          proximityMeters = meters,
          isRadarSweeping = true
        )
      }
    }
  }

  private fun <T> kotlinx.coroutines.flow.Flow<T>.stateInViewModel(initialValue: T): StateFlow<T> {
    val state = MutableStateFlow(initialValue)
    viewModelScope.launch {
      collect { value ->
        if (value != null) {
          state.value = value
        }
      }
    }
    return state.asStateFlow()
  }
}
