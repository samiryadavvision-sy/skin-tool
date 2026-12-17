package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.CharacterEntity
import com.example.data.local.EmoteEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.GuideEntity
import com.example.data.local.ItemType
import com.example.data.local.PetEntity
import com.example.data.local.VehicleEntity
import com.example.data.local.WeaponEntity
import com.example.ui.components.AccentBadge
import com.example.ui.components.CategoryFilterRow
import com.example.ui.components.EliteArtworkBox
import com.example.ui.components.FavoriteIconButton
import com.example.ui.components.NeonGlowCard
import com.example.ui.theme.resolveAccentColor

private data class ResolvedFavoriteItem(
  val compositeKey: String,
  val itemType: ItemType,
  val itemId: String,
  val title: String,
  val subtitle: String,
  val accentColorKey: String
)

@Composable
fun FavoritesScreen(
  favorites: List<FavoriteEntity>,
  guides: List<GuideEntity>,
  characters: List<CharacterEntity>,
  vehicles: List<VehicleEntity>,
  weapons: List<WeaponEntity>,
  pets: List<PetEntity>,
  emotes: List<EmoteEntity>,
  onOpenItem: (ItemType, String) -> Unit,
  onToggleFavorite: (ItemType, String) -> Unit,
  modifier: Modifier = Modifier
) {
  val filters = remember { listOf("All", "Guide", "Character", "Vehicle", "Weapon", "Pet", "Emote") }
  var selectedFilter by remember { mutableStateOf("All") }

  val resolvedItems = remember(favorites, guides, characters, vehicles, weapons, pets, emotes) {
    val guideMap = guides.associateBy { it.id }
    val charMap = characters.associateBy { it.id }
    val vehicleMap = vehicles.associateBy { it.id }
    val weaponMap = weapons.associateBy { it.id }
    val petMap = pets.associateBy { it.id }
    val emoteMap = emotes.associateBy { it.id }

    favorites.mapNotNull { fav ->
      when (runCatching { ItemType.valueOf(fav.itemType) }.getOrNull()) {
        ItemType.GUIDE -> guideMap[fav.itemId]?.let {
          ResolvedFavoriteItem(fav.compositeKey, ItemType.GUIDE, it.id, it.title, it.category, it.accentColorKey)
        }
        ItemType.CHARACTER -> charMap[fav.itemId]?.let {
          ResolvedFavoriteItem(fav.compositeKey, ItemType.CHARACTER, it.id, it.name, it.role, it.accentColorKey)
        }
        ItemType.VEHICLE -> vehicleMap[fav.itemId]?.let {
          ResolvedFavoriteItem(fav.compositeKey, ItemType.VEHICLE, it.id, it.name, it.category, it.accentColorKey)
        }
        ItemType.WEAPON -> weaponMap[fav.itemId]?.let {
          ResolvedFavoriteItem(fav.compositeKey, ItemType.WEAPON, it.id, it.name, it.category, it.accentColorKey)
        }
        ItemType.PET -> petMap[fav.itemId]?.let {
          ResolvedFavoriteItem(fav.compositeKey, ItemType.PET, it.id, it.name, "${it.rarity} • ${it.abilityName}", it.accentColorKey)
        }
        ItemType.EMOTE -> emoteMap[fav.itemId]?.let {
          ResolvedFavoriteItem(fav.compositeKey, ItemType.EMOTE, it.id, it.name, "${it.category} • ${it.rarity}", it.accentColorKey)
        }
        null -> null
      }
    }
  }

  val filteredItems = remember(resolvedItems, selectedFilter) {
    if (selectedFilter == "All") resolvedItems
    else resolvedItems.filter { it.itemType.label.equals(selectedFilter, ignoreCase = true) }
  }

  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 840.dp)
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 14.dp)
      ) {
        Text(
          text = "FAVORITES & BOOKMARKS",
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onBackground
        )
        Text(
          text = "${resolvedItems.size} saved items stored offline",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }

      CategoryFilterRow(
        categories = filters,
        selectedCategory = selectedFilter,
        onSelect = { selectedFilter = it }
      )
      Spacer(modifier = Modifier.height(10.dp))

      if (filteredItems.isEmpty()) {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .padding(32.dp)
            .testTag("favorites_empty_state"),
          contentAlignment = Alignment.Center
        ) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            Surface(
              shape = CircleShape,
              color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
              modifier = Modifier.size(72.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Rounded.FavoriteBorder,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(34.dp)
                )
              }
            }
            Text(
              text = stringResource(R.string.no_favorites_title),
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.onBackground,
              textAlign = TextAlign.Center
            )
            Text(
              text = stringResource(R.string.no_favorites_subtitle),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              textAlign = TextAlign.Center
            )
          }
        }
      } else {
        LazyColumn(
          contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
          modifier = Modifier
            .fillMaxSize()
            .testTag("favorites_list")
        ) {
          items(filteredItems, key = { it.compositeKey }) { item ->
            val accent = resolveAccentColor(item.accentColorKey)
            NeonGlowCard(
              accentColor = accent,
              cornerRadius = 18.dp,
              onClick = { onOpenItem(item.itemType, item.itemId) },
              modifier = Modifier
                .fillMaxWidth()
                .testTag("favorite_item_${item.itemId}")
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
              ) {
                if (item.itemType == ItemType.GUIDE) {
                  Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = accent.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.55f)),
                    modifier = Modifier.size(56.dp)
                  ) {
                    Box(contentAlignment = Alignment.Center) {
                      Icon(
                        imageVector = Icons.Rounded.MenuBook,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(26.dp)
                      )
                    }
                  }
                } else {
                  EliteArtworkBox(
                    itemType = item.itemType,
                    itemId = item.itemId,
                    accentColorKey = item.accentColorKey,
                    contentDescription = item.title,
                    showEmblem = false,
                    modifier = Modifier.size(56.dp)
                  )
                }
                Column(
                  modifier = Modifier.weight(1f),
                  verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                  AccentBadge(text = item.itemType.label, accentColor = accent)
                  Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                  Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                }
                FavoriteIconButton(
                  isFavorite = true,
                  onToggle = { onToggleFavorite(item.itemType, item.itemId) },
                  testTag = "unfavorite_${item.itemId}"
                )
              }
            }
          }
        }
      }
    }
  }
}
