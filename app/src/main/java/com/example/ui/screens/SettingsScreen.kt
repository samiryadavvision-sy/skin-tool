package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Animation
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.AppSettingsEntity
import com.example.ui.components.AccentBadge
import com.example.ui.components.NeonGlowCard
import com.example.ui.components.shareContent
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonPurple

@Composable
fun SettingsScreen(
  settings: AppSettingsEntity,
  favoritesCount: Int,
  onToggleDarkMode: (Boolean) -> Unit,
  onToggleAnimations: (Boolean) -> Unit,
  onClearFavorites: () -> Unit,
  onOpenAppInfo: () -> Unit,
  onOpenPrivacyPolicy: () -> Unit,
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current
  var showClearDialog by remember { mutableStateOf(false) }

  if (showClearDialog) {
    AlertDialog(
      onDismissRequest = { showClearDialog = false },
      title = { Text("Clear Bookmarks?") },
      text = { Text("Remove all $favoritesCount saved favorites from your local offline database?") },
      confirmButton = {
        TextButton(
          onClick = {
            onClearFavorites()
            showClearDialog = false
          }
        ) {
          Text("Clear", color = NeonMagenta)
        }
      },
      dismissButton = {
        TextButton(onClick = { showClearDialog = false }) {
          Text("Cancel")
        }
      }
    )
  }

  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 840.dp),
      contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 28.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      item {
        Column(modifier = Modifier.padding(horizontal = 4.dp)) {
          Text(
            text = "SETTINGS & INFO",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
          )
          Text(
            text = "Customize theme, offline data & app information",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }

      item {
        NeonGlowCard(accentColor = NeonPurple, cornerRadius = 20.dp) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
              text = "APPEARANCE & MOTION",
              style = MaterialTheme.typography.labelLarge,
              color = NeonPurple
            )
            SettingsToggleRow(
              icon = Icons.Rounded.DarkMode,
              title = "Dark Gaming Mode",
              subtitle = "Signature obsidian black & neon purple theme",
              checked = settings.darkModeEnabled,
              onCheckedChange = onToggleDarkMode,
              accentColor = NeonPurple,
              testTag = "settings_dark_mode_switch"
            )
            SettingsToggleRow(
              icon = Icons.Rounded.Animation,
              title = "Stat & UI Animations",
              subtitle = "Smooth progress bar transitions and motion",
              checked = settings.animationsEnabled,
              onCheckedChange = onToggleAnimations,
              accentColor = NeonCyan,
              testTag = "settings_animations_switch"
            )
          }
        }
      }

      item {
        NeonGlowCard(accentColor = NeonEmerald, cornerRadius = 20.dp) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "OFFLINE STORAGE",
                style = MaterialTheme.typography.labelLarge,
                color = NeonEmerald
              )
              AccentBadge(text = "ROOM DB ACTIVE", accentColor = NeonEmerald, icon = Icons.Rounded.OfflinePin)
            }
            Text(
              text = "All 8 tactical guides, 6 character builds, 6 vehicles, 6 weapons, and 6 legendary pets are stored locally on your device for instant offline access.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            SettingsActionRow(
              icon = Icons.Rounded.DeleteSweep,
              title = "Clear Saved Favorites",
              subtitle = "$favoritesCount bookmarked items",
              accentColor = NeonMagenta,
              onClick = { if (favoritesCount > 0) showClearDialog = true },
              testTag = "settings_clear_favorites"
            )
          }
        }
      }

      item {
        NeonGlowCard(accentColor = NeonCyan, cornerRadius = 20.dp) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
              text = "ABOUT & LEGAL",
              style = MaterialTheme.typography.labelLarge,
              color = NeonCyan
            )
            SettingsActionRow(
              icon = Icons.Rounded.Share,
              title = "Share Elite Skin Tool",
              subtitle = "Invite friends to explore guides & collections",
              accentColor = NeonCyan,
              onClick = {
                shareContent(
                  context,
                  "Elite Skin Tool",
                  "Check out Elite Skin Tool — dark gaming companion with complete strategy guides, character builds, vehicles, weapons, and legendary pets!"
                )
              },
              testTag = "settings_share_app"
            )
            SettingsActionRow(
              icon = Icons.Rounded.Info,
              title = stringResource(R.string.app_info_title),
              subtitle = "Version 1.0 • Original gaming companion overview",
              accentColor = NeonPurple,
              onClick = onOpenAppInfo,
              testTag = "settings_app_info"
            )
            SettingsActionRow(
              icon = Icons.Rounded.PrivacyTip,
              title = stringResource(R.string.privacy_policy_title),
              subtitle = "100% offline local storage • Zero personal tracking",
              accentColor = NeonEmerald,
              onClick = onOpenPrivacyPolicy,
              testTag = "settings_privacy_policy"
            )
          }
        }
      }
    }
  }
}

