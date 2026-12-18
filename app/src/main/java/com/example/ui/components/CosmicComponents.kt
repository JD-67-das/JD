package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.PrecisionManufacturing
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.TopicPriority
import com.example.ui.theme.ElectricIndigo
import com.example.ui.theme.PharmaTealBright
import com.example.ui.theme.PriorityExtra
import com.example.ui.theme.PriorityExtraContainerDark
import com.example.ui.theme.PriorityExtraContainerLight
import com.example.ui.theme.PriorityImportant
import com.example.ui.theme.PriorityImportantContainerDark
import com.example.ui.theme.PriorityImportantContainerLight
import com.example.ui.theme.PriorityModerate
import com.example.ui.theme.PriorityModerateContainerDark
import com.example.ui.theme.PriorityModerateContainerLight
import com.example.ui.theme.PriorityVeryImportant
import com.example.ui.theme.PriorityVeryImportantContainerDark
import com.example.ui.theme.PriorityVeryImportantContainerLight
import com.example.ui.theme.StarlightGoldBright
import com.example.ui.theme.SubjectCognosyAccent
import com.example.ui.theme.SubjectIndustrialAccent
import com.example.ui.theme.SubjectJurisprudenceAccent
import com.example.ui.theme.SubjectMedChemAccent
import com.example.ui.theme.SubjectPharmacologyAccent

@Composable
fun CosmicStarfieldCanvas(
    modifier: Modifier = Modifier,
    starTint: Color = StarlightGoldBright,
    showOrbits: Boolean = true
) {
    val transition = rememberInfiniteTransition(label = "cosmic_twinkle")
    val pulse by transition.animateFloat(
        initialValue = 0.45f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "star_pulse"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        if (showOrbits) {
            drawCircle(
                color = Color.White.copy(alpha = 0.08f),
                radius = h * 0.68f,
                center = Offset(w * 0.88f, h * 0.28f),
                style = Stroke(width = 1.5f)
            )
            drawCircle(
                color = PharmaTealBright.copy(alpha = 0.12f),
                radius = h * 0.42f,
                center = Offset(w * 0.88f, h * 0.28f),
                style = Stroke(width = 1.2f)
            )
        }

        val starPositions = listOf(
            Triple(0.12f, 0.22f, 6.5f),
            Triple(0.28f, 0.14f, 4.5f),
            Triple(0.47f, 0.26f, 5.5f),
            Triple(0.68f, 0.18f, 7.5f),
            Triple(0.84f, 0.34f, 9.0f),
            Triple(0.92f, 0.72f, 5.5f),
            Triple(0.74f, 0.78f, 4.5f),
            Triple(0.18f, 0.80f, 4.0f)
        )

        starPositions.forEachIndexed { idx, (xf, yf, r) ->
            val alpha = if (idx % 2 == 0) pulse else (1.35f - pulse).coerceIn(0.35f, 1f)
            val cx = w * xf
            val cy = h * yf
            drawFourPointStar(
                center = Offset(cx, cy),
                radius = r,
                color = starTint.copy(alpha = alpha * 0.85f)
            )
        }

        val dust = listOf(
            0.07f to 0.45f, 0.22f to 0.62f, 0.37f to 0.40f, 0.56f to 0.12f,
            0.61f to 0.55f, 0.79f to 0.14f, 0.89f to 0.56f, 0.95f to 0.20f
        )
        dust.forEach { (xf, yf) ->
            drawCircle(
                color = Color.White.copy(alpha = 0.45f * pulse),
                radius = 2.0f,
                center = Offset(w * xf, h * yf)
            )
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawFourPointStar(
    center: Offset,
    radius: Float,
    color: Color
) {
    val inner = radius * 0.28f
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        lineTo(center.x + inner, center.y - inner)
        lineTo(center.x + radius, center.y)
        lineTo(center.x + inner, center.y + inner)
        lineTo(center.x, center.y + radius)
        lineTo(center.x - inner, center.y + inner)
        lineTo(center.x - radius, center.y)
        lineTo(center.x - inner, center.y - inner)
        close()
    }
    drawPath(path = path, color = color)
}

@Composable
fun PriorityBadge(
    priority: TopicPriority,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val isDark = isSystemInDarkTheme()
    val (fg, bg) = when (priority) {
        TopicPriority.VERY_IMPORTANT -> PriorityVeryImportant to (
            if (isDark) PriorityVeryImportantContainerDark else PriorityVeryImportantContainerLight
        )
        TopicPriority.IMPORTANT -> PriorityImportant to (
            if (isDark) PriorityImportantContainerDark else PriorityImportantContainerLight
        )
        TopicPriority.MODERATE -> PriorityModerate to (
            if (isDark) PriorityModerateContainerDark else PriorityModerateContainerLight
        )
        TopicPriority.EXTRA -> PriorityExtra to (
            if (isDark) PriorityExtraContainerDark else PriorityExtraContainerLight
        )
    }

    Surface(
        modifier = modifier.border(0.75.dp, fg.copy(alpha = 0.35f), RoundedCornerShape(50)),
        color = bg,
        shape = RoundedCornerShape(50)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = if (compact) 8.dp else 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            if (priority.stars > 0) {
                repeat(priority.stars) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = fg,
                        modifier = Modifier.size(11.dp)
                    )
                }
            } else {
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    tint = fg,
                    modifier = Modifier.size(11.dp)
                )
            }
            Text(
                text = if (compact) priority.shortLabel else priority.label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = fg
            )
        }
    }
}

