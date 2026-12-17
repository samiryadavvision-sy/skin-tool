package com.example.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.OfflineBolt
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.ItemType
import com.example.ui.components.AccentBadge
import com.example.ui.components.NeonCornerDecoration
import com.example.ui.components.NeonGlowCard
import com.example.ui.components.SmartphoneUiPreview
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.LocalEliteColors
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonGold
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonPurple
import com.example.ui.viewmodel.CollectionTab

private data class PromoCategoryCard(
  val id: String,
  val title: String,
  val subtitle: String,
  val description: String,
  val badgeText: String,
  @DrawableRes val imageRes: Int,
  val accentColor: Color,
  val itemType: ItemType,
  val targetTab: CollectionTab? = null,
  val isGuidesRoute: Boolean = false
)

@Composable
fun HomeScreen(
  favoritesCount: Int,
  onOpenSearch: () -> Unit,
  onOpenGuides: () -> Unit,
  onOpenCollectionTab: (CollectionTab) -> Unit,
  modifier: Modifier = Modifier
) {
  val extra = LocalEliteColors.current
  val promoCategories = remember {
    listOf(
      PromoCategoryCard(
        id = "complete_guides",
        title = "Complete Guides",
        subtitle = "8 PRO PLAYBOOKS",
        description = "Beginner to Master tactics, optimal settings, battle strategies & survival fundamentals.",
        badgeText = "GUIDES",
        imageRes = R.drawable.img_cyber_striker_1797497910168,
        accentColor = NeonPurple,
        itemType = ItemType.GUIDE,
        isGuidesRoute = true
      ),
      PromoCategoryCard(
        id = "character_guides",
        title = "Character Guides",
        subtitle = "6 HERO PROFILES",
        description = "Active abilities, passive skills, squad synergies, and combat stats in detail.",
        badgeText = "HEROES",
        imageRes = R.drawable.img_cyber_striker_1797497910168,
        accentColor = NeonCyan,
        itemType = ItemType.CHARACTER,
        targetTab = CollectionTab.CHARACTERS
      ),
      PromoCategoryCard(
        id = "vehicles_collection",
        title = "Vehicles Collection",
        subtitle = "6 VEHICLE CLASSES",
        description = "Sports cars, monster trucks, motorcycles, jeeps, special & premium rides.",
        badgeText = "GARAGE",
        imageRes = R.drawable.img_neon_supercar_1797497911647,
        accentColor = NeonMagenta,
        itemType = ItemType.VEHICLE,
        targetTab = CollectionTab.VEHICLES
      ),
      PromoCategoryCard(
        id = "weapon_details",
        title = "Weapon Details",
        subtitle = "6 ARSENAL TIERS",
        description = "Assault rifles, snipers, shotguns, SMGs, pistols & special energy launchers.",
        badgeText = "ARSENAL",
        imageRes = R.drawable.img_plasma_rifle_1797497911456,
        accentColor = ElectricBlue,
        itemType = ItemType.WEAPON,
        targetTab = CollectionTab.WEAPONS
      ),
      PromoCategoryCard(
        id = "legendary_pets",
        title = "Legendary Pets",
        subtitle = "6 MYTHIC ALLIES",
        description = "Cyber companions with special buffs, aura ranges, and winning hero combos.",
        badgeText = "PETS",
        imageRes = R.drawable.img_cyber_panther_1797497910880,
        accentColor = NeonGold,
        itemType = ItemType.PET,
        targetTab = CollectionTab.PETS
      ),
      PromoCategoryCard(
        id = "emote_actions",
        title = "Emote Actions",
        subtitle = "6 INTERACTIVE EMOTES",
        description = "Victory poses, cyber dances, taunts & squad greetings with live action previews.",
        badgeText = "EMOTES",
        imageRes = R.drawable.img_cyber_striker_1797497910168,
        accentColor = NeonMagenta,
        itemType = ItemType.EMOTE,
        targetTab = CollectionTab.EMOTES
      )
    )
  }

  val keyFeatures = remember {
    listOf(
      "Explore creative character style concepts." to Icons.Rounded.AutoAwesome,
      "Discover gaming guides." to Icons.Rounded.MenuBook,
      "Browse vehicle collections." to Icons.Rounded.DirectionsCar,
      "Learn about weapons." to Icons.Rounded.GpsFixed,
      "Explore legendary pets." to Icons.Rounded.Pets,
      "Trigger interactive emote actions." to Icons.Rounded.Celebration,
      "Enjoy attractive gaming visuals." to Icons.Rounded.Shield
    )
  }

  val carouselState = rememberLazyListState()
  val snapBehavior = rememberSnapFlingBehavior(lazyListState = carouselState)
  val activeIndex by remember {
    derivedStateOf { carouselState.firstVisibleItemIndex }
  }

  Box(
    modifier = modifier
      .fillMaxSize()
      .background(
        Brush.verticalGradient(
          colors = listOf(
            MaterialTheme.colorScheme.background,
            if (extra.isDark) Color(0xFF100A22) else MaterialTheme.colorScheme.background,
            MaterialTheme.colorScheme.background
          )
        )
      ),
    contentAlignment = Alignment.TopCenter
  ) {
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 840.dp),
      contentPadding = PaddingValues(bottom = 28.dp),
      verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
      // Top Gaming Header
      item {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
          ) {
            Surface(
              shape = RoundedCornerShape(14.dp),
              border = BorderStroke(1.5.dp, NeonPurple.copy(alpha = 0.7f)),
              color = Color(0xFF0D081D),
              modifier = Modifier.size(46.dp)
            ) {
              Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground_art_1797497910249),
                contentDescription = stringResource(R.string.app_name),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
              )
            }
            Column {
              Text(
                text = stringResource(R.string.app_name).uppercase(),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
              Text(
                text = stringResource(R.string.app_subtitle),
                style = MaterialTheme.typography.labelSmall,
                color = extra.neonPurple,
                maxLines = 1
              )
            }
          }

          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Surface(
              shape = RoundedCornerShape(50),
              color = NeonEmerald.copy(alpha = 0.14f),
              border = BorderStroke(1.dp, NeonEmerald.copy(alpha = 0.45f))
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
              ) {
                Icon(
                  imageVector = Icons.Rounded.OfflineBolt,
                  contentDescription = null,
                  tint = NeonEmerald,
                  modifier = Modifier.size(14.dp)
                )
                Text(
                  text = "$favoritesCount SAVED",
                  style = MaterialTheme.typography.labelSmall,
                  color = NeonEmerald
                )
              }
            }

            IconButton(
              onClick = onOpenSearch,
              modifier = Modifier.testTag("home_search_button")
            ) {
              Icon(
                imageVector = Icons.Rounded.Search,
                contentDescription = stringResource(R.string.action_search),
                tint = MaterialTheme.colorScheme.onBackground
              )
            }
          }
        }
      }

      // Section Header for Carousel
      item {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text(
              text = "FEATURED CATEGORIES",
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.onBackground
            )
            Text(
              text = "Swipe horizontally to explore all 5 gaming hubs",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        }
      }

      // Horizontal Scrolling Promotional Carousel
      item {
        LazyRow(
          state = carouselState,
          flingBehavior = snapBehavior,
          contentPadding = PaddingValues(horizontal = 20.dp),
          horizontalArrangement = Arrangement.spacedBy(16.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("home_category_carousel")
        ) {
          itemsIndexed(promoCategories, key = { _, item -> item.id }) { index, card ->
            PromotionalCategoryCard(
              card = card,
              onClick = {
                if (card.isGuidesRoute) {
                  onOpenGuides()
                } else {
                  card.targetTab?.let(onOpenCollectionTab)
                }
              },
              modifier = Modifier
                .width(278.dp)
                .height(412.dp)
                .testTag("promo_card_${card.id}")
            )
          }
        }
      }

      // Carousel Dots Indicator
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.Center,
          verticalAlignment = Alignment.CenterVertically
        ) {
          promoCategories.forEachIndexed { index, card ->
            val selected = index == activeIndex
            Box(
              modifier = Modifier
                .padding(horizontal = 4.dp)
                .height(7.dp)
                .width(if (selected) 26.dp else 8.dp)
                .clip(CircleShape)
                .background(
                  if (selected) card.accentColor else MaterialTheme.colorScheme.outlineVariant
                )
            )
          }
        }
      }

      // About This Game Section
      item {
        NeonGlowCard(
          accentColor = extra.neonPurple,
          cornerRadius = 24.dp,
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .testTag("about_this_game_card")
        ) {
          Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
              modifier = Modifier.fillMaxWidth()
            ) {
              Text(
                text = stringResource(R.string.about_this_game_title),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
              )
              AccentBadge(text = "OFFLINE READY", accentColor = NeonCyan)
            }

            Text(
              text = stringResource(R.string.about_this_game_description),
              style = MaterialTheme.typography.bodyLarge,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Box(
              modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
            )

            Text(
              text = stringResource(R.string.key_features_title).uppercase(),
              style = MaterialTheme.typography.titleSmall,
              color = extra.neonPurple
            )

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              keyFeatures.forEach { (featureText, icon) ->
                KeyFeatureRow(text = featureText, icon = icon, accentColor = extra.electricBlue)
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun PromotionalCategoryCard(
  card: PromoCategoryCard,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  NeonGlowCard(
    accentColor = card.accentColor,
    cornerRadius = 26.dp,
    onClick = onClick,
    modifier = modifier
  ) {
    Box(modifier = Modifier.fillMaxSize()) {
      // Visual Showcase Section (Top ~60% of the vertical promotional card)
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(242.dp)
          .padding(12.dp)
          .clip(RoundedCornerShape(18.dp))
          .background(Color(0xFF0A0716))
      ) {
        Image(
          painter = painterResource(id = card.imageRes),
          contentDescription = card.title,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize()
        )
        Box(
          modifier = Modifier
            .fillMaxSize()
            .background(
              Brush.verticalGradient(
                colors = listOf(
                  card.accentColor.copy(alpha = 0.16f),
                  Color.Transparent,
                  Color(0xD90A0716)
                )
              )
            )
        )

        // Neon Purple Decorative Corner Brackets
        NeonCornerDecoration(
          accentColor = card.accentColor,
          modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
        )

        // Top-Left Category Tag
        AccentBadge(
          text = card.badgeText,
          accentColor = card.accentColor,
          modifier = Modifier
            .align(Alignment.TopStart)
            .padding(10.dp)
        )

        // Smartphone UI Preview tucked cleanly inside card corner
        SmartphoneUiPreview(
          title = card.title,
          accentColor = card.accentColor,
          itemType = card.itemType,
          modifier = Modifier
            .align(Alignment.BottomEnd)
            .padding(10.dp)
            .width(96.dp)
            .height(114.dp)
        )
      }

      // Bottom Content Section
      Column(
        modifier = Modifier
          .align(Alignment.BottomStart)
          .fillMaxWidth()
          .padding(start = 18.dp, end = 18.dp, bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        Text(
          text = card.subtitle,
          style = MaterialTheme.typography.labelSmall,
          color = card.accentColor
        )
        Text(
          text = card.title,
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onBackground,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
        Text(
          text = card.description,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(4.dp))
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = card.accentColor.copy(alpha = 0.2f),
          border = BorderStroke(1.dp, card.accentColor.copy(alpha = 0.7f)),
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = stringResource(R.string.action_explore).uppercase(),
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.onBackground
            )
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
              contentDescription = null,
              tint = card.accentColor,
              modifier = Modifier.size(18.dp)
            )
          }
        }
      }
    }
  }
}

@Composable
private fun KeyFeatureRow(
  text: String,
  icon: ImageVector,
  accentColor: Color
) {
  Row(
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(10.dp),
    modifier = Modifier.fillMaxWidth()
  ) {
    Surface(
      shape = CircleShape,
      color = accentColor.copy(alpha = 0.14f),
      modifier = Modifier.size(30.dp)
    ) {
      Box(contentAlignment = Alignment.Center) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = accentColor,
          modifier = Modifier.size(16.dp)
        )
      }
    }
    Text(
      text = text,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onBackground,
      modifier = Modifier.weight(1f)
    )
    Icon(
      imageVector = Icons.Rounded.CheckCircle,
      contentDescription = null,
      tint = NeonEmerald,
      modifier = Modifier.size(16.dp)
    )
  }
}
