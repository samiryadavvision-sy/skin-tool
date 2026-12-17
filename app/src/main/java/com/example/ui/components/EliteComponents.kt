package com.example.ui.components

import android.content.Context
import android.content.Intent
import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.ItemType
import com.example.ui.theme.LocalEliteColors
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.resolveAccentColor

fun shareContent(context: Context, title: String, body: String) {
  val sendIntent = Intent(Intent.ACTION_SEND).apply {
    type = "text/plain"
    putExtra(Intent.EXTRA_SUBJECT, title)
    putExtra(Intent.EXTRA_TEXT, "$title\n\n$body\n\nShared from Elite Skin Tool")
  }
  context.startActivity(Intent.createChooser(sendIntent, "Share via"))
}

@Composable
fun NeonGlowCard(
  modifier: Modifier = Modifier,
  accentColor: Color = LocalEliteColors.current.neonPurple,
  cornerRadius: Dp = 22.dp,
  onClick: (() -> Unit)? = null,
  content: @Composable ColumnScope.() -> Unit
) {
  val extra = LocalEliteColors.current
  val shape = RoundedCornerShape(cornerRadius)
  val borderBrush = Brush.linearGradient(
    colors = listOf(
      accentColor.copy(alpha = 0.85f),
      extra.electricBlue.copy(alpha = 0.55f),
      accentColor.copy(alpha = 0.35f)
    )
  )
  val bgBrush = Brush.verticalGradient(
    colors = listOf(
      extra.cardGradientStart,
      extra.cardGradientEnd
    )
  )

  Surface(
    modifier = modifier
      .clip(shape)
      .background(bgBrush, shape)
      .border(1.2.dp, borderBrush, shape)
      .then(
        if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
      ),
    shape = shape,
    color = Color.Transparent,
    tonalElevation = 4.dp
  ) {
    Column(content = content)
  }
}

@Composable
fun AccentBadge(
  text: String,
  accentColor: Color,
  modifier: Modifier = Modifier,
  icon: ImageVector? = null
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(50),
    color = accentColor.copy(alpha = 0.16f),
    border = BorderStroke(1.dp, accentColor.copy(alpha = 0.55f))
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
      if (icon != null) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = accentColor,
          modifier = Modifier.size(13.dp)
        )
      }
      Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.labelSmall,
        color = accentColor,
        fontWeight = FontWeight.Bold,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
    }
  }
}

@Composable
fun FavoriteIconButton(
  isFavorite: Boolean,
  onToggle: () -> Unit,
  modifier: Modifier = Modifier,
  testTag: String = "favorite_button"
) {
  val tint by animateColorAsState(
    targetValue = if (isFavorite) Color(0xFFFF4D8D) else MaterialTheme.colorScheme.onSurfaceVariant,
    animationSpec = tween(220),
    label = "favorite_tint"
  )
  val scale by animateFloatAsState(
    targetValue = if (isFavorite) 1.15f else 1f,
    animationSpec = spring(dampingRatio = 0.5f, stiffness = 400f),
    label = "favorite_scale"
  )

  IconButton(
    onClick = onToggle,
    modifier = modifier.testTag(testTag)
  ) {
    Icon(
      imageVector = if (isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
      contentDescription = stringResource(R.string.action_favorite),
      tint = tint,
      modifier = Modifier
        .size(22.dp)
        .scale(scale)
    )
  }
}

@Composable
fun ShareIconButton(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  testTag: String = "share_button"
) {
  IconButton(
    onClick = onClick,
    modifier = modifier.testTag(testTag)
  ) {
    Icon(
      imageVector = Icons.Rounded.Share,
      contentDescription = stringResource(R.string.action_share),
      tint = MaterialTheme.colorScheme.onSurfaceVariant,
      modifier = Modifier.size(20.dp)
    )
  }
}

@Composable
fun DetailTopBar(
  title: String,
  isFavorite: Boolean,
  onBack: () -> Unit,
  onToggleFavorite: () -> Unit,
  onShare: () -> Unit
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 8.dp, vertical = 8.dp),
    verticalAlignment = Alignment.CenterVertically
  ) {
    IconButton(
      onClick = onBack,
      modifier = Modifier.testTag("detail_back_button")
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
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier
        .weight(1f)
        .padding(horizontal = 8.dp)
    )
    FavoriteIconButton(
      isFavorite = isFavorite,
      onToggle = onToggleFavorite,
      testTag = "detail_favorite_button"
    )
    ShareIconButton(
      onClick = onShare,
      testTag = "detail_share_button"
    )
  }
}

