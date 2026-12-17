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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.GuideEntity
import com.example.data.local.ItemType
import com.example.data.repository.EliteRepository
import com.example.ui.components.AccentBadge
import com.example.ui.components.CategoryFilterRow
import com.example.ui.components.FavoriteIconButton
import com.example.ui.components.NeonGlowCard
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.resolveAccentColor

@Composable
fun GuidesScreen(
  guides: List<GuideEntity>,
  favoriteKeys: Set<String>,
  onGuideClick: (GuideEntity) -> Unit,
  onToggleFavorite: (GuideEntity) -> Unit,
  onOpenCharacterGuides: () -> Unit,
  onOpenSearch: () -> Unit,
  modifier: Modifier = Modifier
) {
  val categories = remember { listOf("All", "Fundamentals", "Combat", "Strategy", "Setup") }
  var selectedCategory by remember { mutableStateOf("All") }

  val filteredGuides = remember(guides, selectedCategory) {
    if (selectedCategory == "All") guides
    else guides.filter { it.category.equals(selectedCategory, ignoreCase = true) }
  }

  Box(
    modifier = modifier.fillMaxSize(),
    contentAlignment = Alignment.TopCenter
  ) {
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 840.dp),
      contentPadding = PaddingValues(bottom = 24.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      item {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 12.dp, top = 14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = stringResource(R.string.cat_complete_guides).uppercase(),
              style = MaterialTheme.typography.headlineMedium,
              color = MaterialTheme.colorScheme.onBackground
            )
            Text(
              text = "Tactical playbooks, battle tips & pro settings",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
          IconButton(
            onClick = onOpenSearch,
            modifier = Modifier.testTag("guides_search_button")
          ) {
            Icon(
              imageVector = Icons.Rounded.Search,
              contentDescription = stringResource(R.string.action_search),
              tint = MaterialTheme.colorScheme.onBackground
            )
          }
        }
      }

      // Quick Banner to Character Guides
      item {
        NeonGlowCard(
          accentColor = NeonCyan,
          cornerRadius = 18.dp,
          onClick = onOpenCharacterGuides,
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .testTag("banner_character_guides")
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
              modifier = Modifier.weight(1f)
            ) {
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = NeonCyan.copy(alpha = 0.16f),
                modifier = Modifier.size(42.dp)
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector = Icons.Rounded.Shield,
                    contentDescription = null,
                    tint = NeonCyan
                  )
                }
              }
              Column {
                Text(
                  text = stringResource(R.string.cat_character_guides),
                  style = MaterialTheme.typography.titleMedium,
                  color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                  text = "Browse hero abilities, combos & stat bars",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }
            }
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
              contentDescription = null,
              tint = NeonCyan
            )
          }
        }
      }

      item {
        CategoryFilterRow(
          categories = categories,
          selectedCategory = selectedCategory,
          onSelect = { selectedCategory = it }
        )
      }

      items(filteredGuides, key = { it.id }) { guide ->
        val accent = resolveAccentColor(guide.accentColorKey)
        val isFav = favoriteKeys.contains(EliteRepository.compositeKey(ItemType.GUIDE, guide.id))

        NeonGlowCard(
          accentColor = accent,
          cornerRadius = 20.dp,
          onClick = { onGuideClick(guide) },
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .testTag("guide_card_${guide.id}")
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                AccentBadge(
                  text = guide.category,
                  accentColor = accent,
                  icon = Icons.Rounded.MenuBook
                )
                AccentBadge(
                  text = guide.difficulty,
                  accentColor = MaterialTheme.colorScheme.secondary
                )
              }
              FavoriteIconButton(
                isFavorite = isFav,
                onToggle = { onToggleFavorite(guide) },
                testTag = "guide_fav_${guide.id}"
              )
            }

            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = guide.title,
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = guide.summary,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
              ) {
                Icon(
                  imageVector = Icons.Rounded.Schedule,
                  contentDescription = null,
                  tint = accent,
                  modifier = Modifier.size(15.dp)
                )
                Text(
                  text = "${guide.readMinutes} min tactical brief",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }
              Text(
                text = "READ GUIDE →",
                style = MaterialTheme.typography.labelLarge,
                color = accent
              )
            }
          }
        }
      }
    }
  }
}
