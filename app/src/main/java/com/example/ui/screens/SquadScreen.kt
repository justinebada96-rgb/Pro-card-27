package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.PlayerEntity
import com.example.data.model.PlayerPosition
import com.example.ui.components.ClubCrestCanvas
import com.example.ui.components.PlayerAvatarCanvas
import com.example.ui.components.sharePlayerSummary
import com.example.ui.theme.BarlowCondensedFamily
import com.example.ui.theme.BorderGlass
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.EmeraldTurfDark
import com.example.ui.theme.EmeraldTurfLight
import com.example.ui.theme.MidnightTunnel
import com.example.ui.theme.MistGrey
import com.example.ui.theme.ObsidianPitch
import com.example.ui.theme.PitchVolt
import com.example.ui.theme.TrophyGold
import kotlin.math.roundToInt

private val Formations = listOf("4-3-3", "4-4-2", "3-5-2")

@Composable
fun SquadScreen(
    activeDraft: PlayerEntity,
    savedPlayers: List<PlayerEntity>,
    onSelectPlayer: (PlayerEntity) -> Unit,
    onEditPlayer: (PlayerEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var formation by remember { mutableStateOf("4-3-3") }
    val roster = if (savedPlayers.isNotEmpty()) savedPlayers else listOf(activeDraft)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianPitch),
        contentPadding = PaddingValues(bottom = 100.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.squad_title).uppercase(),
                        style = MaterialTheme.typography.displaySmall,
                        color = ChalkWhite
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Formations.forEach { f ->
                            val selected = f == formation
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .height(48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (selected) PitchVolt else MidnightTunnel)
                                    .border(1.dp, if (selected) PitchVolt else BorderGlass, RoundedCornerShape(12.dp))
                                    .clickable { formation = f }
                                    .padding(horizontal = 12.dp)
                                    .testTag("formation_$f")
                            ) {
                                Text(
                                    text = f,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (selected) ObsidianPitch else ChalkWhite
                                )
                            }
                        }
                    }
                }

                // Tactical Pitch View showing active player on real grass
                TacticalPitchCard(
                    highlightedPlayer = activeDraft,
                    formation = formation,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (savedPlayers.isEmpty()) "JOUEUR ACTIF (BROUILLON)" else "EFFECTIF (${savedPlayers.size})",
                    style = MaterialTheme.typography.headlineMedium,
                    color = ChalkWhite
                )
                Text(
                    text = "Moy. GEN : ${roster.map { it.overall }.average().roundToInt()}",
                    style = MaterialTheme.typography.labelLarge,
                    color = TrophyGold
                )
            }
        }

        items(roster, key = { "${it.id}_${it.cardShortName}" }) { player ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
                    .padding(horizontal = 16.dp, vertical = 5.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(MidnightTunnel)
                    .border(1.dp, BorderGlass, RoundedCornerShape(18.dp))
                    .clickable { onSelectPlayer(player) }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(player.club.primaryColor.copy(alpha = 0.25f))
                        .border(1.5.dp, PitchVolt.copy(alpha = 0.6f), CircleShape)
                ) {
                    PlayerAvatarCanvas(player = player, modifier = Modifier.fillMaxSize())
                }
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "${player.overall}",
                            fontFamily = BarlowCondensedFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                            color = PitchVolt
                        )
                        Text(
                            text = player.position.code,
                            style = MaterialTheme.typography.labelMedium,
                            color = TrophyGold
                        )
                        Text(
                            text = player.displayName,
                            style = MaterialTheme.typography.titleMedium,
                            color = ChalkWhite,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        ClubCrestCanvas(club = player.club, size = 18.dp, showCode = false)
                        Text(
                            text = "${player.club.name} • #${player.jerseyNumber}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MistGrey,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                IconButton(onClick = { onEditPlayer(player) }) {
                    Icon(Icons.Rounded.Edit, contentDescription = stringResource(R.string.squad_edit), tint = ChalkWhite)
                }
                IconButton(onClick = { sharePlayerSummary(context, player) }) {
                    Icon(Icons.Rounded.Share, contentDescription = stringResource(R.string.squad_share), tint = PitchVolt)
                }
            }
        }
    }
}

