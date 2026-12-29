package com.example.ui.components

import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.CardTier
import com.example.data.model.PlayerEntity
import com.example.ui.theme.BarlowCondensedFamily
import com.example.ui.theme.BronzeAccent
import com.example.ui.theme.BronzeMid
import com.example.ui.theme.BronzeTop
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldMid
import com.example.ui.theme.GoldTop
import com.example.ui.theme.HeroAccent
import com.example.ui.theme.HeroMid
import com.example.ui.theme.HeroTop
import com.example.ui.theme.IconAccent
import com.example.ui.theme.IconMid
import com.example.ui.theme.IconTop
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.ui.theme.SilverAccent
import com.example.ui.theme.SilverMid
import com.example.ui.theme.SilverTop
import com.example.ui.theme.StarAccent
import com.example.ui.theme.StarMid
import com.example.ui.theme.StarTop

private val PlayerCardShieldShape = GenericShape { size, _ ->
    val w = size.width
    val h = size.height
    moveTo(w * 0.5f, 0f)
    lineTo(w * 0.90f, h * 0.055f)
    lineTo(w, h * 0.14f)
    lineTo(w, h * 0.84f)
    lineTo(w * 0.84f, h * 0.94f)
    lineTo(w * 0.5f, h)
    lineTo(w * 0.16f, h * 0.94f)
    lineTo(0f, h * 0.84f)
    lineTo(0f, h * 0.14f)
    lineTo(w * 0.10f, h * 0.055f)
    close()
}

private data class CardPalette(
    val top: Color,
    val mid: Color,
    val accent: Color,
    val ink: Color,
    val label: Color
)

private fun paletteFor(tier: CardTier): CardPalette = when (tier) {
    CardTier.BRONZE -> CardPalette(BronzeTop, BronzeMid, BronzeAccent, Color(0xFFFFF5E8), BronzeAccent)
    CardTier.SILVER -> CardPalette(SilverTop, SilverMid, SilverAccent, Color(0xFFF8FAFC), SilverAccent)
    CardTier.GOLD -> CardPalette(GoldTop, GoldMid, GoldAccent, Color(0xFF1F1604), Color(0xFF2B1E05))
    CardTier.STAR -> CardPalette(StarTop, StarMid, StarAccent, Color(0xFFF8FAFC), StarAccent)
    CardTier.HERO -> CardPalette(HeroTop, HeroMid, HeroAccent, Color(0xFFFFF8E6), HeroAccent)
    CardTier.ICON, CardTier.AUTO -> CardPalette(IconTop, IconMid, IconAccent, Color(0xFF1E1A0F), Color(0xFF362E18))
}

