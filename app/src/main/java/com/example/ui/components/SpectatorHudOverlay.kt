package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.SpectatorState
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.FireOrange
import com.example.ui.theme.HologramGreen

@Composable
fun SpectatorHudOverlay(
  spectatorState: SpectatorState,
  isAlertEnabled: Boolean,
  onToggleAlert: () -> Unit,
  modifier: Modifier = Modifier
) {
  // Radar sweep animation
  val infiniteTransition = rememberInfiniteTransition(label = "radar")
  val radarRadius by infiniteTransition.animateFloat(
    initialValue = 10f,
    targetValue = 90f,
    animationSpec = infiniteRepeatable(
      animation = tween(2000, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "sweep"
  )

  Card(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color(0xFF121824)),
    border = androidx.compose.foundation.BorderStroke(1.dp, HologramGreen.copy(alpha = 0.3f))
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Default.RemoveRedEye,
            contentDescription = "Spectator Radar",
            tint = FireOrange,
            modifier = Modifier.size(24.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "SPECTATOR COUNT & THREAT RADAR HUD",
            style = MaterialTheme.typography.titleMedium.copy(
              fontWeight = FontWeight.Bold,
              color = Color.White
            )
          )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = "Alerts",
            style = MaterialTheme.typography.labelSmall.copy(color = Color.LightGray)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Switch(
            checked = isAlertEnabled,
            onCheckedChange = { onToggleAlert() },
            colors = SwitchDefaults.colors(
              checkedThumbColor = Color.Black,
              checkedTrackColor = FireOrange,
              uncheckedTrackColor = Color(0xFF1C2433)
            ),
            modifier = Modifier.testTag("spectator_alert_switch")
          )
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Animated Radar Canvas Graphic
        Box(
          modifier = Modifier
            .size(130.dp)
            .clip(CircleShape)
            .background(Color(0xFF070B12))
            .border(2.dp, FireOrange.copy(alpha = 0.6f), CircleShape),
          contentAlignment = Alignment.Center
        ) {
          Canvas(modifier = Modifier.size(130.dp)) {
            val center = Offset(size.width / 2f, size.height / 2f)

            // Concentric Rings
            drawCircle(color = FireOrange.copy(alpha = 0.2f), radius = 30f, style = Stroke(1f))
            drawCircle(color = FireOrange.copy(alpha = 0.2f), radius = 60f, style = Stroke(1f))
            drawCircle(color = FireOrange.copy(alpha = 0.2f), radius = 90f, style = Stroke(1f))

            // Crosshair Axes
            drawLine(color = FireOrange.copy(alpha = 0.25f), start = Offset(0f, center.y), end = Offset(size.width, center.y), strokeWidth = 1f)
            drawLine(color = FireOrange.copy(alpha = 0.25f), start = Offset(center.x, 0f), end = Offset(center.x, size.height), strokeWidth = 1f)

            // Animated Pulsing Sweeping Circle
            drawCircle(
              color = FireOrange.copy(alpha = (100f - radarRadius) / 100f),
              radius = radarRadius,
              style = Stroke(2f)
            )

            // Spectator Threat Blips
            repeat(spectatorState.currentCount.coerceAtMost(5)) { index ->
              val angle = index * 1.2f + 0.5f
              val dist = 25f + index * 12f
              val x = center.x + kotlin.math.cos(angle) * dist
              val y = center.y + kotlin.math.sin(angle) * dist
              drawCircle(color = Color.Red, radius = 5f, center = Offset(x, y))
            }
          }

          Icon(
            imageVector = Icons.Default.Radar,
            contentDescription = "Radar Sweep",
            tint = FireOrange,
            modifier = Modifier.size(28.dp)
          )
        }

        // Spectator Status Stats
        Column(
          modifier = Modifier.weight(1f),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          // Live Spectator Counter Card
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(10.dp))
              .background(Color(0xFF1C2433))
              .padding(10.dp)
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Column {
                Text(
                  text = "INCOMING SPECTATORS",
                  style = MaterialTheme.typography.labelSmall.copy(color = Color.Gray)
                )
                Text(
                  text = "${spectatorState.currentCount} PLAYERS WATCHING",
                  style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Black,
                    color = FireOrange
                  )
                )
              }
              Box(
                modifier = Modifier
                  .size(36.dp)
                  .clip(CircleShape)
                  .background(FireOrange.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
              ) {
                Icon(
                  imageVector = Icons.Default.RemoveRedEye,
                  contentDescription = "Count",
                  tint = FireOrange,
                  modifier = Modifier.size(20.dp)
                )
              }
            }
          }

          // Threat Level & Proximity
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Box(
              modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF0A0E17))
                .padding(8.dp)
            ) {
              Column {
                Text(
                  text = "Threat Rating",
                  style = MaterialTheme.typography.labelSmall.copy(color = Color.Gray, fontSize = 10.sp)
                )
                Text(
                  text = spectatorState.threatLevel,
                  style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = if (spectatorState.threatLevel.contains("CRITICAL")) Color.Red else FireOrange
                  )
                )
              }
            }

            Box(
              modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF0A0E17))
                .padding(8.dp)
            ) {
              Column {
                Text(
                  text = "Proximity Radar",
                  style = MaterialTheme.typography.labelSmall.copy(color = Color.Gray, fontSize = 10.sp)
                )
                Text(
                  text = "${spectatorState.proximityMeters} meters",
                  style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = HologramGreen
                  )
                )
              }
            }
          }
        }
      }

      if (isAlertEnabled) {
        Spacer(modifier = Modifier.height(10.dp))
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF381000))
            .border(1.dp, FireOrange.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.NotificationsActive,
            contentDescription = "Alert Ping",
            tint = FireOrange,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "HUD Warning Ping Active: Sound chime triggered when spectator count >= 3",
            style = MaterialTheme.typography.labelSmall.copy(color = Color.White)
          )
        }
      }
    }
  }
}
