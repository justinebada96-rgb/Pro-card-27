package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.SportsSoccer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.PlayerEntity
import com.example.data.model.StatArchetype
import com.example.data.model.StatArchetypes
import com.example.ui.components.ClubCrestCanvas
import com.example.ui.components.UltimatePlayerCard
import com.example.ui.theme.BarlowCondensedFamily
import com.example.ui.theme.BorderGlass
import com.example.ui.theme.BroadcastCyan
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.MidnightTunnel
import com.example.ui.theme.MistGrey
import com.example.ui.theme.ObsidianPitch
import com.example.ui.theme.PitchVolt
import com.example.ui.theme.SlateDugout
import com.example.ui.theme.TrophyGold

@Composable
fun HubScreen(
    draftPlayer: PlayerEntity,
    savedPlayers: List<PlayerEntity>,
    onStartNew: (StatArchetype?) -> Unit,
    onOpenStudio: () -> Unit,
    onOpenClubs: () -> Unit,
    onSelectSavedPlayer: (PlayerEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_stadium_tunnel_1798567722691)
    } else null

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianPitch),
        contentPadding = PaddingValues(bottom = 100.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Dramatic Floodlit Hero Banner with overlapping Live Card preview
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
                    .height(290.dp)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .clip(RoundedCornerShape(26.dp))
                    .border(1.dp, BorderGlass.copy(alpha = 0.8f), RoundedCornerShape(26.dp))
            ) {
                AsyncImage(
                    model = R.drawable.img_stadium_tunnel_1798567722691,
                    contentDescription = stringResource(R.string.cd_stadium_banner),
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                // Dark broadcast readability scrim
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    ObsidianPitch.copy(alpha = 0.94f),
                                    ObsidianPitch.copy(alpha = 0.72f),
                                    ObsidianPitch.copy(alpha = 0.35f)
                                )
                            )
                        )
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, ObsidianPitch.copy(alpha = 0.86f))
                            )
                        )
                )

                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(PitchVolt.copy(alpha = 0.16f))
                                .border(1.dp, PitchVolt.copy(alpha = 0.5f), RoundedCornerShape(50))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.hub_eyebrow),
                                style = MaterialTheme.typography.labelMedium,
                                color = PitchVolt
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = stringResource(R.string.hub_title),
                            fontFamily = BarlowCondensedFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 36.sp,
                            lineHeight = 36.sp,
                            color = ChalkWhite
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = stringResource(R.string.hub_subtitle),
                            style = MaterialTheme.typography.bodySmall,
                            color = MistGrey,
                            maxLines = 3
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = onOpenStudio,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = PitchVolt,
                                    contentColor = ObsidianPitch
                                ),
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("hub_create_button")
                            ) {
                                Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Studio", fontWeight = FontWeight.Bold)
                            }
                            OutlinedButton(
                                onClick = onOpenClubs,
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("hub_clubs_button")
                            ) {
                                Icon(Icons.Rounded.Shield, contentDescription = null, modifier = Modifier.size(16.dp), tint = TrophyGold)
                                Spacer(Modifier.width(4.dp))
                                Text("Clubs", color = ChalkWhite)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    // Overlapping live card preview
                    UltimatePlayerCard(
                        player = draftPlayer,
                        compact = true,
                        modifier = Modifier
                            .width(126.dp)
                            .clickable(onClick = onOpenStudio)
                            .testTag("hub_draft_card")
                    )
                }
            }
        }

        // Quick Metrics strip
        item {
            val uniqueClubs = savedPlayers.map { it.clubId }.toSet().size
            val bestOvr = savedPlayers.maxOfOrNull { it.overall } ?: draftPlayer.overall
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MetricTile(
                    label = "CARTES",
                    value = "${savedPlayers.size}",
                    accent = PitchVolt,
                    modifier = Modifier.weight(1f)
                )
                MetricTile(
                    label = "TOP GEN",
                    value = "$bestOvr",
                    accent = TrophyGold,
                    modifier = Modifier.weight(1f)
                )
                MetricTile(
                    label = "CLUBS",
                    value = "$uniqueClubs / 42",
                    accent = BroadcastCyan,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Saved Player Cards Section
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
                    .padding(start = 16.dp, end = 16.dp, top = 18.dp, bottom = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.hub_saved_title).uppercase(),
                    style = MaterialTheme.typography.headlineMedium,
                    color = ChalkWhite
                )
                Text(
                    text = "${savedPlayers.size} enregistrée(s)",
                    style = MaterialTheme.typography.labelSmall,
                    color = MistGrey
                )
            }
        }

        if (savedPlayers.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 820.dp)
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .background(MidnightTunnel)
                        .border(1.dp, BorderGlass, RoundedCornerShape(22.dp))
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Rounded.SportsSoccer,
                        contentDescription = null,
                        tint = PitchVolt,
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = stringResource(R.string.hub_empty_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = ChalkWhite
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.hub_empty_tip),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MistGrey
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = { onStartNew(null) },
                        colors = ButtonDefaults.buttonColors(containerColor = PitchVolt, contentColor = ObsidianPitch),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("empty_create_first_button")
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Créer mon premier joueur", fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 820.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(savedPlayers, key = { it.id }) { player ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .width(136.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { onSelectSavedPlayer(player) }
                                .padding(vertical = 4.dp)
                                .testTag("saved_player_card_${player.id}")
                        ) {
                            UltimatePlayerCard(
                                player = player,
                                compact = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                ClubCrestCanvas(club = player.club, size = 18.dp, showCode = false)
                                Text(
                                    text = player.displayName,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ChalkWhite,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // Quick-start Archetypes
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
                    .padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = TrophyGold, modifier = Modifier.size(20.dp))
                Text(
                    text = stringResource(R.string.hub_archetypes_title).uppercase(),
                    style = MaterialTheme.typography.headlineMedium,
                    color = ChalkWhite
                )
            }
        }

        items(StatArchetypes.all.chunked(2)) { pair ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
                    .padding(horizontal = 16.dp, vertical = 5.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                pair.forEach { arch ->
                    ArchetypeQuickCard(
                        archetype = arch,
                        onClick = { onStartNew(arch) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (pair.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun MetricTile(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(MidnightTunnel)
            .border(1.dp, BorderGlass.copy(alpha = 0.7f), RoundedCornerShape(16.dp))
            .padding(vertical = 12.dp, horizontal = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontFamily = BarlowCondensedFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color = accent
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MistGrey
        )
    }
}

@Composable
private fun ArchetypeQuickCard(
    archetype: StatArchetype,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(SlateDugout, MidnightTunnel)
                )
            )
            .border(1.dp, BorderGlass, RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .padding(14.dp)
            .testTag("archetype_${archetype.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(PitchVolt.copy(alpha = 0.16f))
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            ) {
                Text(
                    text = archetype.position.code,
                    style = MaterialTheme.typography.labelMedium,
                    color = PitchVolt
                )
            }
            Text(
                text = "VIT ${archetype.pace}",
                style = MaterialTheme.typography.labelSmall,
                color = MistGrey
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = archetype.label,
            style = MaterialTheme.typography.titleMedium,
            color = ChalkWhite
        )
        Text(
            text = archetype.position.label,
            style = MaterialTheme.typography.bodySmall,
            color = MistGrey
        )
    }
}
