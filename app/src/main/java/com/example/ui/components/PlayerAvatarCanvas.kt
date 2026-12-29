package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.lerp
import com.example.data.model.BeardStyle
import com.example.data.model.EarringStyle
import com.example.data.model.EyeShape
import com.example.data.model.EyebrowStyle
import com.example.data.model.FaceShape
import com.example.data.model.GlassesStyle
import com.example.data.model.HairStyle
import com.example.data.model.HeadbandStyle
import com.example.data.model.MouthStyle
import com.example.data.model.NeckStyle
import com.example.data.model.NoseStyle
import com.example.data.model.PlayerEntity
import com.example.data.model.TattooStyle

/**
 * Layered, stylized athletic player portrait drawn dynamically in Compose Canvas.
 * Reflects real-time customization of face shape, skin tone, eyes, brows, nose, mouth,
 * beard, 12 hairstyles, highlights, accessories, and assigned real-life club kit.
 */
@Composable
fun PlayerAvatarCanvas(
    player: PlayerEntity,
    modifier: Modifier = Modifier
) {
    val club = player.club
    val skin = player.skinColor
    val skinShadow = lerp(skin, Color(0xFF1F0E07), 0.24f)
    val skinHighlight = lerp(skin, Color(0xFFFFF5EC), 0.20f)
    val hair = player.hairColor
    val hairHighlight = if (player.hasHighlights) {
        lerp(hair, Color(0xFFFFE58F), 0.65f)
    } else {
        lerp(hair, Color.White, 0.22f)
    }
    val eyeColor = player.eyeColor
    val accColor = player.accessoryColor

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cx = w * 0.5f
        val headCy = h * 0.43f
        val headRx = w * 0.215f
        val headRy = h * 0.255f

        // 1. Back hair layer (behind ears/neck for longer hairstyles)
        drawBackHair(player.hairStyle, cx, headCy, headRx, headRy, hair, hairHighlight)

        // 2. Torso & real-life club jersey
        drawJerseyTorso(player, club.primaryColor, club.secondaryColor, club.accentColor, skin, skinShadow)

        // 3. Neck & optional neck tattoo
        val neckW = w * 0.145f
        val neckTop = headCy + headRy * 0.72f
        val neckBot = h * 0.77f
        val neckPath = Path().apply {
            moveTo(cx - neckW * 0.52f, neckTop)
            lineTo(cx + neckW * 0.52f, neckTop)
            lineTo(cx + neckW * 0.62f, neckBot)
            lineTo(cx - neckW * 0.62f, neckBot)
            close()
        }
        drawPath(neckPath, color = skin)
        drawPath(
            path = Path().apply {
                moveTo(cx - neckW * 0.52f, neckTop)
                lineTo(cx + neckW * 0.52f, neckTop)
                quadraticTo(cx, neckTop + headRy * 0.30f, cx - neckW * 0.52f, neckTop + headRy * 0.12f)
                close()
            },
            color = skinShadow.copy(alpha = 0.55f)
        )

        // Neck collar / turtleneck / snood overlays
        drawNeckAccessory(player.neckStyle, cx, neckTop, neckBot, neckW, club.primaryColor, club.secondaryColor, accColor)

        // 4. Ears + optional earrings
        val earY = headCy + headRy * 0.04f
        val earRx = headRx * 0.20f
        val earRy = headRy * 0.25f
        drawOval(skinShadow, Offset(cx - headRx * 1.07f, earY - earRy), Size(earRx * 2f, earRy * 2f))
        drawOval(skin, Offset(cx - headRx * 1.03f, earY - earRy * 0.88f), Size(earRx * 1.65f, earRy * 1.75f))
        drawOval(skinShadow, Offset(cx + headRx * 1.07f - earRx * 2f, earY - earRy), Size(earRx * 2f, earRy * 2f))
        drawOval(skin, Offset(cx + headRx * 1.03f - earRx * 1.65f, earY - earRy * 0.88f), Size(earRx * 1.65f, earRy * 1.75f))

        drawEarrings(player.earringStyle, cx, headRx, earY + earRy * 0.85f, w)

        // 5. Face shape contour
        val facePath = buildFacePath(player.faceShape, cx, headCy, headRx, headRy)
        drawPath(facePath, color = skin)
        clipPath(facePath) {
            // Subtle directional studio lighting gradient on face
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(skinHighlight.copy(alpha = 0.42f), Color.Transparent, skinShadow.copy(alpha = 0.36f)),
                    center = Offset(cx - headRx * 0.28f, headCy - headRy * 0.26f),
                    radius = headRx * 2.1f
                )
            )
            // Soft cheekbone contour
            drawOval(
                color = skinShadow.copy(alpha = 0.16f),
                topLeft = Offset(cx - headRx * 1.0f, headCy + headRy * 0.12f),
                size = Size(headRx * 0.42f, headRy * 0.35f)
            )
            drawOval(
                color = skinShadow.copy(alpha = 0.16f),
                topLeft = Offset(cx + headRx * 0.58f, headCy + headRy * 0.12f),
                size = Size(headRx * 0.42f, headRy * 0.35f)
            )
            // Beard / stubble
            drawBeard(player.beardStyle, cx, headCy, headRx, headRy, hair)
            // Cheek tattoo (if selected)
            drawTattoo(player.tattooStyle, cx + headRx * 0.48f, headCy + headRy * 0.28f, headRx * 0.15f)
        }
        // Subtle crisp outline on jawline
        drawPath(facePath, color = skinShadow.copy(alpha = 0.5f), style = Stroke(width = w * 0.008f))

        // 6. Neck tattoo (also crisp if turtleneck is off)
        if (player.neckStyle == NeckStyle.STANDARD && player.tattooStyle != TattooStyle.NONE) {
            drawTattoo(player.tattooStyle, cx - neckW * 0.24f, neckTop + (neckBot - neckTop) * 0.48f, w * 0.022f)
        }

        // 7. Eyes, Eyebrows, Nose, Mouth
        val eyeY = headCy - headRy * 0.06f
        val eyeSpacing = headRx * 0.42f
        drawEyes(player.eyeShape, cx, eyeY, eyeSpacing, headRx, eyeColor, skinShadow)
        drawEyebrows(player.eyebrowStyle, cx, eyeY - headRy * 0.20f, eyeSpacing, headRx, hair)
        drawNose(player.noseStyle, cx, headCy + headRy * 0.14f, headRx, headRy, skinShadow, skinHighlight)
        drawMouth(player.mouthStyle, cx, headCy + headRy * 0.49f, headRx, skinShadow)

        // 8. Front Hair
        drawFrontHair(player.hairStyle, cx, headCy, headRx, headRy, hair, hairHighlight)

        // 9. Headband / Headgear
        drawHeadband(player.headbandStyle, cx, headCy, headRx, headRy, accColor)

        // 10. Glasses
        drawGlasses(player.glassesStyle, cx, eyeY, eyeSpacing, headRx, accColor)
    }
}

