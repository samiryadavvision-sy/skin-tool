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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.CharacterEntity
import com.example.data.local.EmoteEntity
import com.example.data.local.GuideEntity
import com.example.data.local.ItemType
import com.example.data.local.PetEntity
import com.example.data.local.VehicleEntity
import com.example.data.local.WeaponEntity
import com.example.ui.components.AccentBadge
import com.example.ui.components.DetailTopBar
import com.example.ui.components.EliteArtworkBox
import com.example.ui.components.EmoteStagePreview
import com.example.ui.components.NeonGlowCard
import com.example.ui.components.StatProgressBar
import com.example.ui.components.shareContent
import kotlinx.coroutines.delay
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.resolveAccentColor

@Composable
fun GuideDetailScreen(
  guide: GuideEntity,
  isFavorite: Boolean,
  onBack: () -> Unit,
  onToggleFavorite: () -> Unit
) {
  val context = LocalContext.current
  val accent = resolveAccentColor(guide.accentColorKey)
  val steps = remember(guide.tacticalSteps) { guide.tacticalSteps.split("||").filter { it.isNotBlank() } }
  val checklist = remember(guide.proChecklist) { guide.proChecklist.split("||").filter { it.isNotBlank() } }

  Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 840.dp)
    ) {
      DetailTopBar(
        title = guide.title,
        isFavorite = isFavorite,
        onBack = onBack,
        onToggleFavorite = onToggleFavorite,
        onShare = {
          shareContent(
            context,
            "Elite Skin Tool • ${guide.title}",
            "${guide.summary}\n\nRecommended Loadout: ${guide.recommendedLoadout}"
          )
        }
      )

      LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 22.dp) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                AccentBadge(text = guide.category, accentColor = accent, icon = Icons.Rounded.MenuBook)
                AccentBadge(text = guide.difficulty, accentColor = MaterialTheme.colorScheme.secondary)
                AccentBadge(text = "${guide.readMinutes} min", accentColor = NeonEmerald, icon = Icons.Rounded.Schedule)
              }
              Text(
                text = guide.title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
              )
              Text(
                text = guide.summary,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }
        }

        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 20.dp) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              Text(
                text = "TACTICAL BREAKDOWN",
                style = MaterialTheme.typography.titleMedium,
                color = accent
              )
              steps.forEachIndexed { index, step ->
                Row(
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                  verticalAlignment = Alignment.Top
                ) {
                  Surface(
                    shape = CircleShape,
                    color = accent.copy(alpha = 0.2f),
                    modifier = Modifier.size(28.dp)
                  ) {
                    Box(contentAlignment = Alignment.Center) {
                      Text(
                        text = "${index + 1}",
                        style = MaterialTheme.typography.labelLarge,
                        color = accent
                      )
                    }
                  }
                  Text(
                    text = step,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.weight(1f)
                  )
                }
              }
            }
          }
        }

        item {
          NeonGlowCard(accentColor = NeonEmerald, cornerRadius = 20.dp) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              Text(
                text = "PRO CHECKLIST",
                style = MaterialTheme.typography.titleMedium,
                color = NeonEmerald
              )
              checklist.forEach { item ->
                Row(
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = NeonEmerald,
                    modifier = Modifier.size(18.dp)
                  )
                  Text(
                    text = item,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                  )
                }
              }
              Spacer(modifier = Modifier.height(4.dp))
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = accent.copy(alpha = 0.14f),
                modifier = Modifier.fillMaxWidth()
              ) {
                Column(modifier = Modifier.padding(12.dp)) {
                  Text(
                    text = "RECOMMENDED LOADOUT",
                    style = MaterialTheme.typography.labelSmall,
                    color = accent
                  )
                  Text(
                    text = guide.recommendedLoadout,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onBackground
                  )
                }
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun CharacterDetailScreen(
  character: CharacterEntity,
  isFavorite: Boolean,
  animateStats: Boolean,
  onBack: () -> Unit,
  onToggleFavorite: () -> Unit
) {
  val context = LocalContext.current
  val accent = resolveAccentColor(character.accentColorKey)

  Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 840.dp)
    ) {
      DetailTopBar(
        title = character.name,
        isFavorite = isFavorite,
        onBack = onBack,
        onToggleFavorite = onToggleFavorite,
        onShare = {
          shareContent(
            context,
            "Elite Skin Tool • ${character.name} (${character.role})",
            "Ability: ${character.abilityName} - ${character.abilityDescription}\nBest Combos: ${character.bestCombinations}"
          )
        }
      )

      LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 22.dp) {
            Column(modifier = Modifier.padding(16.dp)) {
              EliteArtworkBox(
                itemType = ItemType.CHARACTER,
                itemId = character.id,
                accentColorKey = character.accentColorKey,
                visualVariant = character.visualVariant,
                contentDescription = character.name,
                modifier = Modifier
                  .fillMaxWidth()
                  .height(240.dp)
              )
              Spacer(modifier = Modifier.height(14.dp))
              AccentBadge(text = character.role, accentColor = accent)
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = character.name,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
              )
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = character.description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }
        }

        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 20.dp) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              Text(
                text = "ABILITIES & SKILLS",
                style = MaterialTheme.typography.titleMedium,
                color = accent
              )
              Text(
                text = character.abilityName,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.Bold
              )
              Text(
                text = character.abilityDescription,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxWidth()
              ) {
                Text(
                  text = character.skillsInfo,
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onBackground,
                  modifier = Modifier.padding(12.dp)
                )
              }
              Text(
                text = "BEST COMBINATIONS",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.secondary
              )
              Text(
                text = character.bestCombinations,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
              )
            }
          }
        }

        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 20.dp) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              Text(
                text = "CHARACTER STATISTICS",
                style = MaterialTheme.typography.titleMedium,
                color = accent
              )
              StatProgressBar("Power", character.power, accent, animateStats)
              StatProgressBar("Mobility", character.mobility, MaterialTheme.colorScheme.secondary, animateStats)
              StatProgressBar("Defense", character.defense, NeonEmerald, animateStats)
              StatProgressBar("Precision", character.precision, MaterialTheme.colorScheme.tertiary, animateStats)
              StatProgressBar("Utility", character.utility, accent, animateStats)
            }
          }
        }
      }
    }
  }
}