@Composable
private fun TacticalPitchCard(
    highlightedPlayer: PlayerEntity,
    formation: String,
    modifier: Modifier = Modifier
) {
    val lineDots = when (formation) {
        "4-4-2" -> listOf(
            0.35f to 0.17f, 0.65f to 0.17f,
            0.18f to 0.44f, 0.39f to 0.44f, 0.61f to 0.44f, 0.82f to 0.44f,
            0.18f to 0.72f, 0.39f to 0.74f, 0.61f to 0.74f, 0.82f to 0.72f,
            0.50f to 0.90f
        )
        "3-5-2" -> listOf(
            0.36f to 0.17f, 0.64f to 0.17f,
            0.15f to 0.42f, 0.33f to 0.45f, 0.50f to 0.38f, 0.67f to 0.45f, 0.85f to 0.42f,
            0.28f to 0.72f, 0.50f to 0.74f, 0.72f to 0.72f,
            0.50f to 0.90f
        )
        else -> listOf(
            0.22f to 0.21f, 0.50f to 0.16f, 0.78f to 0.21f,
            0.28f to 0.45f, 0.50f to 0.49f, 0.72f to 0.45f,
            0.18f to 0.72f, 0.39f to 0.75f, 0.61f to 0.75f, 0.82f to 0.72f,
            0.50f to 0.90f
        )
    }

    val heroIndex = when (highlightedPlayer.position) {
        PlayerPosition.ST -> 1
        PlayerPosition.LW -> 0
        PlayerPosition.RW -> 2
        PlayerPosition.CAM, PlayerPosition.CM, PlayerPosition.CDM -> 4
        PlayerPosition.LB -> 6
        PlayerPosition.CB -> 7
        PlayerPosition.RB -> 9
        PlayerPosition.GK -> 10
    }.coerceIn(0, lineDots.lastIndex)

    Box(
        modifier = modifier
            .aspectRatio(1.15f)
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.verticalGradient(listOf(EmeraldTurfLight, EmeraldTurfDark))
            )
            .border(1.5.dp, BorderGlass, RoundedCornerShape(24.dp))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val lineColor = Color.White.copy(alpha = 0.28f)

            // Mowed grass stripes
            val stripeH = h / 8f
            for (i in 0 until 8 step 2) {
                drawRect(Color.Black.copy(alpha = 0.08f), Offset(0f, i * stripeH), Size(w, stripeH))
            }
            // Pitch outline & halfway line
            drawRect(lineColor, Offset(w * 0.05f, h * 0.04f), Size(w * 0.90f, h * 0.92f), style = Stroke(2.5f))
            drawLine(lineColor, Offset(w * 0.05f, h * 0.50f), Offset(w * 0.95f, h * 0.50f), strokeWidth = 2.5f)
            drawCircle(lineColor, radius = w * 0.12f, center = Offset(w * 0.5f, h * 0.50f), style = Stroke(2.5f))
            // Top & bottom penalty boxes
            drawRect(lineColor, Offset(w * 0.27f, h * 0.04f), Size(w * 0.46f, h * 0.17f), style = Stroke(2.5f))
            drawRect(lineColor, Offset(w * 0.27f, h * 0.79f), Size(w * 0.46f, h * 0.17f), style = Stroke(2.5f))

            // Teammate dots
            lineDots.forEachIndexed { idx, (fx, fy) ->
                if (idx != heroIndex) {
                    drawCircle(highlightedPlayer.club.primaryColor, radius = 14f, center = Offset(w * fx, h * fy))
                    drawCircle(Color.White.copy(alpha = 0.85f), radius = 14f, center = Offset(w * fx, h * fy), style = Stroke(2.5f))
                }
            }
        }

        // Highlighted Custom Player Pin
        val (hx, hy) = lineDots[heroIndex]
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            androidx.compose.foundation.layout.BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val pinSize = 54.dp
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.offset {
                        IntOffset(
                            x = (maxWidth.toPx() * hx - pinSize.toPx() / 2f).roundToInt(),
                            y = (maxHeight.toPx() * hy - pinSize.toPx() / 2f).roundToInt()
                        )
                    }
                ) {
                    Box(
                        modifier = Modifier
                            .size(pinSize)
                            .clip(CircleShape)
                            .background(ObsidianPitch.copy(alpha = 0.9f))
                            .border(2.5.dp, PitchVolt, CircleShape)
                    ) {
                        PlayerAvatarCanvas(player = highlightedPlayer, modifier = Modifier.fillMaxSize())
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(PitchVolt)
                            .padding(horizontal = 6.dp, vertical = 1.dp)
                    ) {
                        Text(
                            text = "${highlightedPlayer.overall} ${highlightedPlayer.position.code}",
                            fontFamily = BarlowCondensedFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = ObsidianPitch
                        )
                    }
                }
            }
        }

        // Formation + Club watermark pill
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(12.dp)
                .clip(RoundedCornerShape(50))
                .background(ObsidianPitch.copy(alpha = 0.72f))
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            ClubCrestCanvas(club = highlightedPlayer.club, size = 18.dp, showCode = false)
            Text(
                text = "${highlightedPlayer.club.shortCode} • $formation",
                style = MaterialTheme.typography.labelMedium,
                color = ChalkWhite
            )
        }
    }
}