private fun DrawScope.buildFacePath(
    shape: FaceShape,
    cx: Float,
    cy: Float,
    rx: Float,
    ry: Float
): Path {
    return when (shape) {
        FaceShape.OVAL -> Path().apply {
            addOval(Rect(cx - rx, cy - ry, cx + rx, cy + ry))
        }
        FaceShape.ROUND -> Path().apply {
            addOval(Rect(cx - rx * 1.07f, cy - ry * 0.96f, cx + rx * 1.07f, cy + ry * 0.96f))
        }
        FaceShape.LONG -> Path().apply {
            addOval(Rect(cx - rx * 0.92f, cy - ry * 1.08f, cx + rx * 0.92f, cy + ry * 1.08f))
        }
        FaceShape.SQUARE -> Path().apply {
            moveTo(cx - rx * 0.98f, cy - ry * 0.30f)
            quadraticTo(cx - rx * 0.96f, cy - ry, cx, cy - ry)
            quadraticTo(cx + rx * 0.96f, cy - ry, cx + rx * 0.98f, cy - ry * 0.30f)
            lineTo(cx + rx * 0.94f, cy + ry * 0.48f)
            quadraticTo(cx + rx * 0.85f, cy + ry * 0.88f, cx + rx * 0.34f, cy + ry * 0.96f)
            lineTo(cx - rx * 0.34f, cy + ry * 0.96f)
            quadraticTo(cx - rx * 0.85f, cy + ry * 0.88f, cx - rx * 0.94f, cy + ry * 0.48f)
            close()
        }
        FaceShape.ANGULAR -> Path().apply {
            moveTo(cx - rx, cy - ry * 0.25f)
            quadraticTo(cx - rx * 0.94f, cy - ry * 1.02f, cx, cy - ry * 1.02f)
            quadraticTo(cx + rx * 0.94f, cy - ry * 1.02f, cx + rx, cy - ry * 0.25f)
            lineTo(cx + rx * 0.92f, cy + ry * 0.35f)
            lineTo(cx + rx * 0.56f, cy + ry * 0.78f)
            lineTo(cx, cy + ry * 1.02f)
            lineTo(cx - rx * 0.56f, cy + ry * 0.78f)
            lineTo(cx - rx * 0.92f, cy + ry * 0.35f)
            close()
        }
    }
}

private fun DrawScope.drawJerseyTorso(
    player: PlayerEntity,
    primary: Color,
    secondary: Color,
    accent: Color,
    skin: Color,
    skinShadow: Color
) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f

    val jerseyPath = Path().apply {
        moveTo(cx - w * 0.14f, h * 0.69f)
        quadraticTo(cx - w * 0.32f, h * 0.73f, cx - w * 0.43f, h * 0.84f)
        lineTo(cx - w * 0.46f, h * 1.02f)
        lineTo(cx + w * 0.46f, h * 1.02f)
        lineTo(cx + w * 0.43f, h * 0.84f)
        quadraticTo(cx + w * 0.32f, h * 0.73f, cx + w * 0.14f, h * 0.69f)
        close()
    }

    drawPath(jerseyPath, color = primary)

    clipPath(jerseyPath) {
        // Subtle vertical center stripe inspired by authentic club secondary
        drawRect(
            color = secondary.copy(alpha = 0.88f),
            topLeft = Offset(cx - w * 0.085f, h * 0.68f),
            size = Size(w * 0.17f, h * 0.35f)
        )
        // Diagonal shoulder piping
        drawLine(
            color = accent.copy(alpha = 0.8f),
            start = Offset(cx - w * 0.18f, h * 0.70f),
            end = Offset(cx - w * 0.42f, h * 0.86f),
            strokeWidth = w * 0.022f
        )
        drawLine(
            color = accent.copy(alpha = 0.8f),
            start = Offset(cx + w * 0.18f, h * 0.70f),
            end = Offset(cx + w * 0.42f, h * 0.86f),
            strokeWidth = w * 0.022f
        )
        // Studio shoulder shading
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(Color.White.copy(alpha = 0.14f), Color.Transparent, Color.Black.copy(alpha = 0.38f)),
                startY = h * 0.68f,
                endY = h
            )
        )
        // Tiny collar skin notch
        drawOval(
            color = skinShadow,
            topLeft = Offset(cx - w * 0.095f, h * 0.645f),
            size = Size(w * 0.19f, h * 0.14f)
        )
        drawOval(
            color = skin,
            topLeft = Offset(cx - w * 0.08f, h * 0.635f),
            size = Size(w * 0.16f, h * 0.12f)
        )
        // Mini chest crest badge
        drawCircle(
            color = accent,
            radius = w * 0.042f,
            center = Offset(cx + w * 0.16f, h * 0.875f)
        )
        drawCircle(
            color = primary,
            radius = w * 0.032f,
            center = Offset(cx + w * 0.16f, h * 0.875f)
        )
        // Wrist tape accent indicator on sleeve if enabled
        if (player.hasWristTape) {
            drawRect(
                color = player.accessoryColor,
                topLeft = Offset(cx - w * 0.43f, h * 0.96f),
                size = Size(w * 0.11f, h * 0.03f)
            )
            drawRect(
                color = player.accessoryColor,
                topLeft = Offset(cx + w * 0.32f, h * 0.96f),
                size = Size(w * 0.11f, h * 0.03f)
            )
        }
    }

    // Crisp rim outline on collar
    drawArc(
        color = accent,
        startAngle = 15f,
        sweepAngle = 150f,
        useCenter = false,
        topLeft = Offset(cx - w * 0.105f, h * 0.645f),
        size = Size(w * 0.21f, h * 0.155f),
        style = Stroke(width = w * 0.015f, cap = StrokeCap.Round)
    )
}