@Composable
fun VehicleDetailScreen(
  vehicle: VehicleEntity,
  isFavorite: Boolean,
  animateStats: Boolean,
  onBack: () -> Unit,
  onToggleFavorite: () -> Unit
) {
  val context = LocalContext.current
  val accent = resolveAccentColor(vehicle.accentColorKey)

  Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 840.dp)
    ) {
      DetailTopBar(
        title = vehicle.name,
        isFavorite = isFavorite,
        onBack = onBack,
        onToggleFavorite = onToggleFavorite,
        onShare = {
          shareContent(
            context,
            "Elite Skin Tool • ${vehicle.name} (${vehicle.category})",
            "Top Speed: ${vehicle.topSpeedLabel}\nSpeed ${vehicle.speed} | Handling ${vehicle.handling} | Durability ${vehicle.durability}\n\n${vehicle.description}"
          )
        }
      )

      LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 22.dp) {
            Column(modifier = Modifier.padding(16.dp)) {
              EliteArtworkBox(
                itemType = ItemType.VEHICLE,
                itemId = vehicle.id,
                accentColorKey = vehicle.accentColorKey,
                visualVariant = vehicle.visualVariant,
                contentDescription = vehicle.name,
                modifier = Modifier
                  .fillMaxWidth()
                  .height(220.dp)
              )
              Spacer(modifier = Modifier.height(14.dp))
              Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AccentBadge(text = vehicle.category, accentColor = accent)
                AccentBadge(
                  text = vehicle.topSpeedLabel,
                  accentColor = MaterialTheme.colorScheme.secondary,
                  icon = Icons.Rounded.Speed
                )
              }
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = vehicle.name,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
              )
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = vehicle.description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }
        }

        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 20.dp) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              Text(
                text = "PERFORMANCE TELEMETRY",
                style = MaterialTheme.typography.titleMedium,
                color = accent
              )
              StatProgressBar("Speed", vehicle.speed, accent, animateStats)
              StatProgressBar("Handling", vehicle.handling, MaterialTheme.colorScheme.secondary, animateStats)
              StatProgressBar("Durability", vehicle.durability, NeonEmerald, animateStats)
            }
          }
        }
      }
    }
  }
}

