package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.PlayerEntity
import com.example.ui.theme.BarlowCondensedFamily
import com.example.ui.theme.BorderGlass
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.MistGrey
import com.example.ui.theme.PitchVolt
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun StatRadarCanvas(
    player: PlayerEntity,
    size: Dp = 200.dp,
    accentColor: Color = PitchVolt,
    modifier: Modifier = Modifier
) {
    val pac by animateFloatAsState(player.pace / 99f, spring(), label = "pac")
    val sho by animateFloatAsState(player.shooting / 99f, spring(), label = "sho")
    val pas by animateFloatAsState(player.passing / 99f, spring(), label = "pas")
    val dri by animateFloatAsState(player.dribbling / 99f, spring(), label = "dri")
    val def by animateFloatAsState(player.defending / 99f, spring(), label = "def")
    val phy by animateFloatAsState(player.physical / 99f, spring(), label = "phy")

    val values = listOf(pac, sho, pas, dri, def, phy)
    val labels = listOf(
        "VIT ${player.pace}",
        "TIR ${player.shooting}",
        "PAS ${player.passing}",
        "DRI ${player.dribbling}",
        "DEF ${player.defending}",
        "PHY ${player.physical}"
    )

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = this.size.width / 2f
            val cy = this.size.height / 2f
            val radius = this.size.minDimension * 0.34f

            // Draw concentric grid rings
            listOf(0.33f, 0.66f, 1.0f).forEach { factor ->
                val hex = Path().apply {
                    for (i in 0 until 6) {
                        val angle = (-90.0 + i * 60.0) * PI / 180.0
                        val px = cx + (radius * factor * cos(angle)).toFloat()
                        val py = cy + (radius * factor * sin(angle)).toFloat()
                        if (i == 0) moveTo(px, py) else lineTo(px, py)
                    }
                    close()
                }
                drawPath(hex, color = BorderGlass.copy(alpha = 0.65f), style = Stroke(width = 1.4f))
            }

            // Spokes
            for (i in 0 until 6) {
                val angle = (-90.0 + i * 60.0) * PI / 180.0
                drawLine(
                    color = BorderGlass.copy(alpha = 0.55f),
                    start = Offset(cx, cy),
                    end = Offset(cx + (radius * cos(angle)).toFloat(), cy + (radius * sin(angle)).toFloat()),
                    strokeWidth = 1.2f
                )
            }

            // Player stat polygon
            val statPath = Path().apply {
                values.forEachIndexed { i, v ->
                    val angle = (-90.0 + i * 60.0) * PI / 180.0
                    val r = radius * v.coerceIn(0.15f, 1f)
                    val px = cx + (r * cos(angle)).toFloat()
                    val py = cy + (r * sin(angle)).toFloat()
                    if (i == 0) moveTo(px, py) else lineTo(px, py)
                }
                close()
            }
            drawPath(statPath, color = accentColor.copy(alpha = 0.25f))
            drawPath(statPath, color = accentColor, style = Stroke(width = 3f))

            // Vertex dots
            values.forEachIndexed { i, v ->
                val angle = (-90.0 + i * 60.0) * PI / 180.0
                val r = radius * v.coerceIn(0.15f, 1f)
                drawCircle(
                    color = accentColor,
                    radius = 5.5f,
                    center = Offset(cx + (r * cos(angle)).toFloat(), cy + (r * sin(angle)).toFloat())
                )
                drawCircle(
                    color = ChalkWhite,
                    radius = 2.5f,
                    center = Offset(cx + (r * cos(angle)).toFloat(), cy + (r * sin(angle)).toFloat())
                )
            }
        }

        // Crisp positioned axis labels
        val labelOffsets = listOf(
            0f to -0.44f,
            0.39f to -0.22f,
            0.39f to 0.22f,
            0f to 0.44f,
            -0.39f to 0.22f,
            -0.39f to -0.22f
        )
        labels.forEachIndexed { i, text ->
            val (ox, oy) = labelOffsets[i]
            Text(
                text = text,
                color = MistGrey,
                fontFamily = BarlowCondensedFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                modifier = Modifier.offset {
                    IntOffset(
                        x = (size.toPx() * ox).roundToInt(),
                        y = (size.toPx() * oy).roundToInt()
                    )
                }
            )
        }
    }
}