@Composable
private fun SettingsToggleRow(
  icon: ImageVector,
  title: String,
  subtitle: String,
  checked: Boolean,
  onCheckedChange: (Boolean) -> Unit,
  accentColor: Color,
  testTag: String
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    Icon(imageVector = icon, contentDescription = null, tint = accentColor)
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onBackground
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
    }
    Switch(
      checked = checked,
      onCheckedChange = onCheckedChange,
      modifier = Modifier.testTag(testTag)
    )
  }
}

@Composable
private fun SettingsActionRow(
  icon: ImageVector,
  title: String,
  subtitle: String,
  accentColor: Color,
  onClick: () -> Unit,
  testTag: String
) {
  NeonGlowCard(
    accentColor = accentColor.copy(alpha = 0.6f),
    cornerRadius = 14.dp,
    onClick = onClick,
    modifier = Modifier
      .fillMaxWidth()
      .testTag(testTag)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 14.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      Icon(imageVector = icon, contentDescription = null, tint = accentColor)
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          color = MaterialTheme.colorScheme.onBackground
        )
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }
      Icon(
        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurfaceVariant
      )
    }
  }
}

@Composable
fun AppInfoScreen(onBack: () -> Unit) {
  InfoSubPage(
    title = stringResource(R.string.app_info_title),
    onBack = onBack
  ) {
    NeonGlowCard(accentColor = NeonPurple, cornerRadius = 22.dp) {
      Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        AccentBadge(text = "VERSION 1.0.0", accentColor = NeonPurple)
        Text(
          text = stringResource(R.string.app_name),
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onBackground
        )
        Text(
          text = stringResource(R.string.about_this_game_description),
          style = MaterialTheme.typography.bodyLarge,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = "ARCHITECTURAL HIGHLIGHTS",
          style = MaterialTheme.typography.titleSmall,
          color = NeonCyan
        )
        Text(
          text = "• Built with Kotlin, Jetpack Compose & Material 3\n• MVVM Architecture with Room Local Database\n• 100% Original Gaming Artwork & Concept Profiles\n• Full Offline Support across Guides, Heroes, Vehicles, Weapons & Pets",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onBackground
        )
      }
    }
  }
}

@Composable
fun PrivacyPolicyScreen(onBack: () -> Unit) {
  InfoSubPage(
    title = stringResource(R.string.privacy_policy_title),
    onBack = onBack
  ) {
    NeonGlowCard(accentColor = NeonEmerald, cornerRadius = 22.dp) {
      Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        AccentBadge(text = "OFFLINE FIRST • ZERO TRACKING", accentColor = NeonEmerald)
        Text(
          text = "Privacy Commitment",
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onBackground
        )
        Text(
          text = "Elite Skin Tool operates strictly as an offline entertainment and gaming guide companion. No personal information, account credentials, device identifiers, location data, or usage telemetry are collected or transmitted.",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
          text = "Local Data Storage",
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onBackground
        )
        Text(
          text = "Your saved bookmarks, favorites, and appearance preferences are stored exclusively on your device using Android Room SQLite storage. You can clear all saved bookmarks at any time from Settings.",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
          text = "Original Entertainment Notice",
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onBackground
        )
        Text(
          text = "All character concepts, vehicles, weapons, pets, and strategy guides featured inside Elite Skin Tool are original creative content for entertainment and informational exploration.",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }
    }
  }
}

@Composable
private fun InfoSubPage(
  title: String,
  onBack: () -> Unit,
  content: @Composable () -> Unit
) {
  Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 840.dp)
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 8.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        IconButton(
          onClick = onBack,
          modifier = Modifier.testTag("info_back_button")
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = stringResource(R.string.action_back),
            tint = MaterialTheme.colorScheme.onBackground
          )
        }
        Text(
          text = title,
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onBackground,
          modifier = Modifier.padding(start = 6.dp)
        )
      }

      LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        item { content() }
      }
    }
  }
}
