package com.example.ui.components

import android.content.Context
import android.content.Intent
import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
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
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameMillis
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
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
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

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

@DrawableRes
fun resolveItemDrawable(itemType: ItemType, itemId: String): Int {
  return when (itemType) {
    ItemType.CHARACTER -> when (itemId) {
      "vortex_prime" -> R.drawable.img_hero_vortex_1797505678059
      "nyx_shadow" -> R.drawable.img_hero_nyx_1797505677367
      "aegis_titan" -> R.drawable.img_hero_aegis_1797505678021
      "nova_spark" -> R.drawable.img_hero_nova_1797505679587
      "kuro_ronin" -> R.drawable.img_hero_kuro_1797505678458
      "zephyr_pulse" -> R.drawable.img_hero_zephyr_1797505679721
      "valkyrie_flare" -> R.drawable.img_hero_valkyrie_1797584550240
      "chronos_warden" -> R.drawable.img_hero_chronos_1797584551426
      "blaze_reaper" -> R.drawable.img_hero_blaze_1797584548601
      "echo_specter" -> R.drawable.img_hero_echo_1797584552364
      else -> R.drawable.img_hero_vortex_1797505678059
    }
    ItemType.VEHICLE -> when (itemId) {
      "phantom_gtx" -> R.drawable.img_ride_phantom_1797505697382
      "titan_crusher" -> R.drawable.img_ride_titan_1797505699297
      "volt_viper_r1" -> R.drawable.img_ride_viper_1797505697965
      "nomad_ridge" -> R.drawable.img_ride_nomad_1797505701225
      "spectre_hover" -> R.drawable.img_ride_spectre_1797505699888
      "aether_hyper" -> R.drawable.img_ride_aether_1797505697887
      "eclipse_gt_rs" -> R.drawable.img_ride_eclipse_1797584552866
      "ravager_moto_x" -> R.drawable.img_ride_ravager_1797584552133
      "dune_crawler_v8" -> R.drawable.img_ride_dune_1797584552601
      "obsidian_monolith" -> R.drawable.img_ride_monolith_1797584554004
      else -> R.drawable.img_ride_phantom_1797505697382
    }
    ItemType.WEAPON -> when (itemId) {
      "nebula_ar9" -> R.drawable.img_arm_nebula_1797505714843
      "voidrail_s50" -> R.drawable.img_arm_voidrail_1797505719316
      "hellfire_sg12" -> R.drawable.img_arm_hellfire_1797505719254
      "viper_smgx" -> R.drawable.img_arm_viper_1797505717916
      "pulse_p7" -> R.drawable.img_arm_pulse_1797505718948
      "arccannon_nova" -> R.drawable.img_arm_arccannon_1797505716462
      "solar_scar_v2" -> R.drawable.img_arm_solar_1797584571237
      "frostbite_awm" -> R.drawable.img_arm_frostbite_1797584569920
      "phantom_vector_9" -> R.drawable.img_arm_vector_1797584575452
      "kryo_revolver_x" -> R.drawable.img_arm_kryo_1797584573863
      else -> R.drawable.img_arm_nebula_1797505714843
    }
    ItemType.PET -> when (itemId) {
      "volt_panther" -> R.drawable.img_ally_panther_1797505733455
      "aether_fox" -> R.drawable.img_ally_fox_1797505736092
      "cryo_owl" -> R.drawable.img_ally_owl_1797505736149
      "pyro_drake" -> R.drawable.img_ally_drake_1797505734399
      "mecha_hound" -> R.drawable.img_ally_hound_1797505744325
      "nebula_lynx" -> R.drawable.img_ally_lynx_1797505735867
      "bamboo_panda_x" -> R.drawable.img_ally_panda_1797584573739
      "astro_corgi" -> R.drawable.img_ally_corgi_1797584576895
      "venom_viper_bot" -> R.drawable.img_ally_cobra_1797584570649
      "storm_griffin" -> R.drawable.img_ally_falcon_1797584576105
      else -> R.drawable.img_ally_panther_1797505733455
    }
    ItemType.EMOTE -> when (itemId) {
      "cyber_crown_salute" -> R.drawable.img_action_salute_1797505760915
      "neon_moonwalk" -> R.drawable.img_action_moonwalk_1797505757774
      "phantom_mic_drop" -> R.drawable.img_action_micdrop_1797505761308
      "apex_victory_flip" -> R.drawable.img_action_flip_1797505762298
      "holo_heart_wave" -> R.drawable.img_action_wave_1797505762573
      "volt_power_pose" -> R.drawable.img_action_volt_1797505762995
      "cyber_dj_spin" -> R.drawable.img_action_djspin_1797584597586
      "throne_boss_sit" -> R.drawable.img_action_throne_1797584594341
      "laser_finger_gun" -> R.drawable.img_action_fingergun_1797584595920
      "squad_fist_bump" -> R.drawable.img_action_fistbump_1797584595930
      else -> R.drawable.img_action_salute_1797505760915
    }
    ItemType.GUIDE -> R.drawable.img_hero_kuro_1797505678458
  }
}

