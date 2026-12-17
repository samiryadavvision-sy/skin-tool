package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.CharacterEntity
import com.example.data.local.EmoteEntity
import com.example.data.local.ItemType
import com.example.data.local.PetEntity
import com.example.data.local.VehicleEntity
import com.example.data.local.WeaponEntity
import com.example.data.repository.EliteRepository
import com.example.ui.components.AccentBadge
import com.example.ui.components.CategoryFilterRow
import com.example.ui.components.EliteArtworkBox
import com.example.ui.components.EmoteStagePreview
import com.example.ui.components.FavoriteIconButton
import com.example.ui.components.NeonGlowCard
import com.example.ui.components.StatProgressBar
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonGold
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.resolveAccentColor
import com.example.ui.viewmodel.CollectionTab
import kotlinx.coroutines.delay

@Composable
fun CollectionScreen(
  selectedTab: CollectionTab,
  characters: List<CharacterEntity>,
  vehicles: List<VehicleEntity>,
  weapons: List<WeaponEntity>,
  pets: List<PetEntity>,
  emotes: List<EmoteEntity>,
  favoriteKeys: Set<String>,
  compactGrid: Boolean,
  animateStats: Boolean,
  onSelectTab: (CollectionTab) -> Unit,
  onOpenSearch: () -> Unit,
  onCharacterClick: (CharacterEntity) -> Unit,
  onVehicleClick: (VehicleEntity) -> Unit,
  onWeaponClick: (WeaponEntity) -> Unit,
  onPetClick: (PetEntity) -> Unit,
  onEmoteClick: (EmoteEntity) -> Unit,
  onToggleFavorite: (ItemType, String) -> Unit,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier.fillMaxSize(),
    contentAlignment = Alignment.TopCenter
  ) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 960.dp)
    ) {
      // Header
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(start = 20.dp, end = 12.dp, top = 14.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = "COLLECTION HUB",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
          )
          Text(
            text = "Characters, Vehicles, Weapons, Pets & Emotes",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
        IconButton(
          onClick = onOpenSearch,
          modifier = Modifier.testTag("collection_search_button")
        ) {
          Icon(
            imageVector = Icons.Rounded.Search,
            contentDescription = stringResource(R.string.action_search),
            tint = MaterialTheme.colorScheme.onBackground
          )
        }
      }

      // Tabs
      ScrollableTabRow(
        selectedTabIndex = selectedTab.ordinal,
        edgePadding = 16.dp,
        containerColor = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.primary,
        divider = {}
      ) {
        CollectionTab.entries.forEach { tab ->
          val selected = tab == selectedTab
          Tab(
            selected = selected,
            onClick = { onSelectTab(tab) },
            text = {
              Text(
                text = tab.label.uppercase(),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
              )
            },
            modifier = Modifier.testTag("collection_tab_${tab.name.lowercase()}")
          )
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      var playingEmoteId by remember { mutableStateOf<String?>(null) }
      val haptics = LocalHapticFeedback.current

      AnimatedContent(
        targetState = selectedTab,
        label = "collection_tab_content",
        modifier = Modifier.fillMaxSize()
      ) { tab ->
        when (tab) {
          CollectionTab.ALL -> AllSectionsTab(
            characters = characters,
            vehicles = vehicles,
            weapons = weapons,
            pets = pets,
            emotes = emotes,
            favoriteKeys = favoriteKeys,
            playingEmoteId = playingEmoteId,
            onTogglePlayEmote = { emoteId ->
              haptics.performHapticFeedback(HapticFeedbackType.LongPress)
              playingEmoteId = if (playingEmoteId == emoteId) null else emoteId
            },
            onEmotePlaybackFinished = { emoteId ->
              if (playingEmoteId == emoteId) {
                playingEmoteId = null
              }
            },
            onSelectTab = onSelectTab,
            onCharacterClick = onCharacterClick,
            onVehicleClick = onVehicleClick,
            onWeaponClick = onWeaponClick,
            onPetClick = onPetClick,
            onEmoteClick = onEmoteClick,
            onToggleFavorite = onToggleFavorite
          )

          CollectionTab.CHARACTERS -> CharactersGridTab(
            characters = characters,
            favoriteKeys = favoriteKeys,
            compactGrid = compactGrid,
            onCharacterClick = onCharacterClick,
            onToggleFavorite = { onToggleFavorite(ItemType.CHARACTER, it.id) }
          )

          CollectionTab.VEHICLES -> VehiclesListTab(
            vehicles = vehicles,
            favoriteKeys = favoriteKeys,
            animateStats = animateStats,
            onVehicleClick = onVehicleClick,
            onToggleFavorite = { onToggleFavorite(ItemType.VEHICLE, it.id) }
          )

          CollectionTab.WEAPONS -> WeaponsListTab(
            weapons = weapons,
            favoriteKeys = favoriteKeys,
            animateStats = animateStats,
            onWeaponClick = onWeaponClick,
            onToggleFavorite = { onToggleFavorite(ItemType.WEAPON, it.id) }
          )

          CollectionTab.PETS -> PetsGridTab(
            pets = pets,
            favoriteKeys = favoriteKeys,
            onPetClick = onPetClick,
            onToggleFavorite = { onToggleFavorite(ItemType.PET, it.id) }
          )

          CollectionTab.EMOTES -> EmotesGridTab(
            emotes = emotes,
            favoriteKeys = favoriteKeys,
            playingEmoteId = playingEmoteId,
            onTogglePlayEmote = { emoteId ->
              haptics.performHapticFeedback(HapticFeedbackType.LongPress)
              playingEmoteId = if (playingEmoteId == emoteId) null else emoteId
            },
            onEmotePlaybackFinished = { emoteId ->
              if (playingEmoteId == emoteId) {
                playingEmoteId = null
              }
            },
            onEmoteClick = onEmoteClick,
            onToggleFavorite = { onToggleFavorite(ItemType.EMOTE, it.id) }
          )
        }
      }
    }
  }
}