@Composable
fun WeaponDetailScreen(
  weapon: WeaponEntity,
  isFavorite: Boolean,
  animateStats: Boolean,
  onBack: () -> Unit,
  onToggleFavorite: () -> Unit
) {
  val context = LocalContext.current
  val accent = resolveAccentColor(weapon.accentColorKey)

  Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 840.dp)
    ) {
      DetailTopBar(
        title = weapon.name,
        isFavorite = isFavorite,
        onBack = onBack,
        onToggleFavorite = onToggleFavorite,
        onShare = {
          shareContent(
            context,
            "Elite Skin Tool • ${weapon.name} (${weapon.category})",
            "Damage ${weapon.damage} | Accuracy ${weapon.accuracy} | Range ${weapon.range} | Fire Rate ${weapon.fireRate}\nAttachments: ${weapon.bestAttachments}\n\n${weapon.description}"
          )
        }
      )

      LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 22.dp) {
            Column(modifier = Modifier.padding(16.dp)) {
              EliteArtworkBox(
                itemType = ItemType.WEAPON,
                itemId = weapon.id,
                accentColorKey = weapon.accentColorKey,
                visualVariant = weapon.visualVariant,
                contentDescription = weapon.name,
                modifier = Modifier
                  .fillMaxWidth()
                  .height(220.dp)
              )
              Spacer(modifier = Modifier.height(14.dp))
              AccentBadge(text = weapon.category, accentColor = accent)
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = weapon.name,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
              )
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = weapon.description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
              Spacer(modifier = Modifier.height(12.dp))
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = accent.copy(alpha = 0.14f),
                modifier = Modifier.fillMaxWidth()
              ) {
                Column(modifier = Modifier.padding(12.dp)) {
                  Text(
                    text = "RECOMMENDED ATTACHMENTS",
                    style = MaterialTheme.typography.labelSmall,
                    color = accent
                  )
                  Text(
                    text = weapon.bestAttachments,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                  )
                }
              }
            }
          }
        }

        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 20.dp) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              Text(
                text = "BALLISTIC STATISTICS",
                style = MaterialTheme.typography.titleMedium,
                color = accent
              )
              StatProgressBar("Damage", weapon.damage, accent, animateStats)
              StatProgressBar("Accuracy", weapon.accuracy, MaterialTheme.colorScheme.secondary, animateStats)
              StatProgressBar("Range", weapon.range, NeonEmerald, animateStats)
              StatProgressBar("Reload Speed", weapon.reloadSpeed, MaterialTheme.colorScheme.tertiary, animateStats)
              StatProgressBar("Fire Rate", weapon.fireRate, accent, animateStats)
            }
          }
        }
      }
    }
  }
}

@Composable
fun PetDetailScreen(
  pet: PetEntity,
  isFavorite: Boolean,
  animateStats: Boolean,
  onBack: () -> Unit,
  onToggleFavorite: () -> Unit
) {
  val context = LocalContext.current
  val accent = resolveAccentColor(pet.accentColorKey)

  Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 840.dp)
    ) {
      DetailTopBar(
        title = pet.name,
        isFavorite = isFavorite,
        onBack = onBack,
        onToggleFavorite = onToggleFavorite,
        onShare = {
          shareContent(
            context,
            "Elite Skin Tool • ${pet.name} (${pet.rarity})",
            "Ability: ${pet.abilityName} - ${pet.abilityDescription}\nBest Combos: ${pet.petCombinations}"
          )
        }
      )

      LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 22.dp) {
            Column(modifier = Modifier.padding(16.dp)) {
              EliteArtworkBox(
                itemType = ItemType.PET,
                itemId = pet.id,
                accentColorKey = pet.accentColorKey,
                visualVariant = pet.visualVariant,
                contentDescription = pet.name,
                modifier = Modifier
                  .fillMaxWidth()
                  .height(230.dp)
              )
              Spacer(modifier = Modifier.height(14.dp))
              AccentBadge(text = pet.rarity, accentColor = accent, icon = Icons.Rounded.AutoAwesome)
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = pet.name,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
              )
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = pet.abilityName,
                style = MaterialTheme.typography.titleMedium,
                color = accent
              )
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = pet.abilityDescription,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }
        }

        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 20.dp) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              Text(
                text = "SKILL DETAILS & COMBINATIONS",
                style = MaterialTheme.typography.titleMedium,
                color = accent
              )
              Text(
                text = pet.skillDescription,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
              )
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxWidth()
              ) {
                Column(modifier = Modifier.padding(12.dp)) {
                  Text(
                    text = "BEST PET COMBINATIONS",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                  )
                  Text(
                    text = pet.petCombinations,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                  )
                }
              }
            }
          }
        }

        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 20.dp) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              Text(
                text = "PET STATISTICS",
                style = MaterialTheme.typography.titleMedium,
                color = accent
              )
              StatProgressBar("Support", pet.supportStat, accent, animateStats)
              StatProgressBar("Speed", pet.speedStat, MaterialTheme.colorScheme.secondary, animateStats)
              StatProgressBar("Aura Range", pet.auraRange, NeonEmerald, animateStats)
              StatProgressBar("Cooldown Efficiency", pet.cooldownStat, MaterialTheme.colorScheme.tertiary, animateStats)
            }
          }
        }
      }
    }
  }
}