@Composable
fun StatProgressBar(
  label: String,
  value: Int,
  accentColor: Color,
  animate: Boolean = true,
  modifier: Modifier = Modifier
) {
  var triggered by remember { mutableStateOf(!animate) }
  LaunchedEffect(value, animate) {
    triggered = true
  }
  val progress by animateFloatAsState(
    targetValue = if (triggered) (value.coerceIn(0, 100) / 100f) else 0f,
    animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing),
    label = "stat_progress_$label"
  )

  Column(modifier = modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
      Text(
        text = "$value/100",
        style = MaterialTheme.typography.labelLarge,
        color = accentColor
      )
    }
    Spacer(modifier = Modifier.height(5.dp))
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(8.dp)
        .clip(RoundedCornerShape(50))
        .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f))
    ) {
      Box(
        modifier = Modifier
          .fillMaxWidth(progress)
          .height(8.dp)
          .clip(RoundedCornerShape(50))
          .background(
            Brush.horizontalGradient(
              listOf(
                accentColor.copy(alpha = 0.75f),
                accentColor,
                LocalEliteColors.current.electricBlue
              )
            )
          )
      )
    }
  }
}

@Composable
fun CategoryFilterRow(
  categories: List<String>,
  selectedCategory: String,
  onSelect: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  LazyRow(
    modifier = modifier.fillMaxWidth(),
    contentPadding = PaddingValues(horizontal = 16.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp)
  ) {
    items(categories) { category ->
      val selected = category == selectedCategory
      FilterChip(
        selected = selected,
        onClick = { onSelect(category) },
        label = {
          Text(
            text = category,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
          )
        },
        colors = FilterChipDefaults.filterChipColors(
          selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f),
          selectedLabelColor = MaterialTheme.colorScheme.onBackground,
          containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
          labelColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        border = FilterChipDefaults.filterChipBorder(
          enabled = true,
          selected = selected,
          selectedBorderColor = MaterialTheme.colorScheme.primary,
          borderColor = MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier.testTag("filter_chip_${category.lowercase().replace(" ", "_")}")
      )
    }
  }
}

@Composable
fun EliteArtworkBox(
  itemType: ItemType,
  accentColorKey: String,
  visualVariant: Int,
  contentDescription: String,
  modifier: Modifier = Modifier
) {
  val accentColor = resolveAccentColor(accentColorKey)
  @DrawableRes val resId = when (itemType) {
    ItemType.CHARACTER -> R.drawable.img_cyber_striker_1797497910168
    ItemType.VEHICLE -> R.drawable.img_neon_supercar_1797497911647
    ItemType.WEAPON -> R.drawable.img_plasma_rifle_1797497911456
    ItemType.PET -> R.drawable.img_cyber_panther_1797497910880
    ItemType.GUIDE -> R.drawable.img_cyber_striker_1797497910168
    ItemType.EMOTE -> R.drawable.img_cyber_striker_1797497910168
  }

  val hueShiftMatrix = remember(visualVariant) {
    val matrix = ColorMatrix()
    val angle = (visualVariant % 6) * 18f
    matrix.setToRotateRed(angle)
    matrix
  }

  val emblemIcon = when (itemType) {
    ItemType.GUIDE -> Icons.Rounded.MenuBook
    ItemType.CHARACTER -> Icons.Rounded.Shield
    ItemType.VEHICLE -> Icons.Rounded.DirectionsCar
    ItemType.WEAPON -> Icons.Rounded.GpsFixed
    ItemType.PET -> Icons.Rounded.Pets
    ItemType.EMOTE -> Icons.Rounded.Celebration
  }

  Box(
    modifier = modifier
      .clip(RoundedCornerShape(16.dp))
      .background(
        Brush.radialGradient(
          colors = listOf(
            accentColor.copy(alpha = 0.28f),
            Color(0xFF0A0716)
          )
        )
      )
  ) {
    Image(
      painter = painterResource(id = resId),
      contentDescription = contentDescription,
      contentScale = ContentScale.Crop,
      colorFilter = if (visualVariant > 0) ColorFilter.colorMatrix(hueShiftMatrix) else null,
      modifier = Modifier.fillMaxSize()
    )
    // Subtle neon vignette + corner HUD reticle
    Box(
      modifier = Modifier
        .fillMaxSize()
        .background(
          Brush.verticalGradient(
            colors = listOf(
              Color.Transparent,
              accentColor.copy(alpha = 0.14f),
              Color(0xCC090612)
            )
          )
        )
    )
    Surface(
      modifier = Modifier
        .align(Alignment.TopEnd)
        .padding(8.dp),
      shape = CircleShape,
      color = Color(0xAA090612),
      border = BorderStroke(1.dp, accentColor.copy(alpha = 0.7f))
    ) {
      Icon(
        imageVector = emblemIcon,
        contentDescription = null,
        tint = accentColor,
        modifier = Modifier
          .padding(6.dp)
          .size(14.dp)
      )
    }
  }
}

@Composable
fun SmartphoneUiPreview(
  title: String,
  accentColor: Color,
  itemType: ItemType,
  modifier: Modifier = Modifier
) {
  val frameShape = RoundedCornerShape(16.dp)
  Surface(
    modifier = modifier
      .border(1.5.dp, accentColor.copy(alpha = 0.8f), frameShape),
    shape = frameShape,
    color = Color(0xFF090714)
  ) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(8.dp),
      verticalArrangement = Arrangement.SpaceBetween
    ) {
      // Top mini notch & status bar
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Box(
          modifier = Modifier
            .width(22.dp)
            .height(4.dp)
            .clip(RoundedCornerShape(50))
            .background(accentColor.copy(alpha = 0.7f))
        )
        Box(
          modifier = Modifier
            .size(6.dp)
            .clip(CircleShape)
            .background(LocalEliteColors.current.electricBlue)
        )
      }

      // Mini HUD card inside smartphone preview
      Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
          text = title.uppercase(),
          style = MaterialTheme.typography.labelSmall,
          color = accentColor,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
          repeat(3) { idx ->
            Box(
              modifier = Modifier
                .weight(1f)
                .height(4.dp)
                .clip(RoundedCornerShape(50))
                .background(
                  if (idx < 2) accentColor else accentColor.copy(alpha = 0.25f)
                )
            )
          }
        }
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = when (itemType) {
              ItemType.GUIDE -> "8 GUIDES"
              ItemType.CHARACTER -> "6 HEROES"
              ItemType.VEHICLE -> "6 RIDES"
              ItemType.WEAPON -> "6 ARMS"
              ItemType.PET -> "6 PETS"
              ItemType.EMOTE -> "6 EMOTES"
            },
            style = MaterialTheme.typography.labelSmall,
            color = Color(0xFFE2E8F0)
          )
          Icon(
            imageVector = Icons.Rounded.Bolt,
            contentDescription = null,
            tint = LocalEliteColors.current.electricBlue,
            modifier = Modifier.size(12.dp)
          )
        }
      }
    }
  }
}