@Composable
fun EliteArtworkBox(
  itemType: ItemType,
  itemId: String = "",
  accentColorKey: String,
  visualVariant: Int = 0,
  contentDescription: String,
  showEmblem: Boolean = true,
  modifier: Modifier = Modifier
) {
  val accentColor = resolveAccentColor(accentColorKey)
  @DrawableRes val resId = resolveItemDrawable(itemType, itemId)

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
      modifier = Modifier
        .fillMaxSize()
        .scale(if (itemType == ItemType.EMOTE) 1.12f else 1f)
    )
    Box(
      modifier = Modifier
        .fillMaxSize()
        .background(
          Brush.verticalGradient(
            colors = listOf(
              Color.Transparent,
              accentColor.copy(alpha = 0.12f),
              Color(0xBF090612)
            )
          )
        )
    )
    if (showEmblem) {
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
              ItemType.CHARACTER -> "10 HEROES"
              ItemType.VEHICLE -> "10 RIDES"
              ItemType.WEAPON -> "10 ARMS"
              ItemType.PET -> "10 PETS"
              ItemType.EMOTE -> "10 EMOTES"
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
          painter = painterResource(id = R.drawable.img_user_game_icon),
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
  itemId: String,
  accentColorKey: String,
  accentColor: Color,
  visualVariant: Int,
  isPlaying: Boolean,
  durationSec: Float = 2.6f,
  loop: Boolean = false,
  onPlaybackFinished: (() -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  val playbackProgress = remember(itemId) { mutableFloatStateOf(0f) }

  LaunchedEffect(isPlaying, loop, itemId, durationSec) {
    if (!isPlaying) {
      playbackProgress.floatValue = 0f
      return@LaunchedEffect
    }
    val durationMs = (durationSec * 1000f).toLong().coerceAtLeast(2400L)
    do {
      val startMs = withFrameMillis { it }
      var elapsed = 0L
      while (elapsed < durationMs) {
        val nowMs = withFrameMillis { it }
        elapsed = (nowMs - startMs).coerceAtLeast(0L)
        playbackProgress.floatValue = (elapsed.toFloat() / durationMs.toFloat()).coerceIn(0f, 1f)
      }
      playbackProgress.floatValue = 1f
    } while (loop)
    onPlaybackFinished?.invoke()
  }

  val pi = PI.toFloat()

  Box(
    modifier = modifier
      .clip(RoundedCornerShape(18.dp))
      .background(
        Brush.radialGradient(
          colors = listOf(
            accentColor.copy(alpha = if (isPlaying) 0.56f else 0.24f),
            Color(0xFF140C28),
            Color(0xFF07050F)
          )
        )
      ),
    contentAlignment = Alignment.Center
  ) {
    // Stage spotlight glow behind artwork during motion
    Canvas(modifier = Modifier.fillMaxSize()) {
      if (!isPlaying) return@Canvas
      val t = playbackProgress.floatValue
      val pulse = 0.55f + 0.25f * sin(t * 4f * pi)
      drawCircle(
        brush = Brush.radialGradient(
          colors = listOf(
            accentColor.copy(alpha = pulse),
            accentColor.copy(alpha = 0.16f),
            Color.Transparent
          ),
          center = center,
          radius = size.minDimension * 0.65f
        ),
        radius = size.minDimension * 0.65f,
        center = center
      )
    }

    EliteArtworkBox(
      itemType = ItemType.EMOTE,
      itemId = itemId,
      accentColorKey = accentColorKey,
      visualVariant = visualVariant,
      contentDescription = "Emote action stage",
      showEmblem = false,
      modifier = Modifier
        .fillMaxSize()
        .graphicsLayer {
          if (!isPlaying) return@graphicsLayer
          val t = playbackProgress.floatValue
          var offsetXFraction = 0f
          var offsetYFraction = 0f
          var rotY = 0f
          var rotZ = 0f
          var scaleVal = 1f

          when (visualVariant % 10) {
            // 0: Cyber Crown Salute - heroic rise, 3D turn & crisp salute snap
            0 -> {
              val rise = sin((t.coerceIn(0f, 0.45f) / 0.45f) * pi)
              val snap = if (t in 0.35f..0.85f) sin(((t - 0.35f) / 0.50f) * pi) else 0f
              offsetYFraction = -0.10f * rise - 0.05f * snap
              rotY = 18f * sin(t * 2f * pi)
              rotZ = -11f * snap
              scaleVal = 1.04f + 0.16f * snap
            }
            // 1: Neon Moonwalk - rhythmic side-to-side zero-gravity glide
            1 -> {
              val wave = sin(t * 4f * pi)
              val step = abs(cos(t * 4f * pi))
              offsetXFraction = 0.22f * wave
              offsetYFraction = -0.07f * step
              rotY = 22f * wave
              rotZ = 7f * cos(t * 4f * pi)
              scaleVal = 1.02f + 0.06f * step
            }
            // 2: Phantom Mic Drop - wind-up lift, fast slam drop & sonic shake
            2 -> {
              when {
                t < 0.38f -> {
                  val p = t / 0.38f
                  offsetYFraction = -0.14f * p
                  rotZ = -7f * p
                  scaleVal = 1.0f + 0.12f * p
                }
                t < 0.50f -> {
                  val p = (t - 0.38f) / 0.12f
                  offsetYFraction = -0.14f + 0.24f * p
                  rotZ = 5f * p
                  scaleVal = 1.12f - 0.08f * p
                }
                else -> {
                  val decay = 1f - ((t - 0.50f) / 0.50f)
                  offsetXFraction = sin(t * 58f) * 0.08f * decay
                  offsetYFraction = 0.08f * decay
                  rotZ = sin(t * 44f) * 6f * decay
                  scaleVal = 1.04f + 0.10f * decay
                }
              }
            }
            // 3: Apex Victory Flip - full 360-degree mid-air spin + landing bounce
            3 -> {
              if (t < 0.68f) {
                val p = t / 0.68f
                val arc = sin(p * pi)
                offsetYFraction = -0.18f * arc
                rotZ = p * 360f
                rotY = 18f * arc
                scaleVal = 1.0f - 0.18f * arc
              } else {
                val p = (t - 0.68f) / 0.32f
                val bounce = sin(p * pi)
                offsetYFraction = 0.06f * bounce
                scaleVal = 1.06f + 0.12f * bounce
              }
            }
            // 4: Holo Heart Wave - upbeat rhythmic wave dance & cheerful hop
            4 -> {
              val sway = sin(t * 6f * pi)
              val hop = abs(sway)
              rotZ = 14f * sway
              rotY = 16f * sway
              offsetYFraction = -0.10f * hop
              scaleVal = 1.04f + 0.08f * hop
            }
            // 5: Volt Power Pose - electric charge vibration & overcharge surge
            5 -> {
              if (t < 0.38f) {
                val p = t / 0.38f
                offsetXFraction = sin(t * 70f) * 0.05f * p
                scaleVal = 1.0f - 0.06f * p
              } else {
                val p = (t - 0.38f) / 0.62f
                val pulse = sin(p * 3f * pi)
                scaleVal = 1.16f + 0.06f * abs(pulse)
                offsetYFraction = -0.06f
                rotZ = 4f * sin(p * 4f * pi)
                rotY = 12f * sin(p * 2f * pi)
              }
            }
            // 6: Cyber DJ Spin - bass-drop turntable bounce & scratch sway
            6 -> {
              val beat = abs(sin(t * 8f * pi))
              val scratch = sin(t * 6f * pi)
              offsetXFraction = 0.07f * scratch
              offsetYFraction = -0.08f * beat
              rotZ = 9f * scratch
              rotY = 18f * cos(t * 4f * pi)
              scaleVal = 1.04f + 0.10f * beat
            }
            // 7: Throne Boss Sit - regal hover float & slow 3D tilt
            7 -> {
              val hover = sin(t * 2f * pi)
              offsetYFraction = -0.12f * (0.5f + 0.5f * hover)
              rotY = 14f * sin(t * 2f * pi)
              rotZ = 3f * cos(t * 2f * pi)
              scaleVal = 1.06f + 0.06f * abs(hover)
            }
            // 8: Laser Finger Gun - snappy twin zap recoil & lean
            8 -> {
              val snap = abs(sin(t * 6f * pi))
              val side = sin(t * 3f * pi)
              offsetXFraction = 0.08f * side
              offsetYFraction = -0.04f * snap
              rotZ = -10f * side
              scaleVal = 1.05f + 0.12f * snap
            }
            // 9: Squad Fist Bump - forward punch lunge + shockwave rebound
            else -> {
              val punch = sin(t * 2f * pi)
              val impact = if (t in 0.25f..0.75f) sin(((t - 0.25f) / 0.50f) * pi) else 0f
              offsetYFraction = -0.05f * impact
              rotZ = -6f * punch
              scaleVal = 1.02f + 0.20f * impact
            }
          }

          translationX = size.width * offsetXFraction
          translationY = size.height * offsetYFraction
          rotationY = rotY
          rotationZ = rotZ
          scaleX = scaleVal
          scaleY = scaleVal
          cameraDistance = 12f * density
        }
    )

    // Foreground Kinetic FX Overlay (Shockwaves, Lightning, Sparks, Crown, Equalizer)
    Canvas(modifier = Modifier.fillMaxSize()) {
      if (!isPlaying) return@Canvas
      val t = playbackProgress.floatValue

      val minDim = size.minDimension
      val maxRadius = minDim * 0.50f

      // Expanding rhythmic shockwave rings
      val ringPhase1 = (t * 2.2f) % 1f
      val ringPhase2 = (t * 2.2f + 0.5f) % 1f
      drawCircle(
        color = accentColor.copy(alpha = (1f - ringPhase1) * 0.78f),
        radius = minDim * 0.16f + maxRadius * ringPhase1,
        style = Stroke(width = 3.dp.toPx())
      )
      drawCircle(
        color = Color(0xFF22D3EE).copy(alpha = (1f - ringPhase2) * 0.55f),
        radius = minDim * 0.14f + maxRadius * ringPhase2,
        style = Stroke(width = 2.dp.toPx())
      )

      // Sweeping orbital arc
      val orbitDeg = t * 720f
      drawArc(
        brush = Brush.sweepGradient(listOf(accentColor, Color(0xFF22D3EE), Color.Transparent)),
        startAngle = orbitDeg,
        sweepAngle = 210f,
        useCenter = false,
        topLeft = Offset(center.x - minDim * 0.37f, center.y - minDim * 0.37f),
        size = androidx.compose.ui.geometry.Size(minDim * 0.74f, minDim * 0.74f),
        style = Stroke(width = 3.5.dp.toPx(), cap = StrokeCap.Round)
      )

      // Emote-specific signature Canvas FX
      when (visualVariant % 10) {
        // Crown silhouette above top-center for Cyber Crown Salute & Throne Boss Sit
        0, 7 -> {
          val crownY = size.height * (0.20f - 0.05f * sin(t * 4f * pi))
          val cw = minDim * 0.26f
          val ch = minDim * 0.14f
          val cx = center.x
          val crownPath = Path().apply {
            moveTo(cx - cw * 0.5f, crownY + ch * 0.5f)
            lineTo(cx - cw * 0.5f, crownY - ch * 0.2f)
            lineTo(cx - cw * 0.22f, crownY + ch * 0.15f)
            lineTo(cx, crownY - ch * 0.55f)
            lineTo(cx + cw * 0.22f, crownY + ch * 0.15f)
            lineTo(cx + cw * 0.5f, crownY - ch * 0.2f)
            lineTo(cx + cw * 0.5f, crownY + ch * 0.5f)
            close()
          }
          drawPath(
            path = crownPath,
            color = accentColor.copy(alpha = 0.9f),
            style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
          )
        }
        // Lightning bolts for Volt Power Pose
        5 -> {
          val flashAlpha = 0.45f + 0.55f * abs(sin(t * 16f * pi))
          val bolt1 = Path().apply {
            moveTo(size.width * 0.16f, size.height * 0.16f)
            lineTo(size.width * 0.28f, size.height * 0.42f)
            lineTo(size.width * 0.20f, size.height * 0.46f)
            lineTo(size.width * 0.30f, size.height * 0.74f)
          }
          val bolt2 = Path().apply {
            moveTo(size.width * 0.84f, size.height * 0.16f)
            lineTo(size.width * 0.72f, size.height * 0.42f)
            lineTo(size.width * 0.80f, size.height * 0.46f)
            lineTo(size.width * 0.70f, size.height * 0.74f)
          }
          drawPath(bolt1, accentColor.copy(alpha = flashAlpha), style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
          drawPath(bolt2, Color(0xFF22D3EE).copy(alpha = flashAlpha), style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
        }
        // Floating glowing energy sparks for all other emotes
        else -> {
          repeat(7) { idx ->
            val p = (t * 1.8f + idx * 0.14f) % 1f
            val x = size.width * (0.14f + ((idx * 17) % 72) / 100f)
            val y = size.height * (0.86f - p * 0.68f)
            drawCircle(
              color = (if (idx % 2 == 0) accentColor else Color(0xFF22D3EE)).copy(alpha = (1f - p) * 0.9f),
              radius = (3.5f + (idx % 3) * 1.5f).dp.toPx() * (1f - p * 0.35f),
              center = Offset(x, y)
            )
          }
        }
      }

      // Bottom audio-reactive rhythm equalizer bars
      val barCount = 9
      val barWidth = 4.dp.toPx()
      val spacing = 6.dp.toPx()
      val totalWidth = barCount * barWidth + (barCount - 1) * spacing
      val startX = center.x - totalWidth / 2f
      val baseY = size.height - 14.dp.toPx()
      for (i in 0 until barCount) {
        val barAmp = 0.35f + 0.65f * abs(sin(t * 12f * pi + i * 0.85f))
        val barHeight = 16.dp.toPx() * barAmp
        drawLine(
          color = accentColor.copy(alpha = 0.95f),
          start = Offset(startX + i * (barWidth + spacing), baseY),
          end = Offset(startX + i * (barWidth + spacing), baseY - barHeight),
          strokeWidth = barWidth,
          cap = StrokeCap.Round
        )
      }
    }

    if (isPlaying) {
      EmotePlaybackHud(
        progressState = playbackProgress,
        durationSec = durationSec,
        accentColor = accentColor,
        modifier = Modifier.fillMaxSize()
      )
    }
  }
}

@Composable
private fun EmotePlaybackHud(
  progressState: androidx.compose.runtime.FloatState,
  durationSec: Float,
  accentColor: Color,
  modifier: Modifier = Modifier
) {
  val t = progressState.floatValue
  val elapsedSec = (t * durationSec).coerceIn(0f, durationSec)
  val formattedElapsed = String.format(Locale.US, "%.1fs", elapsedSec)

  Box(modifier = modifier) {
    AccentBadge(
      text = "PLAYING • $formattedElapsed",
      accentColor = accentColor,
      icon = Icons.Rounded.Celebration,
      modifier = Modifier
        .align(Alignment.TopStart)
        .padding(10.dp)
    )

    Box(
      modifier = Modifier
        .align(Alignment.BottomCenter)
        .fillMaxWidth()
        .height(4.dp)
        .background(Color.Black.copy(alpha = 0.55f))
    ) {
      Box(
        modifier = Modifier
          .fillMaxWidth(t.coerceIn(0.02f, 1f))
          .height(4.dp)
          .background(
            Brush.horizontalGradient(
              listOf(accentColor, Color(0xFF22D3EE))
            )
          )
      )
    }
  }
}