@Composable
fun CosmicProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    accentColor: Color = ElectricIndigo,
    secondaryColor: Color = PharmaTealBright,
    trackColor: Color = MaterialTheme.colorScheme.surfaceVariant
) {
    val clamped = progress.coerceIn(0f, 1f)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(9.dp)
            .clip(RoundedCornerShape(50))
            .background(trackColor)
    ) {
        if (clamped > 0f) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(clamped)
                    .height(9.dp)
                    .clip(RoundedCornerShape(50))
                    .background(
                        Brush.horizontalGradient(
                            listOf(accentColor, secondaryColor)
                        )
                    )
            )
        }
    }
}

fun subjectAccentColor(code: String): Color = when (code) {
    "BP501T" -> SubjectMedChemAccent
    "BP502T" -> SubjectIndustrialAccent
    "BP503T" -> SubjectPharmacologyAccent
    "BP504T" -> SubjectCognosyAccent
    "BP505T" -> SubjectJurisprudenceAccent
    else -> ElectricIndigo
}

fun subjectIcon(code: String): ImageVector = when (code) {
    "BP501T" -> Icons.Rounded.Science
    "BP502T" -> Icons.Rounded.PrecisionManufacturing
    "BP503T" -> Icons.Rounded.Favorite
    "BP504T" -> Icons.Rounded.Eco
    "BP505T" -> Icons.Rounded.Gavel
    else -> Icons.Rounded.Biotech
}

@Composable
fun SubjectIconBadge(
    subjectCode: String,
    modifier: Modifier = Modifier,
    sizeDp: Int = 44
) {
    val accent = subjectAccentColor(subjectCode)
    Box(
        modifier = modifier
            .size(sizeDp.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(accent.copy(alpha = 0.14f))
            .border(1.dp, accent.copy(alpha = 0.30f), RoundedCornerShape(14.dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = subjectIcon(subjectCode),
            contentDescription = subjectCode,
            tint = accent,
            modifier = Modifier.size((sizeDp * 0.54f).dp)
        )
    }
}

@Composable
fun SectionHeaderWithStar(
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(StarlightGoldBright.copy(alpha = 0.16f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.AutoAwesome,
                contentDescription = null,
                tint = StarlightGoldBright,
                modifier = Modifier.size(16.dp)
            )
        }
        Spacer(Modifier.width(10.dp))
        androidx.compose.foundation.layout.Column {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
