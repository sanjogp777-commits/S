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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.FolderZip
import androidx.compose.material.icons.filled.GppGood
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.ShieldMoon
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
import com.example.ui.LauncherState
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.FireOrange
import com.example.ui.theme.HologramGreen

@Composable
fun ObbAntiBanShieldCard(
  userSettings: UserSettingsEntity,
  launcherState: LauncherState,
  onToggleAntiBan: () -> Unit,
  onToggleAntiBlacklist: () -> Unit,
  onToggleHologramGreen: () -> Unit,
  onLaunchFreeFireMax: () -> Unit,
  modifier: Modifier = Modifier
) {
  Card(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color(0xFF121214)),
    border = androidx.compose.foundation.BorderStroke(1.dp, HologramGreen.copy(alpha = 0.3f))
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Icon(
          imageVector = Icons.Default.ShieldMoon,
          contentDescription = "Protection System",
          tint = HologramGreen,
          modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "INJECTOR & FREE FIRE MAX ANTI-BAN",
          style = MaterialTheme.typography.titleMedium.copy(
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        )
      }

      Spacer(modifier = Modifier.height(12.dp))

      // Direct Launch Free Fire MAX Injector Button
      Button(
        onClick = onLaunchFreeFireMax,
        modifier = Modifier
          .fillMaxWidth()
          .height(52.dp)
          .testTag("launch_ffmax_button"),
        colors = ButtonDefaults.buttonColors(
          containerColor = HologramGreen,
          contentColor = Color.Black
        ),
        shape = RoundedCornerShape(12.dp)
      ) {
        if (launcherState.isLaunching) {
          CircularProgressIndicator(
            modifier = Modifier.size(22.dp),
            color = Color.Black,
            strokeWidth = 2.dp
          )
          Spacer(modifier = Modifier.width(10.dp))
          Text(
            text = "INJECTING OBB & LAUNCHING...",
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Black)
          )
        } else {
          Icon(
            imageVector = Icons.Default.PlayArrow,
            contentDescription = "Launch FF MAX",
            tint = Color.Black,
            modifier = Modifier.size(24.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "LAUNCH FREE FIRE MAX (INJECTOR ACTIVE)",
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Black)
          )
        }
      }

      if (launcherState.launchStatus != null) {
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = launcherState.launchStatus,
          style = MaterialTheme.typography.labelSmall.copy(
            color = HologramGreen,
            fontWeight = FontWeight.Bold
          )
        )
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Anti-Ban Protection Row
      ProtectionToggleItem(
        title = "Anti-Ban System Protection",
        description = "Non-invasive HUD overlay mode. Ensures account safety on all Free Fire MAX matches.",
        isChecked = userSettings.isAntiBanActive,
        onCheckedChange = onToggleAntiBan,
        tag = "antiban_switch"
      )

      Spacer(modifier = Modifier.height(8.dp))

      // Anti-Blacklist VPN Shield Row
      ProtectionToggleItem(
        title = "Anti-Blacklist DNS & VPN Shield",
        description = "Bypasses blacklist detection. Encrypts overlay communication logs.",
        isChecked = userSettings.isAntiBlacklistActive,
        onCheckedChange = onToggleAntiBlacklist,
        tag = "antiblacklist_switch"
      )

      Spacer(modifier = Modifier.height(8.dp))

      // Hologram Green Shader Toggle Row
      ProtectionToggleItem(
        title = "Hologram Green Player & Scope Highlight",
        description = "Renders high-visibility green hologram crosshair and 95% headshot target guides.",
        isChecked = userSettings.isHologramGreenActive,
        onCheckedChange = onToggleHologramGreen,
        tag = "hologram_green_switch"
      )

      Spacer(modifier = Modifier.height(12.dp))

      // OBB File Integrity Status Banner
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(10.dp))
          .background(Color(0xFF08080A))
          .border(1.dp, HologramGreen.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
          .padding(12.dp)
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Default.FolderZip,
              contentDescription = "OBB Status",
              tint = HologramGreen,
              modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = "UPDATED OBB FILE INTEGRITY",
                style = MaterialTheme.typography.labelMedium.copy(
                  fontWeight = FontWeight.Bold,
                  color = Color.White
                )
              )
              Text(
                text = "Free Fire MAX V2.104.1 • Green Hologram & 95% Headshot Auto-Alignment active.",
                style = MaterialTheme.typography.labelSmall.copy(color = Color.Gray, fontSize = 10.sp)
              )
            }
          }

          Box(
            modifier = Modifier
              .clip(RoundedCornerShape(6.dp))
              .background(Color(0xFF00381E))
              .padding(horizontal = 8.dp, vertical = 4.dp)
          ) {
            Text(
              text = "INJECTED",
              style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
                color = HologramGreen
              )
            )
          }
        }
      }
    }
  }
}

@Composable
private fun ProtectionToggleItem(
  title: String,
  description: String,
  isChecked: Boolean,
  onCheckedChange: () -> Unit,
  tag: String
) {
  Box(
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(10.dp))
      .background(Color(0xFF0A0E17))
      .padding(10.dp)
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = title,
          style = MaterialTheme.typography.bodyMedium.copy(
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        )
        Text(
          text = description,
          style = MaterialTheme.typography.labelSmall.copy(color = Color.Gray, fontSize = 10.sp)
        )
      }

      Spacer(modifier = Modifier.width(8.dp))

      Switch(
        checked = isChecked,
        onCheckedChange = { onCheckedChange() },
        colors = SwitchDefaults.colors(
          checkedThumbColor = Color.Black,
          checkedTrackColor = HologramGreen,
          uncheckedTrackColor = Color(0xFF1C2433)
        ),
        modifier = Modifier.testTag(tag)
      )
    }
  }
}