private fun DrawScope.drawNeckAccessory(
    style: NeckStyle,
    cx: Float,
    neckTop: Float,
    neckBot: Float,
    neckW: Float,
    primary: Color,
    secondary: Color,
    accent: Color
) {
    when (style) {
        NeckStyle.STANDARD -> Unit
        NeckStyle.TURTLENECK -> {
            val h = neckBot - neckTop
            drawRoundRect(
                color = lerp(primary, Color.Black, 0.30f),
                topLeft = Offset(cx - neckW * 0.65f, neckTop + h * 0.32f),
                size = Size(neckW * 1.30f, h * 0.82f),
                cornerRadius = CornerRadius(14f, 14f)
            )
            drawLine(
                color = secondary.copy(alpha = 0.7f),
                start = Offset(cx - neckW * 0.62f, neckTop + h * 0.56f),
                end = Offset(cx + neckW * 0.62f, neckTop + h * 0.56f),
                strokeWidth = 3f
            )
        }
        NeckStyle.SNOOD -> {
            val h = neckBot - neckTop
            drawRoundRect(
                color = Color(0xFF151C28),
                topLeft = Offset(cx - neckW * 0.72f, neckTop + h * 0.18f),
                size = Size(neckW * 1.44f, h * 0.92f),
                cornerRadius = CornerRadius(24f, 24f)
            )
            drawRoundRect(
                color = accent.copy(alpha = 0.85f),
                topLeft = Offset(cx - neckW * 0.68f, neckTop + h * 0.30f),
                size = Size(neckW * 1.36f, h * 0.10f),
                cornerRadius = CornerRadius(8f, 8f)
            )
        }
    }
}

private fun DrawScope.drawEyes(
    shape: EyeShape,
    cx: Float,
    eyeY: Float,
    spacing: Float,
    headRx: Float,
    irisColor: Color,
    shadow: Color
) {
    val ew = headRx * 0.27f
    val eh = when (shape) {
        EyeShape.CLASSIC -> headRx * 0.125f
        EyeShape.SHARP -> headRx * 0.095f
        EyeShape.WIDE -> headRx * 0.155f
        EyeShape.CALM -> headRx * 0.11f
        EyeShape.FIERCE -> headRx * 0.09f
    }

    listOf(-1f, 1f).forEach { side ->
        val ex = cx + side * spacing
        val slant = when (shape) {
            EyeShape.SHARP -> side * (-eh * 0.32f)
            EyeShape.FIERCE -> side * (-eh * 0.55f)
            EyeShape.CALM -> side * (eh * 0.15f)
            else -> 0f
        }

        // Subtle socket shadow
        drawOval(
            color = shadow.copy(alpha = 0.22f),
            topLeft = Offset(ex - ew * 0.68f, eyeY - eh * 1.05f),
            size = Size(ew * 1.36f, eh * 2.0f)
        )

        val eyePath = Path().apply {
            moveTo(ex - ew * 0.54f, eyeY + slant)
            quadraticTo(ex, eyeY - eh * 1.15f, ex + ew * 0.54f, eyeY - slant)
            quadraticTo(ex, eyeY + eh * 0.95f, ex - ew * 0.54f, eyeY + slant)
            close()
        }
        drawPath(eyePath, color = Color(0xFFF6F8FC))
        clipPath(eyePath) {
            val irisR = eh * 0.78f
            drawCircle(irisColor, radius = irisR, center = Offset(ex, eyeY - eh * 0.05f))
            drawCircle(Color(0xFF0E0F12), radius = irisR * 0.48f, center = Offset(ex, eyeY - eh * 0.05f))
            // Catchlight spark
            drawCircle(Color.White, radius = irisR * 0.22f, center = Offset(ex - irisR * 0.30f, eyeY - irisR * 0.32f))
        }
        // Upper lash line
        drawPath(
            path = Path().apply {
                moveTo(ex - ew * 0.56f, eyeY + slant)
                quadraticTo(ex, eyeY - eh * 1.2f, ex + ew * 0.56f, eyeY - slant)
            },
            color = Color(0xFF1A1513),
            style = Stroke(width = (headRx * 0.042f).coerceAtLeast(1.8f), cap = StrokeCap.Round)
        )
    }
}

