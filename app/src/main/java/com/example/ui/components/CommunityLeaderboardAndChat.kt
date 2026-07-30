package com.example.ui.components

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.ChallengeEntity
import com.example.data.db.ChatMessageEntity
import com.example.data.db.UserSettingsEntity
import com.example.data.repository.LeaderboardPlayer
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.FireOrange
import com.example.ui.theme.HologramGreen

@Composable
fun CommunityLeaderboardAndChat(
  userSettings: UserSettingsEntity,
  leaderboard: List<LeaderboardPlayer>,
  challenges: List<ChallengeEntity>,
  chatMessages: List<ChatMessageEntity>,
  onEquipBadge: (String) -> Unit,
  onCompleteChallenge: (String) -> Unit,
  onSendMessage: (String) -> Unit,
  onSendCallout: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  var activeSubTab by remember { mutableStateOf(0) } // 0: Leaderboard, 1: Challenges & Badges, 2: Squad Chat

  Card(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color(0xFF121824)),
    border = androidx.compose.foundation.BorderStroke(1.dp, HologramGreen.copy(alpha = 0.3f))
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      // Subtab Header Bar
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        listOf(
          "Global Leaderboard" to Icons.Default.EmojiEvents,
          "Weekly Rewards" to Icons.Default.Stars,
          "Squad Tactical Chat" to Icons.AutoMirrored.Filled.Chat
        ).forEachIndexed { index, pair ->
          val isSelected = activeSubTab == index
          Box(
            modifier = Modifier
              .weight(1f)
              .clip(RoundedCornerShape(8.dp))
              .background(if (isSelected) HologramGreen else Color(0xFF1C2433))
              .border(1.dp, if (isSelected) HologramGreen else Color.Transparent, RoundedCornerShape(8.dp))
              .clickable { activeSubTab = index }
              .padding(vertical = 10.dp),
            contentAlignment = Alignment.Center
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = pair.second,
                contentDescription = pair.first,
                tint = if (isSelected) Color.Black else Color.White,
                modifier = Modifier.size(16.dp)
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = pair.first.split(" ").first(),
                style = MaterialTheme.typography.labelSmall.copy(
                  fontWeight = FontWeight.Bold,
                  color = if (isSelected) Color.Black else Color.White
                )
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      when (activeSubTab) {
        0 -> LeaderboardSubTab(leaderboard)
        1 -> ChallengesAndBadgesSubTab(userSettings, challenges, onEquipBadge, onCompleteChallenge)
        2 -> SquadChatSubTab(chatMessages, onSendMessage, onSendCallout)
      }
    }
  }
}

@Composable
private fun LeaderboardSubTab(leaderboard: List<LeaderboardPlayer>) {
  Column {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = "REAL-TIME COMPETITIVE STANDINGS",
        style = MaterialTheme.typography.titleSmall.copy(
          fontWeight = FontWeight.Bold,
          color = Color.White
        )
      )
      Box(
        modifier = Modifier
          .clip(RoundedCornerShape(6.dp))
          .background(Color(0xFF00381E))
          .padding(horizontal = 8.dp, vertical = 2.dp)
      ) {
        Text(
          text = "LIVE UPDATED",
          style = MaterialTheme.typography.labelSmall.copy(color = HologramGreen, fontWeight = FontWeight.Bold)
        )
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    leaderboard.forEach { player ->
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 4.dp)
          .clip(RoundedCornerShape(10.dp))
          .background(
            if (player.playerName.contains("Sanjog")) Color(0xFF00381E).copy(alpha = 0.6f) else Color(0xFF0A0E17)
          )
          .border(
            1.dp,
            if (player.playerName.contains("Sanjog")) HologramGreen else Color.Gray.copy(alpha = 0.2f),
            RoundedCornerShape(10.dp)
          )
          .padding(10.dp)
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            // Rank Number
            Box(
              modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(
                  when (player.rank) {
                    1 -> Color(0xFFFFD700)
                    2 -> Color(0xFFC0C0C0)
                    3 -> Color(0xFFCD7F32)
                    else -> Color(0xFF1C2433)
                  }
                ),
              contentAlignment = Alignment.Center
            ) {
              Text(
                text = "#${player.rank}",
                style = MaterialTheme.typography.labelSmall.copy(
                  fontWeight = FontWeight.Black,
                  color = if (player.rank <= 3) Color.Black else Color.White
                )
              )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = player.playerName,
                  style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                  )
                )
                Spacer(modifier = Modifier.width(6.dp))
                Box(
                  modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color(0xFF1C2433))
                    .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                  Text(
                    text = player.badge,
                    style = MaterialTheme.typography.labelSmall.copy(
                      color = parseHexColor(player.avatarColorHex),
                      fontWeight = FontWeight.Bold,
                      fontSize = 9.sp
                    )
                  )
                }
              }

              Text(
                text = "${player.deviceModel} • Headshot Rate: ${player.headshotRate}%",
                style = MaterialTheme.typography.labelSmall.copy(color = Color.Gray, fontSize = 10.sp)
              )
            }
          }

          Text(
            text = "${player.points} PTS",
            style = MaterialTheme.typography.labelLarge.copy(
              fontWeight = FontWeight.Black,
              color = HologramGreen
            )
          )
        }
      }
    }
  }
}