@Composable
fun EliteLoadingView(modifier: Modifier = Modifier) {
  val infiniteTransition = rememberInfiniteTransition(label = "loader_pulse")
  val pulse by infiniteTransition.animateFloat(
    initialValue = 0.75f,
    targetValue = 1.15f,
    animationSpec = infiniteRepeatable(
      animation = tween(900, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Reverse
    ),
    label = "pulse_scale"
  )
  val sweep by infiniteTransition.animateFloat(
    initialValue = 0f,
    targetValue = 360f,
    animationSpec = infiniteRepeatable(
      animation = tween(1600, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "sweep_angle"
  )

  Box(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.Center
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
      Box(
        modifier = Modifier.size(96.dp),
        contentAlignment = Alignment.Center
      ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
          drawArc(
            brush = Brush.sweepGradient(listOf(NeonPurple, Color(0xFF38BDF8), Color.Transparent)),
            startAngle = sweep,
            sweepAngle = 240f,
            useCenter = false,
            style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
          )
        }
        Image(
          painter = painterResource(id = R.drawable.ic_launcher_foreground_art_1797497910249),
          contentDescription = stringResource(R.string.app_name),
          modifier = Modifier
            .size(56.dp)
            .scale(pulse)
            .clip(CircleShape),
          contentScale = ContentScale.Crop
        )
      }
      Text(
        text = "INITIALIZING ELITE ARSENAL…",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary
      )
    }
  }
}

@Composable
fun NeonCornerDecoration(
  accentColor: Color,
  modifier: Modifier = Modifier
) {
  Canvas(modifier = modifier) {
    val lineLen = size.minDimension * 0.22f
    val strokeW = 2.dp.toPx()
    // Top-left bracket
    drawLine(accentColor, Offset(0f, 0f), Offset(lineLen, 0f), strokeWidth = strokeW)
    drawLine(accentColor, Offset(0f, 0f), Offset(0f, lineLen), strokeWidth = strokeW)
    // Bottom-right bracket
    drawLine(
      accentColor,
      Offset(size.width, size.height),
      Offset(size.width - lineLen, size.height),
      strokeWidth = strokeW
    )
    drawLine(
      accentColor,
      Offset(size.width, size.height),
      Offset(size.width, size.height - lineLen),
      strokeWidth = strokeW
    )
  }
}

@Composable
fun EmoteStagePreview(
  accentColor: Color,
  visualVariant: Int,
  isPlaying: Boolean,
  modifier: Modifier = Modifier
) {
  val infiniteTransition = rememberInfiniteTransition(label = "emote_stage")
  val orbitAngle by infiniteTransition.animateFloat(
    initialValue = 0f,
    targetValue = 360f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = if (isPlaying) 1400 else 5000, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "emote_orbit"
  )
  val pulseScale by infiniteTransition.animateFloat(
    initialValue = 0.94f,
    targetValue = if (isPlaying) 1.14f else 1.0f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = if (isPlaying) 420 else 1500, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Reverse
    ),
    label = "emote_pulse"
  )

  Box(
    modifier = modifier
      .clip(RoundedCornerShape(18.dp))
      .background(
        Brush.radialGradient(
          colors = listOf(
            accentColor.copy(alpha = if (isPlaying) 0.45f else 0.22f),
            Color(0xFF090612)
          )
        )
      ),
    contentAlignment = Alignment.Center
  ) {
    EliteArtworkBox(
      itemType = ItemType.EMOTE,
      accentColorKey = when (visualVariant % 6) {
        1 -> "cyan"
        2 -> "magenta"
        3 -> "blue"
        4 -> "emerald"
        5 -> "gold"
        else -> "purple"
      },
      visualVariant = visualVariant,
      contentDescription = "Emote action stage",
      modifier = Modifier
        .fillMaxSize()
        .scale(if (isPlaying) pulseScale * 0.96f else 1f)
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
      val radius = size.minDimension * (if (isPlaying) 0.36f else 0.28f)
      drawCircle(
        color = accentColor.copy(alpha = if (isPlaying) 0.55f else 0.22f),
        radius = radius * pulseScale,
        style = Stroke(width = if (isPlaying) 3.dp.toPx() else 1.5.dp.toPx())
      )
      if (isPlaying) {
        drawArc(
          brush = Brush.sweepGradient(listOf(accentColor, Color(0xFF22D3EE), Color.Transparent)),
          startAngle = orbitAngle,
          sweepAngle = 210f,
          useCenter = false,
          topLeft = Offset(center.x - radius * 1.15f, center.y - radius * 1.15f),
          size = androidx.compose.ui.geometry.Size(radius * 2.3f, radius * 2.3f),
          style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
        )
      }
    }

    if (isPlaying) {
      AccentBadge(
        text = "ACTION LIVE",
        accentColor = accentColor,
        icon = Icons.Rounded.Celebration,
        modifier = Modifier
          .align(Alignment.TopStart)
          .padding(10.dp)
      )
    }
  }
}