private fun DrawScope.drawEyebrows(
    style: EyebrowStyle,
    cx: Float,
    browY: Float,
    spacing: Float,
    headRx: Float,
    hairColor: Color
) {
    val bw = headRx * 0.34f
    val strokeW = when (style) {
        EyebrowStyle.THICK -> headRx * 0.088f
        EyebrowStyle.SLIM -> headRx * 0.040f
        EyebrowStyle.STERN -> headRx * 0.072f
        else -> headRx * 0.062f
    }.coerceAtLeast(2f)

    listOf(-1f, 1f).forEach { side ->
        val bx = cx + side * spacing
        val arch = when (style) {
            EyebrowStyle.ARCHED -> -headRx * 0.09f
            EyebrowStyle.STERN -> headRx * 0.03f
            else -> -headRx * 0.04f
        }
        val innerDrop = if (style == EyebrowStyle.STERN) headRx * 0.065f else 0f

        val p = Path().apply {
            moveTo(bx - side * bw * 0.45f, browY + innerDrop)
            quadraticTo(bx, browY + arch, bx + side * bw * 0.55f, browY + headRx * 0.02f)
        }
        drawPath(p, color = hairColor, style = Stroke(width = strokeW, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

private fun DrawScope.drawNose(
    style: NoseStyle,
    cx: Float,
    ny: Float,
    headRx: Float,
    headRy: Float,
    shadow: Color,
    highlight: Color
) {
    val nw = when (style) {
        NoseStyle.SLIM -> headRx * 0.14f
        NoseStyle.BROAD -> headRx * 0.27f
        NoseStyle.AQUILINE -> headRx * 0.19f
        NoseStyle.CLASSIC -> headRx * 0.20f
    }
    // Bridge highlight
    drawLine(
        color = highlight.copy(alpha = 0.45f),
        start = Offset(cx - nw * 0.08f, ny - headRy * 0.22f),
        end = Offset(cx - nw * 0.06f, ny + headRy * 0.04f),
        strokeWidth = (headRx * 0.05f).coerceAtLeast(1.6f),
        cap = StrokeCap.Round
    )
    // Lower contour
    val p = Path().apply {
        moveTo(cx - nw * 0.52f, ny + headRy * 0.07f)
        quadraticTo(cx, ny + headRy * if (style == NoseStyle.AQUILINE) 0.18f else 0.13f, cx + nw * 0.52f, ny + headRy * 0.07f)
    }
    drawPath(p, color = shadow.copy(alpha = 0.72f), style = Stroke(width = (headRx * 0.036f).coerceAtLeast(1.5f), cap = StrokeCap.Round))
    // Subtle nostrils
    drawCircle(shadow.copy(alpha = 0.55f), radius = nw * 0.12f, center = Offset(cx - nw * 0.28f, ny + headRy * 0.065f))
    drawCircle(shadow.copy(alpha = 0.55f), radius = nw * 0.12f, center = Offset(cx + nw * 0.28f, ny + headRy * 0.065f))
}

private fun DrawScope.drawMouth(
    style: MouthStyle,
    cx: Float,
    my: Float,
    headRx: Float,
    shadow: Color
) {
    val mw = headRx * 0.36f
    val lipColor = lerp(shadow, Color(0xFF9C4B47), 0.55f)
    val strokeW = (headRx * 0.048f).coerceAtLeast(2f)

    when (style) {
        MouthStyle.SMILE -> {
            // Teeth glimpse + confident grin
            val smilePath = Path().apply {
                moveTo(cx - mw * 0.56f, my - headRx * 0.03f)
                quadraticTo(cx, my + headRx * 0.17f, cx + mw * 0.56f, my - headRx * 0.03f)
                quadraticTo(cx, my + headRx * 0.06f, cx - mw * 0.56f, my - headRx * 0.03f)
                close()
            }
            drawPath(smilePath, color = Color(0xFFF8FAFC))
            drawPath(smilePath, color = lipColor, style = Stroke(width = strokeW * 0.72f, cap = StrokeCap.Round))
        }
        MouthStyle.DETERMINED -> {
            drawPath(
                Path().apply {
                    moveTo(cx - mw * 0.5f, my)
                    quadraticTo(cx, my - headRx * 0.03f, cx + mw * 0.5f, my)
                },
                color = lipColor,
                style = Stroke(width = strokeW, cap = StrokeCap.Round)
            )
            drawLine(
                color = shadow.copy(alpha = 0.45f),
                start = Offset(cx - mw * 0.22f, my + headRx * 0.06f),
                end = Offset(cx + mw * 0.22f, my + headRx * 0.06f),
                strokeWidth = strokeW * 0.55f,
                cap = StrokeCap.Round
            )
        }
        MouthStyle.FOCUSED -> {
            drawPath(
                Path().apply {
                    moveTo(cx - mw * 0.42f, my + headRx * 0.02f)
                    quadraticTo(cx, my + headRx * 0.05f, cx + mw * 0.42f, my + headRx * 0.02f)
                },
                color = lipColor,
                style = Stroke(width = strokeW * 0.9f, cap = StrokeCap.Round)
            )
        }
        MouthStyle.PROUD -> {
            drawPath(
                Path().apply {
                    moveTo(cx - mw * 0.52f, my + headRx * 0.02f)
                    quadraticTo(cx + headRx * 0.06f, my + headRx * 0.08f, cx + mw * 0.56f, my - headRx * 0.055f)
                },
                color = lipColor,
                style = Stroke(width = strokeW, cap = StrokeCap.Round)
            )
        }
    }
}

private fun DrawScope.drawBeard(
    style: BeardStyle,
    cx: Float,
    cy: Float,
    rx: Float,
    ry: Float,
    hairColor: Color
) {
    when (style) {
        BeardStyle.NONE -> Unit
        BeardStyle.STUBBLE -> {
            drawOval(
                color = hairColor.copy(alpha = 0.26f),
                topLeft = Offset(cx - rx * 0.96f, cy + ry * 0.30f),
                size = Size(rx * 1.92f, ry * 0.80f)
            )
        }
        BeardStyle.SHORT -> {
            val p = Path().apply {
                moveTo(cx - rx * 0.98f, cy + ry * 0.20f)
                quadraticTo(cx - rx * 0.72f, cy + ry * 0.52f, cx, cy + ry * 0.58f)
                quadraticTo(cx + rx * 0.72f, cy + ry * 0.52f, cx + rx * 0.98f, cy + ry * 0.20f)
                lineTo(cx + rx * 1.05f, cy + ry * 1.1f)
                lineTo(cx - rx * 1.05f, cy + ry * 1.1f)
                close()
            }
            drawPath(p, color = hairColor.copy(alpha = 0.78f))
        }
        BeardStyle.FULL -> {
            val p = Path().apply {
                moveTo(cx - rx * 1.02f, cy + ry * 0.14f)
                quadraticTo(cx - rx * 0.55f, cy + ry * 0.42f, cx, cy + ry * 0.44f)
                quadraticTo(cx + rx * 0.55f, cy + ry * 0.42f, cx + rx * 1.02f, cy + ry * 0.14f)
                lineTo(cx + rx * 1.08f, cy + ry * 1.15f)
                lineTo(cx - rx * 1.08f, cy + ry * 1.15f)
                close()
            }
            drawPath(p, color = hairColor.copy(alpha = 0.92f))
        }
        BeardStyle.MUSTACHE -> {
            drawPath(
                Path().apply {
                    moveTo(cx - rx * 0.34f, cy + ry * 0.39f)
                    quadraticTo(cx, cy + ry * 0.30f, cx + rx * 0.34f, cy + ry * 0.39f)
                },
                color = hairColor,
                style = Stroke(width = (rx * 0.095f).coerceAtLeast(3f), cap = StrokeCap.Round)
            )
        }
        BeardStyle.GOATEE -> {
            // Mustache + chin patch
            drawPath(
                Path().apply {
                    moveTo(cx - rx * 0.26f, cy + ry * 0.39f)
                    quadraticTo(cx, cy + ry * 0.31f, cx + rx * 0.26f, cy + ry * 0.39f)
                },
                color = hairColor,
                style = Stroke(width = (rx * 0.075f).coerceAtLeast(2.4f), cap = StrokeCap.Round)
            )
            drawOval(
                color = hairColor,
                topLeft = Offset(cx - rx * 0.25f, cy + ry * 0.62f),
                size = Size(rx * 0.50f, ry * 0.34f)
            )
        }
    }
}

private fun DrawScope.drawBackHair(
    style: HairStyle,
    cx: Float,
    cy: Float,
    rx: Float,
    ry: Float,
    hair: Color,
    highlight: Color
) {
    when (style) {
        HairStyle.AFRO -> {
            drawCircle(hair, radius = rx * 1.48f, center = Offset(cx, cy - ry * 0.42f))
            drawCircle(highlight.copy(alpha = 0.20f), radius = rx * 0.55f, center = Offset(cx - rx * 0.45f, cy - ry * 0.90f))
        }
        HairStyle.DREADS -> {
            for (i in -3..3) {
                val dx = cx + i * rx * 0.33f
                drawRoundRect(
                    color = if (i % 2 == 0) hair else lerp(hair, highlight, 0.25f),
                    topLeft = Offset(dx - rx * 0.14f, cy - ry * 0.65f),
                    size = Size(rx * 0.28f, ry * 1.72f),
                    cornerRadius = CornerRadius(rx * 0.15f, rx * 0.15f)
                )
            }
        }
        HairStyle.BRAIDS -> {
            listOf(-1f, -0.72f, 0.72f, 1f).forEach { side ->
                drawRoundRect(
                    color = hair,
                    topLeft = Offset(cx + side * rx * 0.92f - rx * 0.11f, cy - ry * 0.35f),
                    size = Size(rx * 0.22f, ry * 1.55f),
                    cornerRadius = CornerRadius(rx * 0.12f, rx * 0.12f)
                )
            }
        }
        HairStyle.MEDIUM -> {
            val p = Path().apply {
                moveTo(cx - rx * 1.25f, cy - ry * 0.10f)
                quadraticTo(cx, cy - ry * 1.45f, cx + rx * 1.25f, cy - ry * 0.10f)
                lineTo(cx + rx * 1.32f, cy + ry * 0.72f)
                quadraticTo(cx, cy + ry * 0.95f, cx - rx * 1.32f, cy + ry * 0.72f)
                close()
            }
            drawPath(p, color = hair)
        }
        HairStyle.BUN -> {
            drawCircle(hair, radius = rx * 0.42f, center = Offset(cx, cy - ry * 1.22f))
            drawCircle(highlight.copy(alpha = 0.28f), radius = rx * 0.18f, center = Offset(cx - rx * 0.1f, cy - ry * 1.32f))
        }
        else -> Unit
    }
}

private fun DrawScope.drawFrontHair(
    style: HairStyle,
    cx: Float,
    cy: Float,
    rx: Float,
    ry: Float,
    hair: Color,
    highlight: Color
) {
    when (style) {
        HairStyle.BUZZ -> {
            val p = Path().apply {
                moveTo(cx - rx * 0.98f, cy - ry * 0.25f)
                quadraticTo(cx - rx * 0.95f, cy - ry * 1.06f, cx, cy - ry * 1.08f)
                quadraticTo(cx + rx * 0.95f, cy - ry * 1.06f, cx + rx * 0.98f, cy - ry * 0.25f)
                quadraticTo(cx, cy - ry * 0.65f, cx - rx * 0.98f, cy - ry * 0.25f)
                close()
            }
            drawPath(p, color = hair.copy(alpha = 0.42f))
        }
        HairStyle.SHORT, HairStyle.CREW -> {
            val topLift = if (style == HairStyle.CREW) 1.24f else 1.15f
            val p = Path().apply {
                moveTo(cx - rx * 1.02f, cy - ry * 0.15f)
                quadraticTo(cx - rx * 1.06f, cy - ry * topLift, cx, cy - ry * topLift)
                quadraticTo(cx + rx * 1.06f, cy - ry * topLift, cx + rx * 1.02f, cy - ry * 0.15f)
                lineTo(cx + rx * 0.88f, cy - ry * 0.48f)
                quadraticTo(cx, cy - ry * 0.66f, cx - rx * 0.88f, cy - ry * 0.48f)
                close()
            }
            drawPath(p, color = hair)
            // Specular wave
            drawPath(
                Path().apply {
                    moveTo(cx - rx * 0.55f, cy - ry * 0.86f)
                    quadraticTo(cx, cy - ry * (topLift - 0.10f), cx + rx * 0.42f, cy - ry * 0.86f)
                },
                color = highlight.copy(alpha = 0.36f),
                style = Stroke(width = rx * 0.08f, cap = StrokeCap.Round)
            )
        }
        HairStyle.FADE -> {
            // Soft faded sides
            val fadeSides = Path().apply {
                moveTo(cx - rx * 1.0f, cy - ry * 0.10f)
                lineTo(cx - rx * 0.95f, cy - ry * 0.72f)
                lineTo(cx + rx * 0.95f, cy - ry * 0.72f)
                lineTo(cx + rx * 1.0f, cy - ry * 0.10f)
                lineTo(cx + rx * 0.88f, cy - ry * 0.42f)
                lineTo(cx - rx * 0.88f, cy - ry * 0.42f)
                close()
            }
            drawPath(fadeSides, color = hair.copy(alpha = 0.34f))
            // Sharp textured top
            val top = Path().apply {
                moveTo(cx - rx * 0.88f, cy - ry * 0.55f)
                quadraticTo(cx - rx * 0.85f, cy - ry * 1.25f, cx, cy - ry * 1.26f)
                quadraticTo(cx + rx * 0.85f, cy - ry * 1.25f, cx + rx * 0.88f, cy - ry * 0.55f)
                lineTo(cx + rx * 0.70f, cy - ry * 0.62f)
                quadraticTo(cx, cy - ry * 0.52f, cx - rx * 0.70f, cy - ry * 0.62f)
                close()
            }
            drawPath(top, color = hair)
            drawPath(
                Path().apply {
                    moveTo(cx - rx * 0.45f, cy - ry * 1.04f)
                    quadraticTo(cx + rx * 0.1f, cy - ry * 1.15f, cx + rx * 0.50f, cy - ry * 0.95f)
                },
                color = highlight.copy(alpha = 0.44f),
                style = Stroke(width = rx * 0.09f, cap = StrokeCap.Round)
            )
        }
        HairStyle.CURLY -> {
            val centers = listOf(-0.72f, -0.42f, -0.14f, 0.16f, 0.46f, 0.72f)
            centers.forEachIndexed { idx, xOff ->
                val yOff = if (idx in 1..4) -0.96f else -0.74f
                drawCircle(
                    color = if (idx % 2 == 0) hair else lerp(hair, highlight, 0.22f),
                    radius = rx * (if (idx in 2..3) 0.36f else 0.30f),
                    center = Offset(cx + xOff * rx, cy + yOff * ry)
                )
            }
            drawOval(hair, Offset(cx - rx * 0.85f, cy - ry * 1.08f), Size(rx * 1.70f, ry * 0.54f))
        }
        HairStyle.AFRO -> {
            drawOval(
                color = hair,
                topLeft = Offset(cx - rx * 1.06f, cy - ry * 1.12f),
                size = Size(rx * 2.12f, ry * 0.65f)
            )
            drawArc(
                color = highlight.copy(alpha = 0.35f),
                startAngle = 200f,
                sweepAngle = 110f,
                useCenter = false,
                topLeft = Offset(cx - rx * 0.95f, cy - ry * 1.48f),
                size = Size(rx * 1.90f, ry * 1.0f),
                style = Stroke(width = rx * 0.10f, cap = StrokeCap.Round)
            )
        }
        HairStyle.DREADS -> {
            drawOval(hair, Offset(cx - rx * 1.02f, cy - ry * 1.12f), Size(rx * 2.04f, ry * 0.66f))
            for (i in -2..2) {
                drawRoundRect(
                    color = if (i % 2 == 0) lerp(hair, highlight, 0.22f) else hair,
                    topLeft = Offset(cx + i * rx * 0.36f - rx * 0.13f, cy - ry * 0.84f),
                    size = Size(rx * 0.26f, ry * 0.56f),
                    cornerRadius = CornerRadius(rx * 0.12f, rx * 0.12f)
                )
            }
        }
        HairStyle.BRAIDS -> {
            drawOval(hair, Offset(cx - rx * 0.96f, cy - ry * 1.08f), Size(rx * 1.92f, ry * 0.58f))
            for (i in -2..2) {
                drawLine(
                    color = highlight.copy(alpha = 0.45f),
                    start = Offset(cx + i * rx * 0.32f, cy - ry * 1.08f),
                    end = Offset(cx + i * rx * 0.36f, cy - ry * 0.55f),
                    strokeWidth = rx * 0.06f,
                    cap = StrokeCap.Round
                )
            }
        }
        HairStyle.BUN -> {
            val p = Path().apply {
                moveTo(cx - rx * 0.98f, cy - ry * 0.30f)
                quadraticTo(cx - rx * 0.94f, cy - ry * 1.08f, cx, cy - ry * 1.12f)
                quadraticTo(cx + rx * 0.94f, cy - ry * 1.08f, cx + rx * 0.98f, cy - ry * 0.30f)
                quadraticTo(cx, cy - ry * 0.62f, cx - rx * 0.98f, cy - ry * 0.30f)
                close()
            }
            drawPath(p, color = hair)
        }
        HairStyle.QUIFF -> {
            val p = Path().apply {
                moveTo(cx - rx * 1.0f, cy - ry * 0.18f)
                lineTo(cx - rx * 0.96f, cy - ry * 0.90f)
                quadraticTo(cx - rx * 0.15f, cy - ry * 1.48f, cx + rx * 0.95f, cy - ry * 0.98f)
                lineTo(cx + rx * 1.0f, cy - ry * 0.22f)
                quadraticTo(cx + rx * 0.2f, cy - ry * 0.72f, cx - rx * 1.0f, cy - ry * 0.18f)
                close()
            }
            drawPath(p, color = hair)
            drawPath(
                Path().apply {
                    moveTo(cx - rx * 0.45f, cy - ry * 1.10f)
                    quadraticTo(cx + rx * 0.15f, cy - ry * 1.32f, cx + rx * 0.65f, cy - ry * 1.00f)
                },
                color = highlight.copy(alpha = 0.50f),
                style = Stroke(width = rx * 0.10f, cap = StrokeCap.Round)
            )
        }
        HairStyle.MOHAWK -> {
            val crest = Path().apply {
                moveTo(cx - rx * 0.38f, cy - ry * 0.55f)
                lineTo(cx - rx * 0.28f, cy - ry * 1.42f)
                quadraticTo(cx, cy - ry * 1.56f, cx + rx * 0.28f, cy - ry * 1.42f)
                lineTo(cx + rx * 0.38f, cy - ry * 0.55f)
                close()
            }
            drawPath(crest, color = hair)
            drawLine(
                color = highlight.copy(alpha = 0.55f),
                start = Offset(cx, cy - ry * 1.42f),
                end = Offset(cx, cy - ry * 0.66f),
                strokeWidth = rx * 0.12f,
                cap = StrokeCap.Round
            )
        }
        HairStyle.MEDIUM -> {
            val p = Path().apply {
                moveTo(cx - rx * 1.08f, cy - ry * 0.10f)
                quadraticTo(cx - rx * 0.90f, cy - ry * 1.24f, cx, cy - ry * 1.20f)
                quadraticTo(cx + rx * 0.90f, cy - ry * 1.24f, cx + rx * 1.08f, cy - ry * 0.10f)
                quadraticTo(cx + rx * 0.42f, cy - ry * 0.68f, cx, cy - ry * 0.46f)
                quadraticTo(cx - rx * 0.42f, cy - ry * 0.68f, cx - rx * 1.08f, cy - ry * 0.10f)
                close()
            }
            drawPath(p, color = hair)
            drawPath(
                Path().apply {
                    moveTo(cx - rx * 0.68f, cy - ry * 0.70f)
                    quadraticTo(cx - rx * 0.18f, cy - ry * 1.02f, cx + rx * 0.62f, cy - ry * 0.76f)
                },
                color = highlight.copy(alpha = 0.42f),
                style = Stroke(width = rx * 0.08f, cap = StrokeCap.Round)
            )
        }
    }
}

private fun DrawScope.drawHeadband(
    style: HeadbandStyle,
    cx: Float,
    cy: Float,
    rx: Float,
    ry: Float,
    color: Color
) {
    when (style) {
        HeadbandStyle.NONE -> Unit
        HeadbandStyle.THIN_BAND -> {
            drawArc(
                color = color,
                startAngle = 192f,
                sweepAngle = 156f,
                useCenter = false,
                topLeft = Offset(cx - rx * 1.04f, cy - ry * 0.68f),
                size = Size(rx * 2.08f, ry * 0.48f),
                style = Stroke(width = (ry * 0.08f).coerceAtLeast(3f), cap = StrokeCap.Round)
            )
        }
        HeadbandStyle.SPORT_BAND -> {
            drawRoundRect(
                color = color,
                topLeft = Offset(cx - rx * 1.02f, cy - ry * 0.66f),
                size = Size(rx * 2.04f, ry * 0.22f),
                cornerRadius = CornerRadius(rx * 0.14f, rx * 0.14f)
            )
            drawLine(
                color = Color.Black.copy(alpha = 0.25f),
                start = Offset(cx - rx * 0.98f, cy - ry * 0.55f),
                end = Offset(cx + rx * 0.98f, cy - ry * 0.55f),
                strokeWidth = 2f
            )
        }
        HeadbandStyle.HEADGEAR -> {
            val helmet = Path().apply {
                moveTo(cx - rx * 1.06f, cy - ry * 0.18f)
                quadraticTo(cx - rx * 1.12f, cy - ry * 1.18f, cx, cy - ry * 1.18f)
                quadraticTo(cx + rx * 1.12f, cy - ry * 1.18f, cx + rx * 1.06f, cy - ry * 0.18f)
                lineTo(cx + rx * 0.96f, cy - ry * 0.48f)
                quadraticTo(cx, cy - ry * 0.68f, cx - rx * 0.96f, cy - ry * 0.48f)
                close()
            }
            drawPath(helmet, color = Color(0xFF171D26))
            drawPath(helmet, color = color.copy(alpha = 0.7f), style = Stroke(width = 3f))
        }
    }
}

private fun DrawScope.drawGlasses(
    style: GlassesStyle,
    cx: Float,
    eyeY: Float,
    spacing: Float,
    headRx: Float,
    accColor: Color
) {
    if (style == GlassesStyle.NONE) return
    val lw = headRx * 0.42f
    val lh = headRx * 0.28f
    val strokeW = (headRx * 0.05f).coerceAtLeast(2f)

    when (style) {
        GlassesStyle.SPORT -> {
            val visor = Path().apply {
                moveTo(cx - headRx * 0.96f, eyeY - lh * 0.62f)
                lineTo(cx + headRx * 0.96f, eyeY - lh * 0.62f)
                lineTo(cx + headRx * 0.86f, eyeY + lh * 0.62f)
                lineTo(cx + headRx * 0.14f, eyeY + lh * 0.40f)
                lineTo(cx - headRx * 0.14f, eyeY + lh * 0.40f)
                lineTo(cx - headRx * 0.86f, eyeY + lh * 0.62f)
                close()
            }
            drawPath(
                visor,
                brush = Brush.linearGradient(
                    colors = listOf(accColor.copy(alpha = 0.65f), Color(0xAA0F172A), accColor.copy(alpha = 0.45f))
                )
            )
            drawPath(visor, color = Color(0xFF0A0E17), style = Stroke(width = strokeW))
        }
        GlassesStyle.ROUND -> {
            listOf(-1f, 1f).forEach { side ->
                drawCircle(
                    color = Color(0x330F172A),
                    radius = lh * 0.82f,
                    center = Offset(cx + side * spacing, eyeY)
                )
                drawCircle(
                    color = Color(0xFFD4AF37),
                    radius = lh * 0.82f,
                    center = Offset(cx + side * spacing, eyeY),
                    style = Stroke(width = strokeW * 0.85f)
                )
            }
            drawLine(
                color = Color(0xFFD4AF37),
                start = Offset(cx - spacing * 0.28f, eyeY),
                end = Offset(cx + spacing * 0.28f, eyeY),
                strokeWidth = strokeW * 0.8f
            )
        }
        GlassesStyle.AVIATOR -> {
            listOf(-1f, 1f).forEach { side ->
                val gx = cx + side * spacing
                drawRoundRect(
                    color = Color(0xAA101828),
                    topLeft = Offset(gx - lw * 0.56f, eyeY - lh * 0.54f),
                    size = Size(lw * 1.12f, lh * 1.24f),
                    cornerRadius = CornerRadius(lh * 0.52f, lh * 0.52f)
                )
                drawRoundRect(
                    color = Color(0xFFE5C158),
                    topLeft = Offset(gx - lw * 0.56f, eyeY - lh * 0.54f),
                    size = Size(lw * 1.12f, lh * 1.24f),
                    cornerRadius = CornerRadius(lh * 0.52f, lh * 0.52f),
                    style = Stroke(width = strokeW * 0.72f)
                )
            }
            drawLine(
                color = Color(0xFFE5C158),
                start = Offset(cx - spacing * 0.42f, eyeY - lh * 0.36f),
                end = Offset(cx + spacing * 0.42f, eyeY - lh * 0.36f),
                strokeWidth = strokeW * 0.72f
            )
        }
        GlassesStyle.NONE -> Unit
    }
}

private fun DrawScope.drawEarrings(
    style: EarringStyle,
    cx: Float,
    headRx: Float,
    lobeY: Float,
    w: Float
) {
    val r = (w * 0.014f).coerceAtLeast(2.2f)
    when (style) {
        EarringStyle.NONE -> Unit
        EarringStyle.GOLD_STUD -> {
            drawCircle(Color(0xFFFFD166), radius = r, center = Offset(cx - headRx * 1.0f, lobeY))
            drawCircle(Color(0xFFFFD166), radius = r, center = Offset(cx + headRx * 1.0f, lobeY))
        }
        EarringStyle.DIAMOND -> {
            drawCircle(Color(0xFFE0F2FE), radius = r * 1.15f, center = Offset(cx - headRx * 1.0f, lobeY))
            drawCircle(Color(0xFFE0F2FE), radius = r * 1.15f, center = Offset(cx + headRx * 1.0f, lobeY))
        }
        EarringStyle.HOOPS -> {
            drawCircle(Color(0xFFFFD166), radius = r * 1.6f, center = Offset(cx - headRx * 1.02f, lobeY + r * 1.1f), style = Stroke(width = r * 0.65f))
            drawCircle(Color(0xFFFFD166), radius = r * 1.6f, center = Offset(cx + headRx * 1.02f, lobeY + r * 1.1f), style = Stroke(width = r * 0.65f))
        }
    }
}

private fun DrawScope.drawTattoo(style: TattooStyle, x: Float, y: Float, r: Float) {
    val ink = Color(0xAA111827)
    when (style) {
        TattooStyle.NONE -> Unit
        TattooStyle.STAR -> {
            val p = Path().apply {
                moveTo(x, y - r)
                lineTo(x + r * 0.3f, y - r * 0.3f)
                lineTo(x + r, y)
                lineTo(x + r * 0.3f, y + r * 0.3f)
                lineTo(x, y + r)
                lineTo(x - r * 0.3f, y + r * 0.3f)
                lineTo(x - r, y)
                lineTo(x - r * 0.3f, y - r * 0.3f)
                close()
            }
            drawPath(p, color = ink)
        }
        TattooStyle.BOLT -> {
            val p = Path().apply {
                moveTo(x + r * 0.2f, y - r)
                lineTo(x - r * 0.55f, y + r * 0.08f)
                lineTo(x + r * 0.05f, y + r * 0.08f)
                lineTo(x - r * 0.25f, y + r)
                lineTo(x + r * 0.55f, y - r * 0.1f)
                lineTo(x - r * 0.05f, y - r * 0.1f)
                close()
            }
            drawPath(p, color = ink)
        }
        TattooStyle.FLAME -> {
            val p = Path().apply {
                moveTo(x, y - r)
                quadraticTo(x + r * 0.85f, y + r * 0.1f, x, y + r)
                quadraticTo(x - r * 0.85f, y + r * 0.1f, x, y - r)
                close()
            }
            drawPath(p, color = ink)
        }
    }
}