@Composable
private fun ChallengesAndBadgesSubTab(
  userSettings: UserSettingsEntity,
  challenges: List<ChallengeEntity>,
  onEquipBadge: (String) -> Unit,
  onCompleteChallenge: (String) -> Unit
) {
  Column {
    // Custom Profile Badges Selector
    Text(
      text = "CUSTOM PROFILE BADGES",
      style = MaterialTheme.typography.titleSmall.copy(
        fontWeight = FontWeight.Bold,
        color = Color.White
      )
    )
    Spacer(modifier = Modifier.height(6.dp))

    val badgesList = listOf("Headshot God", "Hologram Master", "Realme Pad Beast", "Anti-Ban Shield", "Sanjog Pro")
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      badgesList.forEach { badge ->
        val isEquipped = userSettings.equippedBadge == badge
        Box(
          modifier = Modifier
            .weight(1f)
            .clip(RoundedCornerShape(8.dp))
            .background(if (isEquipped) HologramGreen else Color(0xFF0A0E17))
            .border(1.dp, if (isEquipped) HologramGreen else Color.Gray.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
            .clickable { onEquipBadge(badge) }
            .padding(vertical = 8.dp),
          contentAlignment = Alignment.Center
        ) {
          Text(
            text = badge,
            style = MaterialTheme.typography.labelSmall.copy(
              fontWeight = FontWeight.Bold,
              color = if (isEquipped) Color.Black else Color.White,
              fontSize = 9.sp
            )
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Weekly Challenges List
    Text(
      text = "WEEKLY CHALLENGES & COSMETIC REWARDS",
      style = MaterialTheme.typography.titleSmall.copy(
        fontWeight = FontWeight.Bold,
        color = Color.White
      )
    )
    Spacer(modifier = Modifier.height(8.dp))

    challenges.forEach { challenge ->
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 4.dp)
          .clip(RoundedCornerShape(10.dp))
          .background(Color(0xFF0A0E17))
          .border(1.dp, HologramGreen.copy(alpha = 0.3f), RoundedCornerShape(10.dp))
          .padding(10.dp)
      ) {
        Column {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = challenge.title,
              style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = FontWeight.Bold,
                color = Color.White
              )
            )

            if (challenge.isCompleted) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.Check, contentDescription = "Done", tint = HologramGreen, modifier = Modifier.size(16.dp))
                Text(text = "CLAIMED", style = MaterialTheme.typography.labelSmall.copy(color = HologramGreen, fontWeight = FontWeight.Bold))
              }
            } else {
              Button(
                onClick = { onCompleteChallenge(challenge.id) },
                modifier = Modifier
                  .height(30.dp)
                  .testTag("claim_challenge_${challenge.id}"),
                colors = ButtonDefaults.buttonColors(containerColor = HologramGreen, contentColor = Color.Black),
                shape = RoundedCornerShape(6.dp)
              ) {
                Text(text = "CLAIM", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 10.sp))
              }
            }
          }

          Text(
            text = challenge.description,
            style = MaterialTheme.typography.labelSmall.copy(color = Color.Gray, fontSize = 10.sp)
          )

          Spacer(modifier = Modifier.height(6.dp))

          val progressFloat = challenge.currentProgress.toFloat() / challenge.maxProgress.toFloat()
          LinearProgressIndicator(
            progress = { progressFloat.coerceIn(0f, 1f) },
            modifier = Modifier
              .fillMaxWidth()
              .height(4.dp)
              .clip(RoundedCornerShape(2.dp)),
            color = HologramGreen,
            trackColor = Color(0xFF1C2433)
          )

          Spacer(modifier = Modifier.height(4.dp))

          Text(
            text = "Reward: ${challenge.rewardTitle} (${challenge.currentProgress}/${challenge.maxProgress})",
            style = MaterialTheme.typography.labelSmall.copy(color = CyberCyan, fontSize = 10.sp)
          )
        }
      }
    }
  }
}