@Composable
private fun AllSectionsTab(
  characters: List<CharacterEntity>,
  vehicles: List<VehicleEntity>,
  weapons: List<WeaponEntity>,
  pets: List<PetEntity>,
  emotes: List<EmoteEntity>,
  favoriteKeys: Set<String>,
  playingEmoteId: String?,
  onTogglePlayEmote: (String) -> Unit,
  onEmotePlaybackFinished: (String) -> Unit,
  onSelectTab: (CollectionTab) -> Unit,
  onCharacterClick: (CharacterEntity) -> Unit,
  onVehicleClick: (VehicleEntity) -> Unit,
  onWeaponClick: (WeaponEntity) -> Unit,
  onPetClick: (PetEntity) -> Unit,
  onEmoteClick: (EmoteEntity) -> Unit,
  onToggleFavorite: (ItemType, String) -> Unit
) {
  LazyColumn(
    contentPadding = PaddingValues(top = 4.dp, bottom = 28.dp),
    verticalArrangement = Arrangement.spacedBy(22.dp),
    modifier = Modifier
      .fillMaxSize()
      .testTag("collection_all_sections")
  ) {
    // 1. Characters Section
    item(key = "section_characters") {
      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        CategorySectionHeader(
          title = "Characters",
          subtitle = "${characters.size} unique hero skins & abilities",
          icon = Icons.Rounded.Shield,
          accentColor = NeonCyan,
          viewAllTestTag = "section_view_all_characters",
          onViewAll = { onSelectTab(CollectionTab.CHARACTERS) }
        )
        LazyRow(
          contentPadding = PaddingValues(horizontal = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("section_row_characters")
        ) {
          items(characters, key = { it.id }) { character ->
            val accent = resolveAccentColor(character.accentColorKey)
            val isFav = favoriteKeys.contains(
              EliteRepository.compositeKey(ItemType.CHARACTER, character.id)
            )
            SectionShowcaseCard(
              itemType = ItemType.CHARACTER,
              itemId = character.id,
              accentColorKey = character.accentColorKey,
              visualVariant = character.visualVariant,
              badgeText = character.role,
              title = character.name,
              subtitle = character.abilityName,
              accentColor = accent,
              isFavorite = isFav,
              imageHeight = 136.dp,
              cardWidth = 172.dp,
              onClick = { onCharacterClick(character) },
              onToggleFavorite = { onToggleFavorite(ItemType.CHARACTER, character.id) },
              cardTestTag = "all_character_card_${character.id}",
              favTestTag = "all_character_fav_${character.id}"
            )
          }
        }
      }
    }

    item(key = "divider_1") { SectionDivider() }

    // 2. Vehicles Section
    item(key = "section_vehicles") {
      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        CategorySectionHeader(
          title = "Vehicles",
          subtitle = "${vehicles.size} rides across every terrain class",
          icon = Icons.Rounded.DirectionsCar,
          accentColor = NeonMagenta,
          viewAllTestTag = "section_view_all_vehicles",
          onViewAll = { onSelectTab(CollectionTab.VEHICLES) }
        )
        LazyRow(
          contentPadding = PaddingValues(horizontal = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("section_row_vehicles")
        ) {
          items(vehicles, key = { it.id }) { vehicle ->
            val accent = resolveAccentColor(vehicle.accentColorKey)
            val isFav = favoriteKeys.contains(
              EliteRepository.compositeKey(ItemType.VEHICLE, vehicle.id)
            )
            SectionShowcaseCard(
              itemType = ItemType.VEHICLE,
              itemId = vehicle.id,
              accentColorKey = vehicle.accentColorKey,
              visualVariant = vehicle.visualVariant,
              badgeText = vehicle.category,
              title = vehicle.name,
              subtitle = vehicle.topSpeedLabel,
              accentColor = accent,
              isFavorite = isFav,
              imageHeight = 122.dp,
              cardWidth = 192.dp,
              onClick = { onVehicleClick(vehicle) },
              onToggleFavorite = { onToggleFavorite(ItemType.VEHICLE, vehicle.id) },
              cardTestTag = "all_vehicle_card_${vehicle.id}",
              favTestTag = "all_vehicle_fav_${vehicle.id}"
            )
          }
        }
      }
    }

    item(key = "divider_2") { SectionDivider() }

    // 3. Weapons Section
    item(key = "section_weapons") {
      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        CategorySectionHeader(
          title = "Weapons",
          subtitle = "${weapons.size} tactical firearms & energy arms",
          icon = Icons.Rounded.GpsFixed,
          accentColor = ElectricBlue,
          viewAllTestTag = "section_view_all_weapons",
          onViewAll = { onSelectTab(CollectionTab.WEAPONS) }
        )
        LazyRow(
          contentPadding = PaddingValues(horizontal = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("section_row_weapons")
        ) {
          items(weapons, key = { it.id }) { weapon ->
            val accent = resolveAccentColor(weapon.accentColorKey)
            val isFav = favoriteKeys.contains(
              EliteRepository.compositeKey(ItemType.WEAPON, weapon.id)
            )
            SectionShowcaseCard(
              itemType = ItemType.WEAPON,
              itemId = weapon.id,
              accentColorKey = weapon.accentColorKey,
              visualVariant = weapon.visualVariant,
              badgeText = weapon.category,
              title = weapon.name,
              subtitle = "DMG ${weapon.damage} • ACC ${weapon.accuracy}",
              accentColor = accent,
              isFavorite = isFav,
              imageHeight = 122.dp,
              cardWidth = 192.dp,
              onClick = { onWeaponClick(weapon) },
              onToggleFavorite = { onToggleFavorite(ItemType.WEAPON, weapon.id) },
              cardTestTag = "all_weapon_card_${weapon.id}",
              favTestTag = "all_weapon_fav_${weapon.id}"
            )
          }
        }
      }
    }

    item(key = "divider_3") { SectionDivider() }

    // 4. Pets Section
    item(key = "section_pets") {
      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        CategorySectionHeader(
          title = "Pets",
          subtitle = "${pets.size} mythic & legendary companions",
          icon = Icons.Rounded.Pets,
          accentColor = NeonGold,
          viewAllTestTag = "section_view_all_pets",
          onViewAll = { onSelectTab(CollectionTab.PETS) }
        )
        LazyRow(
          contentPadding = PaddingValues(horizontal = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("section_row_pets")
        ) {
          items(pets, key = { it.id }) { pet ->
            val accent = resolveAccentColor(pet.accentColorKey)
            val isFav = favoriteKeys.contains(
              EliteRepository.compositeKey(ItemType.PET, pet.id)
            )
            SectionShowcaseCard(
              itemType = ItemType.PET,
              itemId = pet.id,
              accentColorKey = pet.accentColorKey,
              visualVariant = pet.visualVariant,
              badgeText = pet.rarity,
              title = pet.name,
              subtitle = pet.abilityName,
              accentColor = accent,
              isFavorite = isFav,
              imageHeight = 136.dp,
              cardWidth = 172.dp,
              onClick = { onPetClick(pet) },
              onToggleFavorite = { onToggleFavorite(ItemType.PET, pet.id) },
              cardTestTag = "all_pet_card_${pet.id}",
              favTestTag = "all_pet_fav_${pet.id}"
            )
          }
        }
      }
    }

    item(key = "divider_4") { SectionDivider() }

    // 5. Emotes Section (matched visual style with individual artwork per emote)
    item(key = "section_emotes") {
      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        CategorySectionHeader(
          title = "Emotes",
          subtitle = "${emotes.size} interactive action poses & dances",
          icon = Icons.Rounded.Celebration,
          accentColor = NeonPurple,
          viewAllTestTag = "section_view_all_emotes",
          onViewAll = { onSelectTab(CollectionTab.EMOTES) }
        )
        LazyRow(
          contentPadding = PaddingValues(horizontal = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("section_row_emotes")
        ) {
          items(emotes, key = { it.id }) { emote ->
            val accent = resolveAccentColor(emote.accentColorKey)
            val isFav = favoriteKeys.contains(
              EliteRepository.compositeKey(ItemType.EMOTE, emote.id)
            )
            val isPlaying = playingEmoteId == emote.id
            NeonGlowCard(
              accentColor = accent,
              cornerRadius = 20.dp,
              onClick = { onEmoteClick(emote) },
              modifier = Modifier
                .width(178.dp)
                .testTag("all_emote_card_${emote.id}")
            ) {
              Column(modifier = Modifier.padding(11.dp)) {
                Box {
                  EmoteStagePreview(
                    itemId = emote.id,
                    accentColorKey = emote.accentColorKey,
                    accentColor = accent,
                    visualVariant = emote.visualVariant,
                    isPlaying = isPlaying,
                    durationSec = emote.durationSec.coerceAtLeast(3.0f),
                    onPlaybackFinished = { onEmotePlaybackFinished(emote.id) },
                    modifier = Modifier
                      .fillMaxWidth()
                      .height(136.dp)
                  )
                  FavoriteIconButton(
                    isFavorite = isFav,
                    onToggle = { onToggleFavorite(ItemType.EMOTE, emote.id) },
                    modifier = Modifier.align(Alignment.TopEnd),
                    testTag = "all_emote_fav_${emote.id}"
                  )
                }
                Spacer(modifier = Modifier.height(10.dp))
                AccentBadge(text = "${emote.category} • ${emote.rarity}", accentColor = accent)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                  text = emote.name,
                  style = MaterialTheme.typography.titleMedium,
                  color = MaterialTheme.colorScheme.onBackground,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                Text(
                  text = emote.actionCue,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                  onClick = { onTogglePlayEmote(emote.id) },
                  colors = ButtonDefaults.buttonColors(
                    containerColor = accent.copy(alpha = if (isPlaying) 0.9f else 0.22f),
                    contentColor = if (isPlaying) Color.Black else MaterialTheme.colorScheme.onBackground
                  ),
                  contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                  modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("all_emote_play_btn_${emote.id}")
                ) {
                  Icon(
                    imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                  )
                  Spacer(modifier = Modifier.size(6.dp))
                  Text(
                    text = if (isPlaying) "STOP" else "PLAY EMOTE",
                    style = MaterialTheme.typography.labelMedium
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
private fun CategorySectionHeader(
  title: String,
  subtitle: String,
  icon: ImageVector,
  accentColor: Color,
  viewAllTestTag: String,
  onViewAll: () -> Unit
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(start = 16.dp, end = 8.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
      modifier = Modifier.weight(1f)
    ) {
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = accentColor.copy(alpha = 0.16f),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.55f)),
        modifier = Modifier.size(38.dp)
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = accentColor,
            modifier = Modifier.size(20.dp)
          )
        }
      }
      Column {
        Text(
          text = title.uppercase(),
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onBackground,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
      }
    }
    TextButton(
      onClick = onViewAll,
      modifier = Modifier.testTag(viewAllTestTag)
    ) {
      Text(
        text = "VIEW ALL",
        style = MaterialTheme.typography.labelMedium,
        color = accentColor,
        fontWeight = FontWeight.Bold
      )
      Spacer(modifier = Modifier.width(4.dp))
      Icon(
        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
        contentDescription = null,
        tint = accentColor,
        modifier = Modifier.size(16.dp)
      )
    }
  }
}

@Composable
private fun SectionDivider() {
  HorizontalDivider(
    modifier = Modifier.padding(horizontal = 20.dp),
    thickness = 1.dp,
    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
  )
}

@Composable
private fun SectionShowcaseCard(
  itemType: ItemType,
  itemId: String,
  accentColorKey: String,
  visualVariant: Int,
  badgeText: String,
  title: String,
  subtitle: String,
  accentColor: Color,
  isFavorite: Boolean,
  imageHeight: androidx.compose.ui.unit.Dp,
  cardWidth: androidx.compose.ui.unit.Dp,
  onClick: () -> Unit,
  onToggleFavorite: () -> Unit,
  cardTestTag: String,
  favTestTag: String
) {
  NeonGlowCard(
    accentColor = accentColor,
    cornerRadius = 20.dp,
    onClick = onClick,
    modifier = Modifier
      .width(cardWidth)
      .testTag(cardTestTag)
  ) {
    Column(modifier = Modifier.padding(11.dp)) {
      Box {
        EliteArtworkBox(
          itemType = itemType,
          itemId = itemId,
          accentColorKey = accentColorKey,
          visualVariant = visualVariant,
          contentDescription = title,
          modifier = Modifier
            .fillMaxWidth()
            .height(imageHeight)
        )
        FavoriteIconButton(
          isFavorite = isFavorite,
          onToggle = onToggleFavorite,
          modifier = Modifier.align(Alignment.TopStart),
          testTag = favTestTag
        )
      }
      Spacer(modifier = Modifier.height(10.dp))
      AccentBadge(text = badgeText, accentColor = accentColor)
      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onBackground,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
    }
  }
}

@Composable
private fun CharactersGridTab(
  characters: List<CharacterEntity>,
  favoriteKeys: Set<String>,
  compactGrid: Boolean,
  onCharacterClick: (CharacterEntity) -> Unit,
  onToggleFavorite: (CharacterEntity) -> Unit
) {
  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val columns = when {
      maxWidth >= 700.dp -> 3
      compactGrid -> 2
      else -> 2
    }

    LazyVerticalGrid(
      columns = GridCells.Fixed(columns),
      contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 24.dp),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
      modifier = Modifier
        .fillMaxSize()
        .testTag("characters_grid")
    ) {
      items(characters, key = { it.id }) { character ->
        val accent = resolveAccentColor(character.accentColorKey)
        val isFav = favoriteKeys.contains(
          EliteRepository.compositeKey(ItemType.CHARACTER, character.id)
        )
        NeonGlowCard(
          accentColor = accent,
          cornerRadius = 20.dp,
          onClick = { onCharacterClick(character) },
          modifier = Modifier
            .fillMaxWidth()
            .testTag("character_card_${character.id}")
        ) {
          Column(modifier = Modifier.padding(12.dp)) {
            Box {
              EliteArtworkBox(
                itemType = ItemType.CHARACTER,
                itemId = character.id,
                accentColorKey = character.accentColorKey,
                visualVariant = character.visualVariant,
                contentDescription = character.name,
                modifier = Modifier
                  .fillMaxWidth()
                  .height(152.dp)
              )
              FavoriteIconButton(
                isFavorite = isFav,
                onToggle = { onToggleFavorite(character) },
                modifier = Modifier.align(Alignment.TopStart),
                testTag = "character_fav_${character.id}"
              )
            }
            Spacer(modifier = Modifier.height(10.dp))
            AccentBadge(text = character.role, accentColor = accent)
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = character.name,
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.onBackground,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
            Text(
              text = character.abilityName,
              style = MaterialTheme.typography.labelMedium,
              color = accent,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = character.description,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis
            )
          }
        }
      }
    }
  }
}

@Composable
private fun VehiclesListTab(
  vehicles: List<VehicleEntity>,
  favoriteKeys: Set<String>,
  animateStats: Boolean,
  onVehicleClick: (VehicleEntity) -> Unit,
  onToggleFavorite: (VehicleEntity) -> Unit
) {
  val categories = remember {
    listOf(
      "All",
      "Sports Cars",
      "Monster Trucks",
      "Motorcycles",
      "Jeeps",
      "Special Vehicles",
      "Premium Vehicles"
    )
  }
  var selectedCategory by remember { mutableStateOf("All") }

  val filtered = remember(vehicles, selectedCategory) {
    if (selectedCategory == "All") vehicles
    else vehicles.filter { it.category == selectedCategory }
  }

  Column(modifier = Modifier.fillMaxSize()) {
    CategoryFilterRow(
      categories = categories,
      selectedCategory = selectedCategory,
      onSelect = { selectedCategory = it }
    )
    Spacer(modifier = Modifier.height(10.dp))

    LazyColumn(
      contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
      modifier = Modifier
        .fillMaxSize()
        .testTag("vehicles_list")
    ) {
      items(filtered, key = { it.id }) { vehicle ->
        val accent = resolveAccentColor(vehicle.accentColorKey)
        val isFav = favoriteKeys.contains(
          EliteRepository.compositeKey(ItemType.VEHICLE, vehicle.id)
        )
        NeonGlowCard(
          accentColor = accent,
          cornerRadius = 22.dp,
          onClick = { onVehicleClick(vehicle) },
          modifier = Modifier
            .fillMaxWidth()
            .testTag("vehicle_card_${vehicle.id}")
        ) {
          Column(modifier = Modifier.padding(14.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              EliteArtworkBox(
                itemType = ItemType.VEHICLE,
                itemId = vehicle.id,
                accentColorKey = vehicle.accentColorKey,
                visualVariant = vehicle.visualVariant,
                contentDescription = vehicle.name,
                modifier = Modifier
                  .widthIn(min = 120.dp, max = 136.dp)
                  .height(100.dp)
              )
              Column(modifier = Modifier.weight(1f)) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  AccentBadge(text = vehicle.category, accentColor = accent)
                  FavoriteIconButton(
                    isFavorite = isFav,
                    onToggle = { onToggleFavorite(vehicle) },
                    testTag = "vehicle_fav_${vehicle.id}"
                  )
                }
                Text(
                  text = vehicle.name,
                  style = MaterialTheme.typography.titleLarge,
                  color = MaterialTheme.colorScheme.onBackground,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                AccentBadge(
                  text = vehicle.topSpeedLabel,
                  accentColor = MaterialTheme.colorScheme.secondary,
                  icon = Icons.Rounded.Speed
                )
              }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
              text = vehicle.description,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
              StatProgressBar(
                label = "Speed",
                value = vehicle.speed,
                accentColor = accent,
                animate = animateStats,
                modifier = Modifier.weight(1f)
              )
              StatProgressBar(
                label = "Handling",
                value = vehicle.handling,
                accentColor = MaterialTheme.colorScheme.secondary,
                animate = animateStats,
                modifier = Modifier.weight(1f)
              )
              StatProgressBar(
                label = "Durability",
                value = vehicle.durability,
                accentColor = MaterialTheme.colorScheme.tertiary,
                animate = animateStats,
                modifier = Modifier.weight(1f)
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun WeaponsListTab(
  weapons: List<WeaponEntity>,
  favoriteKeys: Set<String>,
  animateStats: Boolean,
  onWeaponClick: (WeaponEntity) -> Unit,
  onToggleFavorite: (WeaponEntity) -> Unit
) {
  val categories = remember {
    listOf(
      "All",
      "Assault Rifles",
      "Sniper Rifles",
      "Shotguns",
      "SMGs",
      "Pistols",
      "Special Weapons"
    )
  }
  var selectedCategory by remember { mutableStateOf("All") }

  val filtered = remember(weapons, selectedCategory) {
    if (selectedCategory == "All") weapons
    else weapons.filter { it.category == selectedCategory }
  }

  Column(modifier = Modifier.fillMaxSize()) {
    CategoryFilterRow(
      categories = categories,
      selectedCategory = selectedCategory,
      onSelect = { selectedCategory = it }
    )
    Spacer(modifier = Modifier.height(10.dp))

    LazyColumn(
      contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
      modifier = Modifier
        .fillMaxSize()
        .testTag("weapons_list")
    ) {
      items(filtered, key = { it.id }) { weapon ->
        val accent = resolveAccentColor(weapon.accentColorKey)
        val isFav = favoriteKeys.contains(
          EliteRepository.compositeKey(ItemType.WEAPON, weapon.id)
        )
        NeonGlowCard(
          accentColor = accent,
          cornerRadius = 22.dp,
          onClick = { onWeaponClick(weapon) },
          modifier = Modifier
            .fillMaxWidth()
            .testTag("weapon_card_${weapon.id}")
        ) {
          Column(modifier = Modifier.padding(14.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              EliteArtworkBox(
                itemType = ItemType.WEAPON,
                itemId = weapon.id,
                accentColorKey = weapon.accentColorKey,
                visualVariant = weapon.visualVariant,
                contentDescription = weapon.name,
                modifier = Modifier
                  .widthIn(min = 120.dp, max = 136.dp)
                  .height(98.dp)
              )
              Column(modifier = Modifier.weight(1f)) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  AccentBadge(text = weapon.category, accentColor = accent)
                  FavoriteIconButton(
                    isFavorite = isFav,
                    onToggle = { onToggleFavorite(weapon) },
                    testTag = "weapon_fav_${weapon.id}"
                  )
                }
                Text(
                  text = weapon.name,
                  style = MaterialTheme.typography.titleLarge,
                  color = MaterialTheme.colorScheme.onBackground,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                Text(
                  text = weapon.description,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  maxLines = 2,
                  overflow = TextOverflow.Ellipsis
                )
              }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
              StatProgressBar(
                label = "Damage",
                value = weapon.damage,
                accentColor = accent,
                animate = animateStats,
                modifier = Modifier.weight(1f)
              )
              StatProgressBar(
                label = "Accuracy",
                value = weapon.accuracy,
                accentColor = MaterialTheme.colorScheme.secondary,
                animate = animateStats,
                modifier = Modifier.weight(1f)
              )
              StatProgressBar(
                label = "Fire Rate",
                value = weapon.fireRate,
                accentColor = MaterialTheme.colorScheme.tertiary,
                animate = animateStats,
                modifier = Modifier.weight(1f)
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun PetsGridTab(
  pets: List<PetEntity>,
  favoriteKeys: Set<String>,
  onPetClick: (PetEntity) -> Unit,
  onToggleFavorite: (PetEntity) -> Unit
) {
  val rarities = remember { listOf("All", "Mythic", "Legendary", "Epic") }
  var selectedRarity by remember { mutableStateOf("All") }

  val filtered = remember(pets, selectedRarity) {
    if (selectedRarity == "All") pets
    else pets.filter { it.rarity.equals(selectedRarity, ignoreCase = true) }
  }

  Column(modifier = Modifier.fillMaxSize()) {
    CategoryFilterRow(
      categories = rarities,
      selectedCategory = selectedRarity,
      onSelect = { selectedRarity = it }
    )
    Spacer(modifier = Modifier.height(10.dp))

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
      val columns = if (maxWidth >= 700.dp) 3 else 2
      LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
          .fillMaxSize()
          .testTag("pets_grid")
      ) {
        items(filtered, key = { it.id }) { pet ->
          val accent = resolveAccentColor(pet.accentColorKey)
          val isFav = favoriteKeys.contains(
            EliteRepository.compositeKey(ItemType.PET, pet.id)
          )
          NeonGlowCard(
            accentColor = accent,
            cornerRadius = 22.dp,
            onClick = { onPetClick(pet) },
            modifier = Modifier
              .fillMaxWidth()
              .testTag("pet_card_${pet.id}")
          ) {
            Column(modifier = Modifier.padding(12.dp)) {
              Box {
                EliteArtworkBox(
                  itemType = ItemType.PET,
                  itemId = pet.id,
                  accentColorKey = pet.accentColorKey,
                  visualVariant = pet.visualVariant,
                  contentDescription = pet.name,
                  modifier = Modifier
                    .fillMaxWidth()
                    .height(142.dp)
                )
                FavoriteIconButton(
                  isFavorite = isFav,
                  onToggle = { onToggleFavorite(pet) },
                  modifier = Modifier.align(Alignment.TopStart),
                  testTag = "pet_fav_${pet.id}"
                )
              }
              Spacer(modifier = Modifier.height(10.dp))
              AccentBadge(text = pet.rarity, accentColor = accent)
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = pet.name,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
              Text(
                text = pet.abilityName,
                style = MaterialTheme.typography.labelMedium,
                color = accent,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = pet.abilityDescription,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun EmotesGridTab(
  emotes: List<EmoteEntity>,
  favoriteKeys: Set<String>,
  playingEmoteId: String?,
  onTogglePlayEmote: (String) -> Unit,
  onEmotePlaybackFinished: (String) -> Unit,
  onEmoteClick: (EmoteEntity) -> Unit,
  onToggleFavorite: (EmoteEntity) -> Unit
) {
  val categories = remember { listOf("All", "Victory", "Dance", "Taunt", "Greeting") }
  var selectedCategory by remember { mutableStateOf("All") }

  val filtered = remember(emotes, selectedCategory) {
    if (selectedCategory == "All") emotes
    else emotes.filter { it.category.equals(selectedCategory, ignoreCase = true) }
  }

  Column(modifier = Modifier.fillMaxSize()) {
    CategoryFilterRow(
      categories = categories,
      selectedCategory = selectedCategory,
      onSelect = { selectedCategory = it }
    )
    Spacer(modifier = Modifier.height(10.dp))

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
      val columns = if (maxWidth >= 700.dp) 3 else 2
      LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
          .fillMaxSize()
          .testTag("emotes_grid")
      ) {
        items(filtered, key = { it.id }) { emote ->
          val accent = resolveAccentColor(emote.accentColorKey)
          val isFav = favoriteKeys.contains(
            EliteRepository.compositeKey(ItemType.EMOTE, emote.id)
          )
          val isPlaying = playingEmoteId == emote.id

          NeonGlowCard(
            accentColor = accent,
            cornerRadius = 22.dp,
            onClick = { onEmoteClick(emote) },
            modifier = Modifier
              .fillMaxWidth()
              .testTag("emote_card_${emote.id}")
          ) {
            Column(modifier = Modifier.padding(12.dp)) {
              Box {
                EmoteStagePreview(
                  itemId = emote.id,
                  accentColorKey = emote.accentColorKey,
                  accentColor = accent,
                  visualVariant = emote.visualVariant,
                  isPlaying = isPlaying,
                  durationSec = emote.durationSec.coerceAtLeast(3.0f),
                  onPlaybackFinished = { onEmotePlaybackFinished(emote.id) },
                  modifier = Modifier
                    .fillMaxWidth()
                    .height(142.dp)
                )
                FavoriteIconButton(
                  isFavorite = isFav,
                  onToggle = { onToggleFavorite(emote) },
                  modifier = Modifier.align(Alignment.TopEnd),
                  testTag = "emote_fav_${emote.id}"
                )
              }
              Spacer(modifier = Modifier.height(10.dp))
              AccentBadge(text = "${emote.category} • ${emote.rarity}", accentColor = accent)
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = emote.name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
              Text(
                text = emote.actionCue,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
              Spacer(modifier = Modifier.height(8.dp))
              Button(
                onClick = { onTogglePlayEmote(emote.id) },
                colors = ButtonDefaults.buttonColors(
                  containerColor = accent.copy(alpha = if (isPlaying) 0.9f else 0.22f),
                  contentColor = if (isPlaying) Color.Black else MaterialTheme.colorScheme.onBackground
                ),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                modifier = Modifier
                  .fillMaxWidth()
                  .heightIn(min = 48.dp)
                  .testTag("emote_play_btn_${emote.id}")
              ) {
                Icon(
                  imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                  contentDescription = null,
                  modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.size(6.dp))
                Text(
                  text = if (isPlaying) "STOP" else "PLAY EMOTE",
                  style = MaterialTheme.typography.labelMedium
                )
              }
            }
          }
        }
      }
    }
  }
}
