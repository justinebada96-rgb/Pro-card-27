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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stadium
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.Club
import com.example.data.model.RealClubsCatalog
import com.example.ui.components.ClubCrestCanvas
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
fun ClubsScreen(
    assignedClubId: String,
    selectedLeagueId: String?,
    searchQuery: String,
    onSelectLeague: (String?) -> Unit,
    onSearchChange: (String) -> Unit,
    onAssignClub: (Club) -> Unit,
    onGoToStudio: () -> Unit,
    modifier: Modifier = Modifier
) {
    val currentClub = RealClubsCatalog.byId(assignedClubId)
    val filteredClubs = remember(selectedLeagueId, searchQuery) {
        RealClubsCatalog.byLeague(selectedLeagueId).filter { club ->
            searchQuery.isBlank() ||
                club.name.contains(searchQuery, ignoreCase = true) ||
                club.city.contains(searchQuery, ignoreCase = true) ||
                club.shortCode.contains(searchQuery, ignoreCase = true) ||
                club.stadium.contains(searchQuery, ignoreCase = true)
        }
    }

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
                Text(
                    text = stringResource(R.string.clubs_title).uppercase(),
                    style = MaterialTheme.typography.displaySmall,
                    color = ChalkWhite
                )

                // Current Assigned Club Banner
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(currentClub.primaryColor.copy(alpha = 0.42f), MidnightTunnel)
                            )
                        )
                        .border(1.5.dp, PitchVolt.copy(alpha = 0.6f), RoundedCornerShape(22.dp))
                        .clickable(onClick = onGoToStudio)
                        .padding(14.dp)
                        .testTag("current_club_banner"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    ClubCrestCanvas(club = currentClub, size = 54.dp)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.clubs_current_label),
                            style = MaterialTheme.typography.labelSmall,
                            color = PitchVolt
                        )
                        Text(
                            text = currentClub.name,
                            style = MaterialTheme.typography.titleLarge,
                            color = ChalkWhite,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Rounded.Stadium, contentDescription = null, tint = MistGrey, modifier = Modifier.size(14.dp))
                            Text(
                                text = "${currentClub.stadium} • ${currentClub.league.name}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MistGrey,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "${currentClub.rating}",
                            fontFamily = BarlowCondensedFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 28.sp,
                            color = ChalkWhite
                        )
                        Text(
                            text = "Voir Studio →",
                            style = MaterialTheme.typography.labelSmall,
                            color = PitchVolt
                        )
                    }
                }

                // Search bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchChange,
                    placeholder = { Text(stringResource(R.string.clubs_search_hint), color = MistGrey) },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = MistGrey) },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PitchVolt,
                        unfocusedBorderColor = BorderGlass,
                        focusedTextColor = ChalkWhite,
                        unfocusedTextColor = ChalkWhite,
                        cursorColor = PitchVolt,
                        focusedContainerColor = MidnightTunnel,
                        unfocusedContainerColor = MidnightTunnel
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("club_search_input")
                )

                // League filter chips
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        LeagueChip(
                            label = "🌍 ${stringResource(R.string.clubs_all_leagues)} (${RealClubsCatalog.clubs.size})",
                            selected = selectedLeagueId == null,
                            accent = PitchVolt,
                            onClick = { onSelectLeague(null) },
                            tag = "league_filter_all"
                        )
                    }
                    items(RealClubsCatalog.leagues, key = { it.id }) { league ->
                        LeagueChip(
                            label = "${league.flag} ${league.name}",
                            selected = selectedLeagueId == league.id,
                            accent = league.accent,
                            onClick = { onSelectLeague(league.id) },
                            tag = "league_filter_${league.id}"
                        )
                    }
                }
            }
        }

        items(filteredClubs, key = { it.id }) { club ->
            ClubListCard(
                club = club,
                isAssigned = club.id == assignedClubId,
                onAssign = { onAssignClub(club) },
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
                    .padding(horizontal = 16.dp, vertical = 5.dp)
            )
        }

        if (filteredClubs.isEmpty()) {
            item {
                Text(
                    text = "Aucun club trouvé pour « $searchQuery »",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MistGrey,
                    modifier = Modifier.padding(32.dp)
                )
            }
        }
    }
}

@Composable
private fun LeagueChip(
    label: String,
    selected: Boolean,
    accent: Color,
    onClick: () -> Unit,
    tag: String
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .height(48.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(if (selected) accent.copy(alpha = 0.20f) else MidnightTunnel)
            .border(
                width = if (selected) 1.5.dp else 1.dp,
                color = if (selected) accent else BorderGlass,
                shape = RoundedCornerShape(14.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp)
            .testTag(tag)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) ChalkWhite else MistGrey
        )
    }
}

@Composable
private fun ClubListCard(
    club: Club,
    isAssigned: Boolean,
    onAssign: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (isAssigned) SlateDugout else MidnightTunnel)
            .border(
                width = if (isAssigned) 1.5.dp else 1.dp,
                color = if (isAssigned) PitchVolt else BorderGlass.copy(alpha = 0.75f),
                shape = RoundedCornerShape(20.dp)
            )
            .clickable(onClick = onAssign)
            .padding(14.dp)
            .testTag("club_card_${club.id}"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ClubCrestCanvas(club = club, size = 48.dp)

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = club.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = ChalkWhite,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false)
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Star, contentDescription = null, tint = TrophyGold, modifier = Modifier.size(13.dp))
                    Text("${club.stars}", style = MaterialTheme.typography.labelSmall, color = TrophyGold)
                }
            }

            Text(
                text = "${club.league.flag} ${club.league.name} • ${club.city}",
                style = MaterialTheme.typography.bodySmall,
                color = MistGrey,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                MiniRatingTag("ATT", club.attack, PitchVolt)
                MiniRatingTag("MIL", club.midfield, BroadcastCyan)
                MiniRatingTag("DEF", club.defense, TrophyGold)
                // Kit color swatches preview
                Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                    Box(Modifier.size(10.dp).clip(RoundedCornerShape(3.dp)).background(club.primaryColor).border(0.5.dp, Color.White.copy(alpha = 0.4f), RoundedCornerShape(3.dp)))
                    Box(Modifier.size(10.dp).clip(RoundedCornerShape(3.dp)).background(club.secondaryColor).border(0.5.dp, Color.White.copy(alpha = 0.4f), RoundedCornerShape(3.dp)))
                }
            }
        }

        if (isAssigned) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(PitchVolt.copy(alpha = 0.16f))
                    .padding(horizontal = 10.dp, vertical = 8.dp)
            ) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = PitchVolt, modifier = Modifier.size(16.dp))
                Text(
                    text = stringResource(R.string.clubs_assigned_badge),
                    style = MaterialTheme.typography.labelMedium,
                    color = PitchVolt
                )
            }
        } else {
            Button(
                onClick = onAssign,
                colors = ButtonDefaults.buttonColors(containerColor = PitchVolt, contentColor = ObsidianPitch),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("assign_club_${club.id}")
            ) {
                Text("Signer", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun MiniRatingTag(label: String, value: Int, color: Color) {
    Row(horizontalArrangement = Arrangement.spacedBy(2.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MistGrey)
        Text(
            text = "$value",
            fontFamily = BarlowCondensedFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            color = color
        )
    }
}