@Composable
private fun SquadChatSubTab(
  messages: List<ChatMessageEntity>,
  onSendMessage: (String) -> Unit,
  onSendCallout: (String) -> Unit
) {
  var textInput by remember { mutableStateOf("") }

  Column {
    Text(
      text = "SECURE TEAM COMMUNICATION & VOICE CALLOUTS",
      style = MaterialTheme.typography.titleSmall.copy(
        fontWeight = FontWeight.Bold,
        color = Color.White
      )
    )

    Spacer(modifier = Modifier.height(8.dp))

    // Quick Voice Callouts Soundboard
    Text(
      text = "Tactical Quick Callouts:",
      style = MaterialTheme.typography.labelSmall.copy(color = Color.LightGray)
    )
    Spacer(modifier = Modifier.height(4.dp))
    val callouts = listOf("Enemy Spotted!", "Cover Me!", "Rotate to Safe Zone", "Need Ammo!")
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      callouts.forEach { callout ->
        Box(
          modifier = Modifier
            .weight(1f)
            .clip(RoundedCornerShape(6.dp))
            .background(Color(0xFF1C2433))
            .border(1.dp, FireOrange.copy(alpha = 0.4f), RoundedCornerShape(6.dp))
            .clickable { onSendCallout(callout) }
            .padding(vertical = 6.dp),
          contentAlignment = Alignment.Center
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Voice", tint = FireOrange, modifier = Modifier.size(12.dp))
            Spacer(modifier = Modifier.width(2.dp))
            Text(
              text = callout.split(" ").first(),
              style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
                color = Color.White,
                fontSize = 9.sp
              )
            )
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    // Messages Box
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .height(180.dp)
        .clip(RoundedCornerShape(10.dp))
        .background(Color(0xFF070B12))
        .padding(8.dp)
    ) {
      LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        items(messages) { msg ->
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(8.dp))
              .background(if (msg.isSystemMessage) Color(0xFF00381E) else Color(0xFF121824))
              .padding(8.dp)
          ) {
            Column {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = msg.senderName,
                  style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = if (msg.isSystemMessage) HologramGreen else FireOrange
                  )
                )
                Spacer(modifier = Modifier.width(6.dp))
                Box(
                  modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color(0xFF1C2433))
                    .padding(horizontal = 4.dp, vertical = 1.dp)
                ) {
                  Text(
                    text = msg.senderBadge,
                    style = MaterialTheme.typography.labelSmall.copy(color = Color.LightGray, fontSize = 8.sp)
                  )
                }
              }
              Spacer(modifier = Modifier.height(2.dp))
              Text(
                text = msg.messageText,
                style = MaterialTheme.typography.bodySmall.copy(color = Color.White)
              )
            }
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(8.dp))

    // Input Field
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically
    ) {
      OutlinedTextField(
        value = textInput,
        onValueChange = { textInput = it },
        placeholder = { Text("Type squad chat message...", color = Color.Gray, fontSize = 12.sp) },
        modifier = Modifier
          .weight(1f)
          .testTag("squad_chat_input"),
        colors = OutlinedTextFieldDefaults.colors(
          focusedBorderColor = HologramGreen,
          unfocusedBorderColor = Color.Gray,
          focusedTextColor = Color.White,
          unfocusedTextColor = Color.White
        ),
        singleLine = true
      )

      Spacer(modifier = Modifier.width(8.dp))

      IconButton(
        onClick = {
          if (textInput.isNotBlank()) {
            onSendMessage(textInput)
            textInput = ""
          }
        },
        modifier = Modifier
          .clip(CircleShape)
          .background(HologramGreen)
          .testTag("send_chat_button")
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Filled.Send,
          contentDescription = "Send Message",
          tint = Color.Black
        )
      }
    }
  }
}