@Composable
fun UltimatePlayerCard(
    player: PlayerEntity,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val tier = player.resolvedCardTier
    val palette = paletteFor(tier)
    val animatedOvr by animateIntAsState(
        targetValue = player.overall,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 360f),
        label = "ovr_anim"
    )
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_card_hologram_1798567721635)
    } else null

    Box(
        modifier = modifier
            .aspectRatio(0.71f)
            .clip(PlayerCardShieldShape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(palette.top, palette.mid, palette.top.copy(alpha = 0.88f))
                )
            )
            .border(width = if (compact) 1.5.dp else 2.2.dp, color = palette.accent.copy(alpha = 0.9f), shape = PlayerCardShieldShape)
    ) {
        // Subtle hologram weave texture
        AsyncImage(
            model = R.drawable.img_card_hologram_1798567721635,
            contentDescription = null,
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .alpha(if (tier == CardTier.ICON || tier == CardTier.GOLD) 0.16f else 0.34f)
        )

        // Diagonal glossy sheen
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.25f),
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.22f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = if (compact) 8.dp else 14.dp, vertical = if (compact) 10.dp else 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top section: OVR + POS + Flag + Club left, Portrait right
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.56f)
            ) {
                // Player custom portrait occupying center-right
                PlayerAvatarCanvas(
                    player = player,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = if (compact) 20.dp else 32.dp, top = 4.dp)
                )

                // Left rating column
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(if (compact) 1.dp else 2.dp),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(top = if (compact) 2.dp else 6.dp)
                ) {
                    Text(
                        text = "$animatedOvr",
                        color = palette.ink,
                        fontFamily = BarlowCondensedFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = if (compact) 25.sp else 40.sp,
                        lineHeight = if (compact) 25.sp else 38.sp
                    )
                    Text(
                        text = player.position.code,
                        color = palette.ink.copy(alpha = 0.92f),
                        fontFamily = BarlowCondensedFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = if (compact) 11.sp else 17.sp,
                        lineHeight = if (compact) 11.sp else 17.sp
                    )
                    Spacer(modifier = Modifier.height(if (compact) 2.dp else 4.dp))
                    Text(
                        text = player.nation.flag,
                        fontSize = if (compact) 11.sp else 16.sp
                    )
                    Spacer(modifier = Modifier.height(if (compact) 1.dp else 2.dp))
                    ClubCrestCanvas(
                        club = player.club,
                        size = if (compact) 18.dp else 28.dp,
                        showCode = false
                    )
                }
            }

            // Name bar
            HorizontalDivider(
                thickness = 1.dp,
                color = palette.ink.copy(alpha = 0.30f),
                modifier = Modifier.fillMaxWidth(0.92f)
            )
            Text(
                text = player.cardShortName,
                color = palette.ink,
                fontFamily = BarlowCondensedFamily,
                fontWeight = FontWeight.Bold,
                fontSize = if (compact) 14.sp else 23.sp,
                letterSpacing = 0.8.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = if (compact) 2.dp else 4.dp)
            )
            HorizontalDivider(
                thickness = 1.dp,
                color = palette.ink.copy(alpha = 0.30f),
                modifier = Modifier.fillMaxWidth(0.84f)
            )

            Spacer(modifier = Modifier.height(if (compact) 3.dp else 6.dp))

            // 6 Face Stats Grid
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.28f),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(if (compact) 0.dp else 2.dp)
                ) {
                    StatPair("VIT", player.pace, palette.ink, palette.label, compact)
                    StatPair("TIR", player.shooting, palette.ink, palette.label, compact)
                    StatPair("PAS", player.passing, palette.ink, palette.label, compact)
                }
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(if (compact) 30.dp else 54.dp)
                        .background(palette.ink.copy(alpha = 0.28f))
                )
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(if (compact) 0.dp else 2.dp)
                ) {
                    StatPair("DRI", player.dribbling, palette.ink, palette.label, compact)
                    StatPair("DEF", player.defending, palette.ink, palette.label, compact)
                    StatPair("PHY", player.physical, palette.ink, palette.label, compact)
                }
            }

            if (!compact) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 2.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color.Black.copy(alpha = 0.28f))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "#${player.jerseyNumber} • ${player.club.shortCode}",
                            color = Color.White,
                            fontFamily = PlusJakartaSansFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(palette.accent.copy(alpha = 0.22f))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = tier.label.uppercase(),
                            color = if (tier == CardTier.GOLD || tier == CardTier.ICON) palette.ink else palette.accent,
                            fontFamily = BarlowCondensedFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatPair(
    label: String,
    value: Int,
    inkColor: Color,
    labelColor: Color,
    compact: Boolean
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(if (compact) 3.dp else 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$value",
            color = inkColor,
            fontFamily = BarlowCondensedFamily,
            fontWeight = FontWeight.Bold,
            fontSize = if (compact) 11.sp else 18.sp,
            lineHeight = if (compact) 12.sp else 18.sp
        )
        Text(
            text = label,
            color = labelColor.copy(alpha = 0.9f),
            fontFamily = BarlowCondensedFamily,
            fontWeight = FontWeight.Bold,
            fontSize = if (compact) 9.sp else 14.sp,
            lineHeight = if (compact) 11.sp else 15.sp
        )
    }
}
