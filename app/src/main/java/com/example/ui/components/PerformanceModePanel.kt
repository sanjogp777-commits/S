package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.FiberManualRecord
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.StopCircle
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.UserSettingsEntity
import com.example.data.repository.RecordingClip
import com.example.ui.ScreenRecorderState
import com.example.ui.SystemStatsState
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.FireOrange
import com.example.ui.theme.HologramGreen

@Composable
fun PerformanceModePanel(
  userSettings: UserSettingsEntity,
  systemStats: SystemStatsState,
  recorderState: ScreenRecorderState,
  recordingsList: List<RecordingClip>,
  onTogglePerformanceMode: () -> Unit,
  onTargetFpsSelected: (Int) -> Unit,
  onBoostRam: () -> Unit,
  onToggleRecord: () -> Unit,
  modifier: Modifier = Modifier
) {
  Card(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color(0xFF121824)),
    border = androidx.compose.foundation.BorderStroke(1.dp, HologramGreen.copy(alpha = 0.3f))
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      // Header
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Default.RocketLaunch,
            contentDescription = "Performance Mode",
            tint = HologramGreen,
            modifier = Modifier.size(24.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "LAG-FREE PERFORMANCE & SCREEN RECORDER",
            style = MaterialTheme.typography.titleMedium.copy(
              fontWeight = FontWeight.Bold,
              color = Color.White
            )
          )
        }

        Switch(
          checked = userSettings.isPerformanceModeActive,
          onCheckedChange = { onTogglePerformanceMode() },
          colors = SwitchDefaults.colors(
            checkedThumbColor = Color.Black,
            checkedTrackColor = HologramGreen,
            uncheckedTrackColor = Color(0xFF1C2433)
          ),
          modifier = Modifier.testTag("performance_mode_switch")
        )
      }

      Spacer(modifier = Modifier.height(12.dp))

      // Stats Row
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        StatBoxItem(
          title = "FPS Rate",
          value = "${systemStats.currentFps} FPS",
          color = HologramGreen,
          modifier = Modifier.weight(1f)
        )
        StatBoxItem(
          title = "RAM Memory",
          value = "${systemStats.ramUsageMb} / ${systemStats.totalRamMb} MB",
          color = CyberCyan,
          modifier = Modifier.weight(1f)
        )
        StatBoxItem(
          title = "Ping Latency",
          value = "${systemStats.pingMs} ms",
          color = FireOrange,
          modifier = Modifier.weight(1f)
        )
      }

      Spacer(modifier = Modifier.height(12.dp))

      // Target FPS Selector
      Text(
        text = "Select Maximum Refresh Rate:",
        style = MaterialTheme.typography.labelMedium.copy(color = Color.LightGray)
      )
      Spacer(modifier = Modifier.height(6.dp))
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        listOf(60, 90, 120).forEach { fps ->
          val isSelected = userSettings.targetFps == fps
          Button(
            onClick = { onTargetFpsSelected(fps) },
            modifier = Modifier
              .weight(1f)
              .height(40.dp),
            colors = ButtonDefaults.buttonColors(
              containerColor = if (isSelected) HologramGreen else Color(0xFF1C2433),
              contentColor = if (isSelected) Color.Black else Color.White
            ),
            shape = RoundedCornerShape(8.dp)
          ) {
            Text(
              text = "$fps FPS",
              style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      // RAM Cleaner & Purge Button
      Button(
        onClick = onBoostRam,
        modifier = Modifier
          .fillMaxWidth()
          .height(44.dp)
          .testTag("boost_ram_button"),
        colors = ButtonDefaults.buttonColors(
          containerColor = Color(0xFF1C2433),
          contentColor = HologramGreen
        ),
        shape = RoundedCornerShape(8.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, HologramGreen)
      ) {
        if (systemStats.isBoosting) {
          CircularProgressIndicator(
            modifier = Modifier.size(18.dp),
            color = HologramGreen,
            strokeWidth = 2.dp
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(text = "BOOSTING REALME PAD...", style = MaterialTheme.typography.labelLarge)
        } else {
          Icon(
            imageVector = Icons.Default.CleaningServices,
            contentDescription = "Clean RAM",
            tint = HologramGreen,
            modifier = Modifier.size(18.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "ONE-TAP RAM PURGE & LAG FIX BOOST",
            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
          )
        }
      }

      if (systemStats.boostMessage != null) {
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = systemStats.boostMessage,
          style = MaterialTheme.typography.labelSmall.copy(color = CyberCyan)
        )
      }

      Spacer(modifier = Modifier.height(18.dp))

      // Built-in Screen Recorder Section
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Default.Videocam,
            contentDescription = "Recorder",
            tint = FireOrange,
            modifier = Modifier.size(22.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "BUILT-IN SCREEN RECORDER",
            style = MaterialTheme.typography.titleMedium.copy(
              fontWeight = FontWeight.Bold,
              color = Color.White
            )
          )
        }

        if (recorderState.isRecording) {
          Row(
            modifier = Modifier
              .clip(RoundedCornerShape(6.dp))
              .background(Color.Red)
              .padding(horizontal = 8.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(
              imageVector = Icons.Default.FiberManualRecord,
              contentDescription = "REC",
              tint = Color.White,
              modifier = Modifier.size(12.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            val mins = recorderState.elapsedSeconds / 60
            val secs = recorderState.elapsedSeconds % 60
            Text(
              text = String.format("%02d:%02d", mins, secs),
              style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
                color = Color.White
              )
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      Button(
        onClick = onToggleRecord,
        modifier = Modifier
          .fillMaxWidth()
          .height(48.dp)
          .testTag("toggle_recorder_button"),
        colors = ButtonDefaults.buttonColors(
          containerColor = if (recorderState.isRecording) Color.Red else FireOrange,
          contentColor = Color.White
        ),
        shape = RoundedCornerShape(10.dp)
      ) {
        Icon(
          imageVector = if (recorderState.isRecording) Icons.Default.StopCircle else Icons.Default.FiberManualRecord,
          contentDescription = "Record Action",
          modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = if (recorderState.isRecording) "STOP RECORDER & SAVE CLIPS" else "START CAPTURING 1080P GAMEPLAY",
          style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
        )
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Recorded Gameplay Clips List
      Text(
        text = "Captured Gaming Moments Gallery:",
        style = MaterialTheme.typography.labelMedium.copy(color = Color.LightGray)
      )
      Spacer(modifier = Modifier.height(8.dp))

      recordingsList.forEach { clip ->
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF0A0E17))
            .border(1.dp, Color.Gray.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
            .padding(10.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Default.PlayCircle,
                contentDescription = "Play Clip",
                tint = HologramGreen,
                modifier = Modifier.size(28.dp)
              )
              Spacer(modifier = Modifier.width(10.dp))
              Column {
                Text(
                  text = clip.title,
                  style = MaterialTheme.typography.bodySmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                  )
                )
                Text(
                  text = "${clip.duration} • ${clip.fileSize} • ${clip.headshotsCount} Headshots",
                  style = MaterialTheme.typography.labelSmall.copy(color = Color.Gray, fontSize = 10.sp)
                )
              }
            }

            Text(
              text = clip.timestamp,
              style = MaterialTheme.typography.labelSmall.copy(color = CyberCyan, fontSize = 10.sp)
            )
          }
        }
      }
    }
  }
}

@Composable
private fun StatBoxItem(
  title: String,
  value: String,
  color: Color,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .clip(RoundedCornerShape(8.dp))
      .background(Color(0xFF0A0E17))
      .border(1.dp, color.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
      .padding(10.dp)
  ) {
    Column {
      Text(
        text = title,
        style = MaterialTheme.typography.labelSmall.copy(color = Color.Gray, fontSize = 10.sp)
      )
      Spacer(modifier = Modifier.height(2.dp))
      Text(
        text = value,
        style = MaterialTheme.typography.labelMedium.copy(
          fontWeight = FontWeight.Bold,
          color = color
        )
      )
    }
  }
}
