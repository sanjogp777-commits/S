package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.GpsFixed
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.db.UserSettingsEntity
import com.example.ui.components.CommunityLeaderboardAndChat
import com.example.ui.components.CrosshairCanvas
import com.example.ui.components.GameAdderPanel
import com.example.ui.components.ObbAntiBanShieldCard
import com.example.ui.components.PerformanceModePanel
import com.example.ui.components.SensitivityControls
import com.example.ui.components.SpectatorHudOverlay
import com.example.ui.components.TopHeaderBanner
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.FireOrange
import com.example.ui.theme.HologramGreen

@Composable
fun SanjogMainScreen(
  viewModel: SanjogViewModel
) {
  val userSettings by viewModel.userSettings.collectAsStateWithLifecycle()
  val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
  val systemStats by viewModel.systemStats.collectAsStateWithLifecycle()
  val spectatorState by viewModel.spectatorState.collectAsStateWithLifecycle()
  val recorderState by viewModel.screenRecorderState.collectAsStateWithLifecycle()
  val practiceState by viewModel.practiceState.collectAsStateWithLifecycle()
  val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
  val weeklyChallenges by viewModel.weeklyChallenges.collectAsStateWithLifecycle()
  val launcherState by viewModel.launcherState.collectAsStateWithLifecycle()
  val installedGames by viewModel.installedGames.collectAsStateWithLifecycle()

  val currentSettings = userSettings ?: UserSettingsEntity()

  Scaffold(
    bottomBar = {
      SanjogBottomNav(
        selectedTab = selectedTab,
        onTabSelected = { viewModel.selectTab(it) }
      )
    },
    containerColor = Color(0xFF08080A)
  ) { innerPadding ->
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      // Top Header Banner with Device Info & Level
      item {
        TopHeaderBanner(userSettings = currentSettings)
      }

      // Tab Specific Views
      when (selectedTab) {
        0 -> { // Dashboard & Anti-Ban Injector
          item {
            ObbAntiBanShieldCard(
              userSettings = currentSettings,
              launcherState = launcherState,
              onToggleAntiBan = { viewModel.toggleAntiBan() },
              onToggleAntiBlacklist = { viewModel.toggleAntiBlacklist() },
              onToggleHologramGreen = { viewModel.toggleHologramGreen() },
              onLaunchFreeFireMax = { viewModel.launchFreeFireMax() }
            )
          }
          item {
            GameAdderPanel(
              gamesList = installedGames,
              launcherState = launcherState,
              onLaunchGame = { viewModel.launchGameWithInjector(it) },
              onToggleGameAdded = { viewModel.toggleGameAdded(it) },
              onAddCustomGame = { name, pkg -> viewModel.addNewCustomGame(name, pkg) }
            )
          }
          item {
            SensitivityControls(
              userSettings = currentSettings,
              onSensGeneralChanged = { viewModel.updateSensGeneral(it) },
              onSensRedDotChanged = { viewModel.updateSensRedDot(it) },
              onSens2xChanged = { viewModel.updateSens2x(it) },
              onSens4xChanged = { viewModel.updateSens4x(it) },
              onSensAwmChanged = { viewModel.updateSensAwm(it) },
              onSensFreeLookChanged = { viewModel.updateSensFreeLook(it) },
              onApply200Preset = { viewModel.apply200MaxPreset() }
            )
          }
        }

        1 -> { // 200 Sensitivity Studio
          item {
            SensitivityControls(
              userSettings = currentSettings,
              onSensGeneralChanged = { viewModel.updateSensGeneral(it) },
              onSensRedDotChanged = { viewModel.updateSensRedDot(it) },
              onSens2xChanged = { viewModel.updateSens2x(it) },
              onSens4xChanged = { viewModel.updateSens4x(it) },
              onSensAwmChanged = { viewModel.updateSensAwm(it) },
              onSensFreeLookChanged = { viewModel.updateSensFreeLook(it) },
              onApply200Preset = { viewModel.apply200MaxPreset() }
            )
          }
        }

        2 -> { // Hologram Crosshair Studio
          item {
            CrosshairCanvas(
              userSettings = currentSettings,
              onStyleSelected = { viewModel.updateCrosshairStyle(it) },
              onColorSelected = { viewModel.updateCrosshairColor(it) },
              onSizeChanged = { viewModel.updateCrosshairSize(it) },
              onStrokeChanged = { viewModel.updateCrosshairStroke(it) },
              onOpacityChanged = { viewModel.updateCrosshairOpacity(it) },
              onPracticeShot = { viewModel.simulateShot(it) },
              lastShotFeedback = practiceState.lastShotType
            )
          }
        }

        3 -> { // Spectator & Threat Radar
          item {
            SpectatorHudOverlay(
              spectatorState = spectatorState,
              isAlertEnabled = currentSettings.isSpectatorAlertEnabled,
              onToggleAlert = { viewModel.toggleSpectatorAlert() }
            )
          }
        }

        4 -> { // Performance Mode & Screen Recorder
          item {
            PerformanceModePanel(
              userSettings = currentSettings,
              systemStats = systemStats,
              recorderState = recorderState,
              recordingsList = viewModel.sampleRecordings,
              onTogglePerformanceMode = { viewModel.togglePerformanceMode() },
              onTargetFpsSelected = { viewModel.setTargetFps(it) },
              onBoostRam = { viewModel.boostRamAndCleanLag() },
              onToggleRecord = { viewModel.toggleScreenRecorder() }
            )
          }
        }

        5 -> { // Leaderboard & Chat
          item {
            CommunityLeaderboardAndChat(
              userSettings = currentSettings,
              leaderboard = viewModel.leaderboard,
              challenges = weeklyChallenges,
              chatMessages = chatMessages,
              onEquipBadge = { viewModel.setEquippedBadge(it) },
              onCompleteChallenge = { viewModel.completeChallenge(it) },
              onSendMessage = { viewModel.sendSquadMessage(it) },
              onSendCallout = { viewModel.sendQuickCallout(it) }
            )
          }
        }
      }
    }
  }
}

@Composable
private fun SanjogBottomNav(
  selectedTab: Int,
  onTabSelected: (Int) -> Unit
) {
  NavigationBar(
    containerColor = Color(0xFF121824),
    tonalElevation = 8.dp,
    modifier = Modifier
      .windowInsetsPadding(WindowInsets.navigationBars)
      .testTag("sanjog_bottom_nav")
  ) {
    val items = listOf(
      Triple(0, "Dashboard", Icons.Default.Dashboard),
      Triple(1, "200 Sens", Icons.Default.Tune),
      Triple(2, "Crosshair", Icons.Default.GpsFixed),
      Triple(3, "Radar", Icons.Default.Radar),
      Triple(4, "Booster", Icons.Default.RocketLaunch),
      Triple(5, "Squad Chat", Icons.AutoMirrored.Filled.Chat)
    )

    items.forEach { (index, label, icon) ->
      val isSelected = selectedTab == index
      NavigationBarItem(
        selected = isSelected,
        onClick = { onTabSelected(index) },
        icon = {
          Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (isSelected) Color.Black else Color.Gray,
            modifier = Modifier.size(20.dp)
          )
        },
        label = {
          Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
              fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
              fontSize = 10.sp,
              color = if (isSelected) HologramGreen else Color.Gray
            )
          )
        },
        colors = NavigationBarItemDefaults.colors(
          indicatorColor = HologramGreen
        )
      )
    }
  }
}
