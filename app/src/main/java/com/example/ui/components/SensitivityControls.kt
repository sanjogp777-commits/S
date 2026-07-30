package com.example.ui.components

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Tune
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.UserSettingsEntity
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.FireOrange
import com.example.ui.theme.HologramGreen

@Composable
fun SensitivityControls(
  userSettings: UserSettingsEntity,
  onSensGeneralChanged: (Float) -> Unit,
  onSensRedDotChanged: (Float) -> Unit,
  onSens2xChanged: (Float) -> Unit,
  onSens4xChanged: (Float) -> Unit,
  onSensAwmChanged: (Float) -> Unit,
  onSensFreeLookChanged: (Float) -> Unit,
  onApply200Preset: () -> Unit,
  modifier: Modifier = Modifier
) {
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
            imageVector = Icons.Default.Tune,
            contentDescription = "Sensitivity",
            tint = HologramGreen,
            modifier = Modifier.size(24.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "REAL-TIME SENSITIVITY ADJUSTMENT (200 MAX)",
            style = MaterialTheme.typography.titleMedium.copy(
              fontWeight = FontWeight.Bold,
              color = Color.White
            )
          )
        }

        Box(
          modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(Color(0xFF00381E))
            .border(1.dp, HologramGreen, RoundedCornerShape(6.dp))
            .padding(horizontal = 8.dp, vertical = 2.dp)
        ) {
          Text(
            text = "95% HEADSHOT LOCK",
            style = MaterialTheme.typography.labelSmall.copy(
              color = HologramGreen,
              fontWeight = FontWeight.Bold
            )
          )
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      // 200 Sens Preset One-Tap Button
      Button(
        onClick = onApply200Preset,
        modifier = Modifier
          .fillMaxWidth()
          .height(48.dp)
          .testTag("preset_200_button"),
        colors = ButtonDefaults.buttonColors(
          containerColor = HologramGreen,
          contentColor = Color.Black
        ),
        shape = RoundedCornerShape(10.dp)
      ) {
        Icon(
          imageVector = Icons.Default.ElectricBolt,
          contentDescription = "200 Max",
          modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "APPLY 200 SENSITIVITY MAX PRESET (REALME PAD 2 LITE)",
          style = MaterialTheme.typography.labelLarge.copy(
            fontWeight = FontWeight.Black,
            letterSpacing = 1.sp
          )
        )
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Individual Sensitivity Sliders (0 - 200 Range)
      SensSliderItem(
        title = "General Sensitivity (Touch Response)",
        value = userSettings.sensGeneral,
        onValueChange = onSensGeneralChanged,
        tag = "sens_general_slider"
      )

      SensSliderItem(
        title = "Red Dot Sight Precision",
        value = userSettings.sensRedDot,
        onValueChange = onSensRedDotChanged,
        tag = "sens_reddot_slider"
      )

      SensSliderItem(
        title = "2X Scope Drag Alignment",
        value = userSettings.sens2xScope,
        onValueChange = onSens2xChanged,
        tag = "sens_2x_slider"
      )

      SensSliderItem(
        title = "4X Scope Sniper Headshot",
        value = userSettings.sens4xScope,
        onValueChange = onSens4xChanged,
        tag = "sens_4x_slider"
      )

      SensSliderItem(
        title = "AWM Scope Flick Speed",
        value = userSettings.sensAwmScope,
        onValueChange = onSensAwmChanged,
        tag = "sens_awm_slider"
      )

      SensSliderItem(
        title = "Free Look 360 Velocity",
        value = userSettings.sensFreeLook,
        onValueChange = onSensFreeLookChanged,
        tag = "sens_freelook_slider"
      )

      Spacer(modifier = Modifier.height(12.dp))

      // Drag Headshot Angle Calibration Card
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(10.dp))
          .background(Color(0xFF0A0E17))
          .border(1.dp, CyberCyan.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
          .padding(12.dp)
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Default.Speed,
            contentDescription = "Drag Angle",
            tint = CyberCyan,
            modifier = Modifier.size(28.dp)
          )
          Spacer(modifier = Modifier.width(10.dp))
          Column {
            Text(
              text = "DRAG HEADSHOT ANGLE CALCULATOR",
              style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.Bold,
                color = Color.White
              )
            )
            Text(
              text = "Optimized for Realme Pad 2 Lite display aspect ratio. Pull drag angle: +18° upward curve for 95% headshots.",
              style = MaterialTheme.typography.labelSmall.copy(color = Color.Gray)
            )
          }
        }
      }
    }
  }
}

@Composable
private fun SensSliderItem(
  title: String,
  value: Float,
  onValueChange: (Float) -> Unit,
  tag: String
) {
  Column(modifier = Modifier.padding(vertical = 4.dp)) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = title,
        style = MaterialTheme.typography.bodyMedium.copy(
          color = Color.White,
          fontWeight = FontWeight.SemiBold
        )
      )
      Text(
        text = "${value.toInt()} / 200",
        style = MaterialTheme.typography.labelLarge.copy(
          color = if (value >= 190f) HologramGreen else CyberCyan,
          fontWeight = FontWeight.Bold
        )
      )
    }

    Slider(
      value = value,
      onValueChange = onValueChange,
      valueRange = 0f..200f,
      colors = SliderDefaults.colors(
        thumbColor = if (value >= 190f) HologramGreen else CyberCyan,
        activeTrackColor = if (value >= 190f) HologramGreen else CyberCyan,
        inactiveTrackColor = Color(0xFF1C2433)
      ),
      modifier = Modifier.testTag(tag)
    )
  }
}
