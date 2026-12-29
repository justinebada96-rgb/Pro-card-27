package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Club
import com.example.data.model.CrestPattern
import com.example.data.model.CrestShape
import com.example.ui.theme.BarlowCondensedFamily

@Composable
fun ClubCrestCanvas(
    club: Club,
    size: Dp = 44.dp,
    showCode: Boolean = true,
    modifier: Modifier = Modifier
) {
    val contrastText = if (club.primaryColor.luminance() > 0.55f) Color(0xFF0A0E17) else Color(0xFFFFFFFF)
    val badgeLabelColor = when (club.crestPattern) {
        CrestPattern.HALVES, CrestPattern.DIAGONAL, CrestPattern.STRIPES -> Color.White
        CrestPattern.SOLID_RING -> contrastText
        else -> if (club.primaryColor.luminance() > 0.6f) Color(0xFF0A0E17) else Color.White
    }

    Box(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = "Blason ${club.name}" },
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val w = this.size.width
            val h = this.size.height
            val cx = w / 2f
            val cy = h / 2f

            val outerPath = when (club.crestShape) {
                CrestShape.CIRCLE -> Path().apply {
                    addOval(androidx.compose.ui.geometry.Rect(w * 0.06f, h * 0.06f, w * 0.94f, h * 0.94f))
                }
                CrestShape.HEX -> Path().apply {
                    moveTo(cx, h * 0.05f)
                    lineTo(w * 0.91f, h * 0.27f)
                    lineTo(w * 0.91f, h * 0.72f)
                    lineTo(cx, h * 0.95f)
                    lineTo(w * 0.09f, h * 0.72f)
                    lineTo(w * 0.09f, h * 0.27f)
                    close()
                }
                CrestShape.MODERN -> Path().apply {
                    moveTo(w * 0.14f, h * 0.08f)
                    lineTo(w * 0.86f, h * 0.08f)
                    lineTo(w * 0.92f, h * 0.58f)
                    lineTo(cx, h * 0.95f)
                    lineTo(w * 0.08f, h * 0.58f)
                    close()
                }
                CrestShape.SHIELD -> Path().apply {
                    moveTo(w * 0.14f, h * 0.10f)
                    quadraticTo(cx, h * 0.02f, w * 0.86f, h * 0.10f)
                    lineTo(w * 0.86f, h * 0.54f)
                    quadraticTo(w * 0.84f, h * 0.80f, cx, h * 0.95f)
                    quadraticTo(w * 0.16f, h * 0.80f, w * 0.14f, h * 0.54f)
                    close()
                }
            }

            clipPath(outerPath) {
                // Base primary color
                drawRect(color = club.primaryColor)

                when (club.crestPattern) {
                    CrestPattern.STRIPES -> {
                        val stripeW = w / 5f
                        drawRect(club.secondaryColor, Offset(stripeW, 0f), Size(stripeW, h))
                        drawRect(club.secondaryColor, Offset(stripeW * 3f, 0f), Size(stripeW, h))
                    }
                    CrestPattern.HALVES -> {
                        drawRect(club.secondaryColor, Offset(cx, 0f), Size(cx, h))
                    }
                    CrestPattern.DIAGONAL -> {
                        val diag = Path().apply {
                            moveTo(0f, 0f)
                            lineTo(w, 0f)
                            lineTo(0f, h)
                            close()
                        }
                        drawPath(diag, club.secondaryColor)
                    }
                    CrestPattern.CHEVRON -> {
                        val band = Path().apply {
                            moveTo(0f, h * 0.56f)
                            lineTo(cx, h * 0.78f)
                            lineTo(w, h * 0.56f)
                            lineTo(w, h * 0.73f)
                            lineTo(cx, h * 0.95f)
                            lineTo(0f, h * 0.73f)
                            close()
                        }
                        drawPath(band, club.secondaryColor)
                    }
                    CrestPattern.SOLID_RING -> {
                        drawCircle(
                            color = club.secondaryColor,
                            radius = w * 0.34f,
                            center = Offset(cx, cy),
                            style = Stroke(width = w * 0.08f)
                        )
                    }
                    CrestPattern.CROSS -> {
                        drawRect(club.secondaryColor, Offset(0f, cy - h * 0.09f), Size(w, h * 0.18f))
                        drawRect(club.secondaryColor, Offset(cx - w * 0.09f, 0f), Size(w * 0.18f, h))
                    }
                    CrestPattern.DIAMOND -> {
                        val diamond = Path().apply {
                            moveTo(cx, h * 0.14f)
                            lineTo(w * 0.86f, cy)
                            lineTo(cx, h * 0.86f)
                            lineTo(w * 0.14f, cy)
                            close()
                        }
                        drawPath(diamond, club.secondaryColor)
                    }
                }

                // Subtle broadcast gloss overlay
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(Color.White.copy(alpha = 0.24f), Color.Transparent, Color.Black.copy(alpha = 0.25f)),
                        start = Offset(0f, 0f),
                        end = Offset(w, h)
                    )
                )

                // Dark scrim pill behind monogram for readability on striped/halved crests
                if (showCode && club.crestPattern != CrestPattern.SOLID_RING) {
                    drawRect(
                        color = Color(0xAA0A0E17),
                        topLeft = Offset(w * 0.10f, cy - h * 0.18f),
                        size = Size(w * 0.80f, h * 0.36f)
                    )
                }
            }

            // Crisp metallic accent border
            drawPath(
                path = outerPath,
                color = club.accentColor.copy(alpha = 0.92f),
                style = Stroke(width = (w * 0.065f).coerceAtLeast(1.8f))
            )
        }

        if (showCode) {
            Text(
                text = club.shortCode,
                color = badgeLabelColor,
                fontFamily = BarlowCondensedFamily,
                fontWeight = FontWeight.Bold,
                fontSize = (size.value * 0.30f).coerceAtLeast(9f).sp,
                letterSpacing = 0.4.sp
            )
        }
    }
}
