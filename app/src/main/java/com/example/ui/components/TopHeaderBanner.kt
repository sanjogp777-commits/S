package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.db.UserSettingsEntity
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.FireOrange
import com.example.ui.theme.HologramGreen

@Composable
fun TopHeaderBanner(
  userSettings: UserSettingsEntity,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(16.dp))
      .border(1.dp, HologramGreen.copy(alpha = 0.4f), RoundedCornerShape(16.dp))
      .background(Color(0xFF121824))
  ) {
    // Hero Banner Image Background
    Image(
      painter = painterResource(id = R.drawable.img_hero_banner),
      contentDescription = "Hero Header",
      modifier = Modifier
        .fillMaxWidth()
        .height(150.dp),
      contentScale = ContentScale.Crop,
      alpha = 0.35f
    )

    // Gradient Overlay
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(150.dp)
        .background(
          Brush.verticalGradient(
            colors = listOf(
              Color.Transparent,
              Color(0xFF0A0E17).copy(alpha = 0.95f)
            )
          )
        )
    )

    // Header Content
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        // App Title & Tagline
        Row(verticalAlignment = Alignment.CenterVertically) {
          Box(
            modifier = Modifier
              .size(44.dp)
              .clip(CircleShape)
              .border(2.dp, HologramGreen, CircleShape)
              .background(Color.Black),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = Icons.Default.FlashOn,
              contentDescription = "Sanjog Flash",
              tint = HologramGreen,
              modifier = Modifier.size(24.dp)
            )
          }

          Spacer(modifier = Modifier.width(12.dp))

          Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text(
                text = "SANJOG",
                style = MaterialTheme.typography.titleLarge.copy(
                  fontWeight = FontWeight.Black,
                  letterSpacing = 2.sp,
                  color = Color.White
                )
              )
              Spacer(modifier = Modifier.width(8.dp))
              Box(
                modifier = Modifier
                  .clip(RoundedCornerShape(4.dp))
                  .background(HologramGreen)
                  .padding(horizontal = 6.dp, vertical = 2.dp)
              ) {
                Text(
                  text = "PRO V2.1",
                  style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                  )
                )
              }
            }
            Text(
              text = "Free Fire Sensitivity & Headshot Enhancement Panel",
              style = MaterialTheme.typography.bodySmall.copy(
                color = HologramGreen,
                fontWeight = FontWeight.Medium
              )
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      // Status Badges Row
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Device Profile Badge
        Row(
          modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF1C2433))
            .border(1.dp, CyberCyan.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.Smartphone,
            contentDescription = "Device",
            tint = CyberCyan,
            modifier = Modifier.size(14.dp)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = userSettings.deviceModel,
            style = MaterialTheme.typography.labelSmall.copy(
              color = Color.White,
              fontWeight = FontWeight.Bold
            )
          )
        }

        // Anti-Ban Protection Badge
        Row(
          modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(
              if (userSettings.isAntiBanActive) Color(0xFF00381E) else Color(0xFF381000)
            )
            .border(
              1.dp,
              if (userSettings.isAntiBanActive) HologramGreen else FireOrange,
              RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 8.dp, vertical = 4.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = if (userSettings.isAntiBanActive) Icons.Default.Shield else Icons.Default.VerifiedUser,
            contentDescription = "AntiBan",
            tint = if (userSettings.isAntiBanActive) HologramGreen else FireOrange,
            modifier = Modifier.size(14.dp)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = if (userSettings.isAntiBanActive) "ANTI-BAN SHIELD: ON" else "SHIELD: OFF",
            style = MaterialTheme.typography.labelSmall.copy(
              color = if (userSettings.isAntiBanActive) HologramGreen else FireOrange,
              fontWeight = FontWeight.Bold
            )
          )
        }

        // OBB Hologram Green Patch
        Row(
          modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF1C2433))
            .padding(horizontal = 8.dp, vertical = 4.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = "OBB",
            tint = HologramGreen,
            modifier = Modifier.size(14.dp)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = "OBB GREEN HOLOGRAM",
            style = MaterialTheme.typography.labelSmall.copy(
              color = Color.LightGray,
              fontSize = 10.sp
            )
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      // Player Level & XP Bar
      Column(modifier = Modifier.fillMaxWidth()) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = "Player: ${userSettings.playerName}  •  Badge: [${userSettings.equippedBadge}]",
            style = MaterialTheme.typography.labelMedium.copy(
              color = Color.White,
              fontWeight = FontWeight.SemiBold
            )
          )
          Text(
            text = "LEVEL ${userSettings.playerLevel} (${userSettings.playerXp} XP)",
            style = MaterialTheme.typography.labelMedium.copy(
              color = HologramGreen,
              fontWeight = FontWeight.Bold
            )
          )
        }
        Spacer(modifier = Modifier.height(4.dp))
        val xpProgress = ((userSettings.playerXp % 1000).toFloat() / 1000f).coerceIn(0f, 1f)
        LinearProgressIndicator(
          progress = { xpProgress },
          modifier = Modifier
            .fillMaxWidth()
            .height(6.dp)
            .clip(RoundedCornerShape(3.dp)),
          color = HologramGreen,
          trackColor = Color(0xFF1C2433)
        )
      }
    }
  }
}
