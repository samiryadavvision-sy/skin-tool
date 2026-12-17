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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.CharacterEntity
import com.example.data.local.EmoteEntity
import com.example.data.local.GuideEntity
import com.example.data.local.ItemType
import com.example.data.local.PetEntity
import com.example.data.local.VehicleEntity
import com.example.data.local.WeaponEntity
import com.example.data.repository.EliteRepository
import com.example.ui.components.AccentBadge
import com.example.ui.components.CategoryFilterRow
import com.example.ui.components.EliteArtworkBox
import com.example.ui.components.FavoriteIconButton
import com.example.ui.components.NeonGlowCard
import com.example.ui.theme.resolveAccentColor

private data class SearchResultRow(
  val itemType: ItemType,
  val itemId: String,
  val title: String,
  val subtitle: String,
  val description: String,
  val accentColorKey: String
)

@Composable
fun SearchScreen(
  query: String,
  guides: List<GuideEntity>,
  characters: List<CharacterEntity>,
  vehicles: List<VehicleEntity>,
  weapons: List<WeaponEntity>,
  pets: List<PetEntity>,
  emotes: List<EmoteEntity>,
  favoriteKeys: Set<String>,
  onQueryChange: (String) -> Unit,
  onBack: () -> Unit,
  onOpenItem: (ItemType, String) -> Unit,
  onToggleFavorite: (ItemType, String) -> Unit
) {
  val filters = remember { listOf("All", "Guide", "Character", "Vehicle", "Weapon", "Pet", "Emote") }
  var selectedFilter by remember { mutableStateOf("All") }

  val allEntries = remember(guides, characters, vehicles, weapons, pets, emotes) {
    buildList {
      guides.forEach {
        add(SearchResultRow(ItemType.GUIDE, it.id, it.title, it.category, it.summary, it.accentColorKey))
      }
      characters.forEach {
        add(SearchResultRow(ItemType.CHARACTER, it.id, it.name, it.role, it.description, it.accentColorKey))
      }
      vehicles.forEach {
        add(SearchResultRow(ItemType.VEHICLE, it.id, it.name, "${it.category} • ${it.topSpeedLabel}", it.description, it.accentColorKey))
      }
      weapons.forEach {
        add(SearchResultRow(ItemType.WEAPON, it.id, it.name, it.category, it.description, it.accentColorKey))
      }
      pets.forEach {
        add(SearchResultRow(ItemType.PET, it.id, it.name, "${it.rarity} • ${it.abilityName}", it.abilityDescription, it.accentColorKey))
      }
      emotes.forEach {
        add(SearchResultRow(ItemType.EMOTE, it.id, it.name, "${it.category} • ${it.rarity}", it.description, it.accentColorKey))
      }
    }
  }

  val results = remember(allEntries, query, selectedFilter) {
    val q = query.trim().lowercase()
    allEntries.filter { entry ->
      val matchesFilter = selectedFilter == "All" || entry.itemType.label.equals(selectedFilter, ignoreCase = true)
      val matchesQuery = q.isEmpty() ||
        entry.title.lowercase().contains(q) ||
        entry.subtitle.lowercase().contains(q) ||
        entry.description.lowercase().contains(q)
      matchesFilter && matchesQuery
    }
  }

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
          modifier = Modifier.testTag("search_back_button")
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = stringResource(R.string.action_back),
            tint = MaterialTheme.colorScheme.onBackground
          )
        }
        OutlinedTextField(
          value = query,
          onValueChange = onQueryChange,
          placeholder = {
            Text(
              text = stringResource(R.string.search_hint),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          },
          leadingIcon = {
            Icon(
              imageVector = Icons.Rounded.Search,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary
            )
          },
          trailingIcon = {
            if (query.isNotEmpty()) {
              IconButton(onClick = { onQueryChange("") }) {
                Icon(
                  imageVector = Icons.Rounded.Close,
                  contentDescription = "Clear search"
                )
              }
            }
          },
          singleLine = true,
          shape = RoundedCornerShape(16.dp),
          colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
          ),
          modifier = Modifier
            .weight(1f)
            .padding(end = 8.dp)
            .testTag("search_input")
        )
      }

      CategoryFilterRow(
        categories = filters,
        selectedCategory = selectedFilter,
        onSelect = { selectedFilter = it }
      )
      Spacer(modifier = Modifier.height(10.dp))

      if (results.isEmpty()) {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
          contentAlignment = Alignment.Center
        ) {
          Text(
            text = stringResource(R.string.no_search_results),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      } else {
        LazyColumn(
          contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
          modifier = Modifier
            .fillMaxSize()
            .testTag("search_results_list")
        ) {
          items(results, key = { "${it.itemType.name}_${it.itemId}" }) { item ->
            val accent = resolveAccentColor(item.accentColorKey)
            val isFav = favoriteKeys.contains(
              EliteRepository.compositeKey(item.itemType, item.itemId)
            )
            NeonGlowCard(
              accentColor = accent,
              cornerRadius = 18.dp,
              onClick = { onOpenItem(item.itemType, item.itemId) },
              modifier = Modifier
                .fillMaxWidth()
                .testTag("search_result_${item.itemId}")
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
                  Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AccentBadge(text = item.itemType.label, accentColor = accent)
                    AccentBadge(text = item.subtitle, accentColor = MaterialTheme.colorScheme.secondary)
                  }
                  Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                  Text(
                    text = item.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                  )
                }
                FavoriteIconButton(
                  isFavorite = isFav,
                  onToggle = { onToggleFavorite(item.itemType, item.itemId) }
                )
              }
            }
          }
        }
      }
    }
  }
}
