package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.AdsClick
import androidx.compose.material.icons.filled.Adjust
import androidx.compose.material.icons.filled.CenterFocusStrong
import androidx.compose.material.icons.filled.CropFree
import androidx.compose.material.icons.filled.GpsFixed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.UserSettingsEntity
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.FireOrange
import com.example.ui.theme.HologramGreen

@Composable
fun CrosshairCanvas(
  userSettings: UserSettingsEntity,
  onStyleSelected: (String) -> Unit,
  onColorSelected: (String) -> Unit,
  onSizeChanged: (Float) -> Unit,
  onStrokeChanged: (Float) -> Unit,
  onOpacityChanged: (Float) -> Unit,
  onPracticeShot: (Boolean) -> Unit,
  lastShotFeedback: String,
  modifier: Modifier = Modifier
) {
  val crosshairColor = parseHexColor(userSettings.crosshairColorHex).copy(alpha = userSettings.crosshairOpacity)

  Card(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color(0xFF121824)),
    border = androidx.compose.foundation.BorderStroke(1.dp, HologramGreen.copy(alpha = 0.3f))
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Icon(
          imageVector = Icons.Default.GpsFixed,
          contentDescription = "Crosshair Studio",
          tint = HologramGreen,
          modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "HOLOGRAM CROSSHAIR OVERLAY STUDIO",
          style = MaterialTheme.typography.titleMedium.copy(
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        )
      }

      Spacer(modifier = Modifier.height(12.dp))

      // Crosshair Preview Canvas & Practice Target Box
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(200.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(Color(0xFF070B12))
          .border(1.dp, HologramGreen.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
          .clickable {
            // Tap simulation: 95% headshot chance
            val isHead = (1..100).random() <= userSettings.headshotPercentage.toInt()
            onPracticeShot(isHead)
          },
        contentAlignment = Alignment.Center
      ) {
        // Target Grid Lines
        Canvas(modifier = Modifier.matchParentSize()) {
          val width = size.width
          val height = size.height
          // Center axis grid
          drawLine(
            color = Color.DarkGray.copy(alpha = 0.3f),
            start = Offset(0f, height / 2f),
            end = Offset(width, height / 2f),
            strokeWidth = 1f
          )
          drawLine(
            color = Color.DarkGray.copy(alpha = 0.3f),
            start = Offset(width / 2f, 0f),
            end = Offset(width / 2f, height),
            strokeWidth = 1f
          )

          // 95% Headshot Target Oval Area
          drawCircle(
            color = HologramGreen.copy(alpha = 0.15f),
            radius = 70f,
            center = Offset(width / 2f, height / 2f - 20f)
          )
          drawCircle(
            color = HologramGreen.copy(alpha = 0.4f),
            radius = 70f,
            center = Offset(width / 2f, height / 2f - 20f),
            style = Stroke(width = 2f)
          )
        }

        // Selected Crosshair Drawing
        val sizePx = userSettings.crosshairSizeDp * 2f
        val strokePx = userSettings.crosshairStrokeDp * 2f

        Canvas(modifier = Modifier.size(100.dp)) {
          val centerX = size.width / 2f
          val centerY = size.height / 2f

          when (userSettings.crosshairStyle) {
            "Hologram Cross" -> {
              // Horizontal line
              drawLine(
                color = crosshairColor,
                start = Offset(centerX - sizePx / 2f, centerY),
                end = Offset(centerX + sizePx / 2f, centerY),
                strokeWidth = strokePx
              )
              // Vertical line
              drawLine(
                color = crosshairColor,
                start = Offset(centerX, centerY - sizePx / 2f),
                end = Offset(centerX, centerY + sizePx / 2f),
                strokeWidth = strokePx
              )
              // Center Dot
              drawCircle(color = crosshairColor, radius = strokePx, center = Offset(centerX, centerY))
            }

            "Circle Dot" -> {
              drawCircle(
                color = crosshairColor,
                radius = sizePx / 2f,
                style = Stroke(width = strokePx)
              )
              drawCircle(
                color = crosshairColor,
                radius = strokePx * 1.5f,
                center = Offset(centerX, centerY)
              )
            }

            "Tactical Triangle" -> {
              val path = Path().apply {
                moveTo(centerX, centerY - sizePx / 2f)
                lineTo(centerX - sizePx / 2f, centerY + sizePx / 2f)
                lineTo(centerX + sizePx / 2f, centerY + sizePx / 2f)
                close()
              }
              drawPath(path = path, color = crosshairColor, style = Stroke(width = strokePx))
              drawCircle(color = crosshairColor, radius = strokePx, center = Offset(centerX, centerY))
            }

            "Laser Eye" -> {
              drawCircle(color = Color.Red.copy(alpha = userSettings.crosshairOpacity), radius = strokePx * 2f, center = Offset(centerX, centerY))
              drawCircle(color = crosshairColor, radius = sizePx / 3f, style = Stroke(width = strokePx))
            }

            "Cyber Square" -> {
              drawRect(
                color = crosshairColor,
                topLeft = Offset(centerX - sizePx / 2f, centerY - sizePx / 2f),
                size = Size(sizePx, sizePx),
                style = Stroke(width = strokePx)
              )
              drawCircle(color = crosshairColor, radius = strokePx, center = Offset(centerX, centerY))
            }

            else -> { // Default Cross
              drawLine(
                color = crosshairColor,
                start = Offset(centerX - sizePx / 2f, centerY),
                end = Offset(centerX + sizePx / 2f, centerY),
                strokeWidth = strokePx
              )
              drawLine(
                color = crosshairColor,
                start = Offset(centerX, centerY - sizePx / 2f),
                end = Offset(centerX, centerY + sizePx / 2f),
                strokeWidth = strokePx
              )
            }
          }
        }

        // Tap Instruction Overlay
        Box(
          modifier = Modifier
            .align(Alignment.BottomCenter)
            .padding(8.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(Color.Black.copy(alpha = 0.7f))
            .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
          Text(
            text = "TAP CANVAS TO TEST 95% HEADSHOT LOCK",
            style = MaterialTheme.typography.labelSmall.copy(
              color = HologramGreen,
              fontWeight = FontWeight.Bold
            )
          )
        }
      }

      if (lastShotFeedback.isNotBlank() && lastShotFeedback != "INITIALIZED") {
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = "PRACTICE RESULT: $lastShotFeedback",
          style = MaterialTheme.typography.bodySmall.copy(
            color = if (lastShotFeedback.contains("HEADSHOT")) HologramGreen else FireOrange,
            fontWeight = FontWeight.Bold
          )
        )
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Style Selector Buttons
      Text(
        text = "Crosshair Overlay Style:",
        style = MaterialTheme.typography.labelLarge.copy(color = Color.LightGray)
      )
      Spacer(modifier = Modifier.height(8.dp))
      val styles = listOf("Hologram Cross", "Circle Dot", "Tactical Triangle", "Laser Eye", "Cyber Square")
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        styles.forEach { styleName ->
          val isSelected = userSettings.crosshairStyle == styleName
          Box(
            modifier = Modifier
              .weight(1f)
              .clip(RoundedCornerShape(8.dp))
              .background(if (isSelected) HologramGreen else Color(0xFF1C2433))
              .border(
                1.dp,
                if (isSelected) HologramGreen else Color.Gray.copy(alpha = 0.3f),
                RoundedCornerShape(8.dp)
              )
              .clickable { onStyleSelected(styleName) }
              .padding(vertical = 8.dp),
            contentAlignment = Alignment.Center
          ) {
            Text(
              text = styleName.split(" ").first(),
              style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
                color = if (isSelected) Color.Black else Color.White
              )
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Preset Colors
      Text(
        text = "Hologram Preset Colors:",
        style = MaterialTheme.typography.labelLarge.copy(color = Color.LightGray)
      )
      Spacer(modifier = Modifier.height(6.dp))
      val colorHexes = listOf("#00FF88", "#00E5FF", "#FF5722", "#8B5CF6", "#FFFF00", "#FFFFFF")
      Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        colorHexes.forEach { hex ->
          val isSelected = userSettings.crosshairColorHex.equals(hex, ignoreCase = true)
          Box(
            modifier = Modifier
              .size(32.dp)
              .clip(CircleShape)
              .background(parseHexColor(hex))
              .border(
                if (isSelected) 3.dp else 1.dp,
                if (isSelected) Color.White else Color.Transparent,
                CircleShape
              )
              .clickable { onColorSelected(hex) }
          )
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Sliders: Size, Stroke, Opacity
      Column {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Text(
            text = "Crosshair Size: ${userSettings.crosshairSizeDp.toInt()} dp",
            style = MaterialTheme.typography.bodySmall.copy(color = Color.White)
          )
        }
        Slider(
          value = userSettings.crosshairSizeDp,
          onValueChange = onSizeChanged,
          valueRange = 12f..60f,
          colors = SliderDefaults.colors(
            thumbColor = HologramGreen,
            activeTrackColor = HologramGreen
          ),
          modifier = Modifier.testTag("crosshair_size_slider")
        )

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Text(
            text = "Line Thickness: ${userSettings.crosshairStrokeDp.toInt()} dp",
            style = MaterialTheme.typography.bodySmall.copy(color = Color.White)
          )
        }
        Slider(
          value = userSettings.crosshairStrokeDp,
          onValueChange = onStrokeChanged,
          valueRange = 1f..10f,
          colors = SliderDefaults.colors(
            thumbColor = CyberCyan,
            activeTrackColor = CyberCyan
          )
        )

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Text(
            text = "Hologram Opacity: ${(userSettings.crosshairOpacity * 100).toInt()}%",
            style = MaterialTheme.typography.bodySmall.copy(color = Color.White)
          )
        }
        Slider(
          value = userSettings.crosshairOpacity,
          onValueChange = onOpacityChanged,
          valueRange = 0.2f..1.0f,
          colors = SliderDefaults.colors(
            thumbColor = HologramGreen,
            activeTrackColor = HologramGreen
          )
        )
      }
    }
  }
}

fun parseHexColor(hex: String): Color {
  return try {
    val cleanHex = hex.removePrefix("#")
    val colorInt = cleanHex.toLong(16)
    if (cleanHex.length == 6) {
      Color(0xFF000000 or colorInt)
    } else {
      Color(colorInt)
    }
  } catch (e: Exception) {
    HologramGreen
  }
}