@Composable
fun EmoteDetailScreen(
  emote: EmoteEntity,
  isFavorite: Boolean,
  animateStats: Boolean,
  onBack: () -> Unit,
  onToggleFavorite: () -> Unit
) {
  val context = LocalContext.current
  val haptics = LocalHapticFeedback.current
  val accent = resolveAccentColor(emote.accentColorKey)
  var isPlaying by remember(emote.id) { mutableStateOf(true) }
  var loopAction by remember(emote.id) { mutableStateOf(true) }

  Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 840.dp)
    ) {
      DetailTopBar(
        title = emote.name,
        isFavorite = isFavorite,
        onBack = onBack,
        onToggleFavorite = onToggleFavorite,
        onShare = {
          shareContent(
            context,
            "Elite Skin Tool • ${emote.name} (${emote.rarity} ${emote.category})",
            "Action Cue: ${emote.actionCue} (${emote.durationSec}s)\nCombo Tip: ${emote.comboTip}\n\n${emote.description}"
          )
        }
      )

      LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 22.dp) {
            Column(modifier = Modifier.padding(16.dp)) {
              EmoteStagePreview(
                itemId = emote.id,
                accentColorKey = emote.accentColorKey,
                accentColor = accent,
                visualVariant = emote.visualVariant,
                isPlaying = isPlaying,
                durationSec = emote.durationSec,
                loop = loopAction,
                onPlaybackFinished = {
                  if (!loopAction) {
                    isPlaying = false
                  }
                },
                modifier = Modifier
                  .fillMaxWidth()
                  .height(230.dp)
              )
              Spacer(modifier = Modifier.height(14.dp))
              Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AccentBadge(text = emote.rarity, accentColor = accent, icon = Icons.Rounded.Celebration)
                AccentBadge(text = emote.category, accentColor = MaterialTheme.colorScheme.secondary)
                AccentBadge(text = "${emote.durationSec}s", accentColor = NeonEmerald, icon = Icons.Rounded.Schedule)
              }
              Spacer(modifier = Modifier.height(10.dp))
              Text(
                text = emote.name,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
              )
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = emote.description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
              Spacer(modifier = Modifier.height(14.dp))

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Button(
                  onClick = {
                    haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                    isPlaying = !isPlaying
                  },
                  colors = ButtonDefaults.buttonColors(
                    containerColor = accent,
                    contentColor = Color.Black
                  ),
                  contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
                  modifier = Modifier
                    .weight(1f)
                    .testTag("detail_trigger_emote_button")
                ) {
                  Icon(
                    imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                    contentDescription = null
                  )
                  Spacer(modifier = Modifier.size(8.dp))
                  Text(
                    text = if (isPlaying) "STOP EMOTE ACTION" else "TRIGGER EMOTE ACTION",
                    style = MaterialTheme.typography.labelLarge
                  )
                }
              }

              Spacer(modifier = Modifier.height(10.dp))
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Column {
                  Text(
                    text = "Continuous Loop Preview",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onBackground
                  )
                  Text(
                    text = "Keep emote stage pulsing until stopped",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                  )
                }
                Switch(
                  checked = loopAction,
                  onCheckedChange = { enabled ->
                    loopAction = enabled
                    if (enabled) {
                      isPlaying = true
                    }
                  },
                  modifier = Modifier.testTag("emote_loop_switch")
                )
              }
            }
          }
        }

        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 20.dp) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              Text(
                text = "ACTION CUE & PRO COMBO",
                style = MaterialTheme.typography.titleMedium,
                color = accent
              )
              Text(
                text = emote.actionCue,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onBackground
              )
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxWidth()
              ) {
                Column(modifier = Modifier.padding(12.dp)) {
                  Text(
                    text = "TACTICAL TIMING TIP",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                  )
                  Text(
                    text = emote.comboTip,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                  )
                }
              }
            }
          }
        }

        item {
          NeonGlowCard(accentColor = accent, cornerRadius = 20.dp) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              Text(
                text = "EMOTE RATINGS",
                style = MaterialTheme.typography.titleMedium,
                color = accent
              )
              StatProgressBar("Style Score", emote.styleScore, accent, animateStats)
              StatProgressBar("Energy Level", emote.energyLevel, MaterialTheme.colorScheme.secondary, animateStats)
              StatProgressBar("Flair Rating", emote.flairRating, NeonEmerald, animateStats)
            }
          }
        }
      }
    }
  }
}

