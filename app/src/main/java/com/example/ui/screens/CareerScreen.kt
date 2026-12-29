package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.FitnessCenter
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SportsSoccer
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.model.CareerCatalog
import com.example.data.model.CareerModeType
import com.example.data.model.CareerStateEntity
import com.example.data.model.Club
import com.example.data.model.ManagerSigningTarget
import com.example.data.model.ManagerTactic
import com.example.data.model.MomentChoice
import com.example.data.model.PlayerEntity
import com.example.data.model.RealClubsCatalog
import com.example.data.model.StreetStage
import com.example.data.model.TrainingFocus
import com.example.ui.components.ClubCrestCanvas
import com.example.ui.components.PlayerAvatarCanvas
import com.example.ui.theme.BarlowCondensedFamily
import com.example.ui.theme.BorderGlass
import com.example.ui.theme.BroadcastCyan
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.HeroTop
import com.example.ui.theme.MatchCoral
import com.example.ui.theme.MidnightTunnel
import com.example.ui.theme.MistGrey
import com.example.ui.theme.ObsidianPitch
import com.example.ui.theme.PitchVolt
import com.example.ui.theme.SlateDugout
import com.example.ui.theme.TrophyGold
import com.example.ui.viewmodel.ActiveKeyMoment

@Composable
fun CareerScreen(
    player: PlayerEntity,
    career: CareerStateEntity,
    activeKeyMoment: ActiveKeyMoment?,
    onSelectMode: (CareerModeType) -> Unit,
    onSelectTraining: (TrainingFocus) -> Unit,
    onRunTraining: () -> Unit,
    onLaunchMatch: () -> Unit,
    onResolveKeyMoment: (MomentChoice) -> Unit,
    onDismissKeyMoment: () -> Unit,
    onAcceptTransfer: (Club) -> Unit,
    onSelectTactic: (ManagerTactic) -> Unit,
    onSimulateManagerMatch: () -> Unit,
    onSignTarget: (ManagerSigningTarget) -> Unit,
    onStreetChoice: (Boolean) -> Unit,
    onResetStreetRun: () -> Unit,
    onOpenClubs: () -> Unit,
    modifier: Modifier = Modifier
) {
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
                    text = "MODES CARRIÈRE",
                    style = MaterialTheme.typography.displaySmall,
                    color = ChalkWhite
                )

                // 3 Mode Cards Selector
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(CareerModeType.entries) { mode ->
                        val selected = mode == career.selectedMode
                        val accent = when (mode) {
                            CareerModeType.PLAYER -> PitchVolt
                            CareerModeType.MANAGER -> BroadcastCyan
                            CareerModeType.STREET_LEGEND -> TrophyGold
                        }
                        Column(
                            modifier = Modifier
                                .width(195.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(
                                    if (selected) Brush.linearGradient(listOf(accent.copy(alpha = 0.24f), MidnightTunnel))
                                    else Brush.linearGradient(listOf(MidnightTunnel, MidnightTunnel))
                                )
                                .border(
                                    width = if (selected) 2.dp else 1.dp,
                                    color = if (selected) accent else BorderGlass,
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .clickable { onSelectMode(mode) }
                                .padding(14.dp)
                                .testTag("career_mode_${mode.id}"),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(accent.copy(alpha = 0.16f))
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(mode.badge, style = MaterialTheme.typography.labelSmall, color = accent)
                            }
                            Text(mode.title, style = MaterialTheme.typography.titleMedium, color = ChalkWhite)
                            Text(
                                text = mode.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MistGrey,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        item {
            AnimatedContent(
                targetState = career.selectedMode,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "career_mode_content",
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
                    .padding(horizontal = 16.dp)
            ) { mode ->
                when (mode) {
                    CareerModeType.PLAYER -> PlayerCareerPanel(
                        player = player,
                        career = career,
                        onSelectTraining = onSelectTraining,
                        onRunTraining = onRunTraining,
                        onLaunchMatch = onLaunchMatch,
                        onAcceptTransfer = onAcceptTransfer
                    )
                    CareerModeType.MANAGER -> ManagerCareerPanel(
                        career = career,
                        onSelectTactic = onSelectTactic,
                        onSimulateMatch = onSimulateManagerMatch,
                        onSignTarget = onSignTarget,
                        onOpenClubs = onOpenClubs
                    )
                    CareerModeType.STREET_LEGEND -> StreetLegendPanel(
                        player = player,
                        career = career,
                        onChoice = onStreetChoice,
                        onReset = onResetStreetRun
                    )
                }
            }
        }
    }

    if (activeKeyMoment != null) {
        KeyMomentDialog(
            moment = activeKeyMoment,
            player = player,
            onChoose = onResolveKeyMoment,
            onDismiss = onDismissKeyMoment
        )
    }
}

@Composable
private fun PlayerCareerPanel(
    player: PlayerEntity,
    career: CareerStateEntity,
    onSelectTraining: (TrainingFocus) -> Unit,
    onRunTraining: () -> Unit,
    onLaunchMatch: () -> Unit,
    onAcceptTransfer: (Club) -> Unit
) {
    val club = player.club
    val transferOffers = remember(player.clubId, career.matchday) {
        RealClubsCatalog.clubs
            .filter { it.id != player.clubId && it.stars >= 4f }
            .take(3)
    }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Player Contract Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(
                    Brush.horizontalGradient(listOf(club.primaryColor.copy(alpha = 0.36f), MidnightTunnel))
                )
                .border(1.dp, BorderGlass, RoundedCornerShape(22.dp))
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(62.dp)
                    .clip(CircleShape)
                    .background(ObsidianPitch.copy(alpha = 0.8f))
                    .border(2.dp, PitchVolt, CircleShape)
            ) {
                PlayerAvatarCanvas(player = player, modifier = Modifier.fillMaxSize())
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "SAISON ${career.season} • JOURNÉE ${career.matchday}/38",
                    style = MaterialTheme.typography.labelSmall,
                    color = PitchVolt
                )
                Text(
                    text = player.displayName,
                    style = MaterialTheme.typography.titleLarge,
                    color = ChalkWhite
                )
                Text(
                    text = "${club.name} • Valeur : ${career.marketValueMillions} M€",
                    style = MaterialTheme.typography.bodySmall,
                    color = MistGrey
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "${player.overall}",
                    fontFamily = BarlowCondensedFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp,
                    color = PitchVolt
                )
                Text("GEN", style = MaterialTheme.typography.labelSmall, color = MistGrey)
            }
        }

        // Season Stats Grid
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CareerStatBox("BUTS", "${career.goals}", PitchVolt, Modifier.weight(1f))
            CareerStatBox("PASSES D.", "${career.assists}", BroadcastCyan, Modifier.weight(1f))
            CareerStatBox("POINTS", "${career.leaguePoints}", TrophyGold, Modifier.weight(1f))
            CareerStatBox("MORAL", "${career.morale}%", Color(0xFF22C55E), Modifier.weight(1f))
        }

        // Matchday Action Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(SlateDugout)
                .border(1.dp, PitchVolt.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text("DERNIER RÉSULTAT", style = MaterialTheme.typography.labelMedium, color = MistGrey)
                Text(
                    text = career.lastMatchScore,
                    fontFamily = BarlowCondensedFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = TrophyGold
                )
            }
            Text(career.lastMatchSummary, style = MaterialTheme.typography.bodyMedium, color = ChalkWhite)
            Button(
                onClick = onLaunchMatch,
                colors = ButtonDefaults.buttonColors(containerColor = PitchVolt, contentColor = ObsidianPitch),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("career_play_match_button")
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(22.dp))
                Spacer(Modifier.width(6.dp))
                Text("JOUER LA JOURNÉE ${career.matchday}", fontWeight = FontWeight.Bold)
            }
        }

        // Weekly Training
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(MidnightTunnel)
                .border(1.dp, BorderGlass, RoundedCornerShape(20.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Rounded.FitnessCenter, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(18.dp))
                Text("ENTRAÎNEMENT HEBDOMADAIRE", style = MaterialTheme.typography.labelMedium, color = ChalkWhite)
            }
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(TrainingFocus.entries) { focus ->
                    val active = focus == career.trainingFocus
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .height(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (active) BroadcastCyan.copy(alpha = 0.2f) else SlateDugout)
                            .border(1.dp, if (active) BroadcastCyan else BorderGlass, RoundedCornerShape(12.dp))
                            .clickable { onSelectTraining(focus) }
                            .padding(horizontal = 12.dp)
                    ) {
                        Text(
                            text = "${focus.shortCode} · ${focus.label}",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (active) BroadcastCyan else ChalkWhite
                        )
                    }
                }
            }
            OutlinedButton(
                onClick = onRunTraining,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("career_train_button")
            ) {
                Icon(Icons.Rounded.Bolt, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Valider la séance (+1 ${career.trainingFocus.shortCode})", color = ChalkWhite)
            }
        }

        // Mercato Transfer Offers
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Icon(Icons.Rounded.SwapHoriz, contentDescription = null, tint = TrophyGold, modifier = Modifier.size(18.dp))
                Text("OFFRES DE MERCATO", style = MaterialTheme.typography.labelMedium, color = MistGrey)
            }
            transferOffers.forEach { offer ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(MidnightTunnel)
                        .border(1.dp, BorderGlass, RoundedCornerShape(16.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ClubCrestCanvas(club = offer, size = 38.dp)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(offer.name, style = MaterialTheme.typography.titleSmall, color = ChalkWhite)
                        Text("${offer.league.flag} ${offer.league.name} • Note ${offer.rating}", style = MaterialTheme.typography.bodySmall, color = MistGrey)
                    }
                    Button(
                        onClick = { onAcceptTransfer(offer) },
                        colors = ButtonDefaults.buttonColors(containerColor = TrophyGold, contentColor = ObsidianPitch),
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Text("Signer", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun ManagerCareerPanel(
    career: CareerStateEntity,
    onSelectTactic: (ManagerTactic) -> Unit,
    onSimulateMatch: () -> Unit,
    onSignTarget: (ManagerSigningTarget) -> Unit,
    onOpenClubs: () -> Unit
) {
    val club = career.managerClub
    val effAtt = (club.attack + career.managerAttackBonus).coerceAtMost(99)
    val effDef = (club.defense + career.managerDefenseBonus).coerceAtMost(99)

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Club HQ Banner
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(Brush.horizontalGradient(listOf(club.primaryColor.copy(alpha = 0.42f), MidnightTunnel)))
                .border(1.dp, BroadcastCyan.copy(alpha = 0.6f), RoundedCornerShape(22.dp))
                .clickable(onClick = onOpenClubs)
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ClubCrestCanvas(club = club, size = 54.dp)
            Column(modifier = Modifier.weight(1f)) {
                Text("COACH • ${club.league.name.uppercase()}", style = MaterialTheme.typography.labelSmall, color = BroadcastCyan)
                Text(club.name, style = MaterialTheme.typography.titleLarge, color = ChalkWhite)
                Text("ATT $effAtt · DEF $effDef · J${career.managerMatchday}/38", style = MaterialTheme.typography.bodySmall, color = MistGrey)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${career.managerBudgetMillions} M€",
                    fontFamily = BarlowCondensedFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = TrophyGold
                )
                Text("BUDGET", style = MaterialTheme.typography.labelSmall, color = MistGrey)
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CareerStatBox("PTS", "${career.managerPoints}", BroadcastCyan, Modifier.weight(1f))
            CareerStatBox("V-N-D", "${career.managerWins}-${career.managerDraws}-${career.managerLosses}", ChalkWhite, Modifier.weight(1.3f))
            CareerStatBox("CONFIANCE", "${career.boardConfidence}%", if (career.boardConfidence >= 60) PitchVolt else MatchCoral, Modifier.weight(1f))
        }

        // Tactics
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(MidnightTunnel)
                .border(1.dp, BorderGlass, RoundedCornerShape(20.dp))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("SYSTÈME & TACTIQUE", style = MaterialTheme.typography.labelMedium, color = MistGrey)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(ManagerTactic.entries) { tactic ->
                    val active = tactic == career.managerTactic
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .background(if (active) BroadcastCyan.copy(alpha = 0.2f) else SlateDugout)
                            .border(1.dp, if (active) BroadcastCyan else BorderGlass, RoundedCornerShape(14.dp))
                            .clickable { onSelectTactic(tactic) }
                            .padding(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Text(tactic.label, style = MaterialTheme.typography.labelLarge, color = if (active) BroadcastCyan else ChalkWhite)
                        Text(tactic.bonusLabel, style = MaterialTheme.typography.labelSmall, color = MistGrey)
                    }
                }
            }
            Text(career.managerLastSummary, style = MaterialTheme.typography.bodySmall, color = ChalkWhite)
            Button(
                onClick = onSimulateMatch,
                colors = ButtonDefaults.buttonColors(containerColor = BroadcastCyan, contentColor = ObsidianPitch),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("manager_simulate_button")
            ) {
                Icon(Icons.Rounded.SportsSoccer, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(6.dp))
                Text("SIMULER LA JOURNÉE ${career.managerMatchday}", fontWeight = FontWeight.Bold)
            }
        }

        // Signing targets
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Icon(Icons.Rounded.Groups, contentDescription = null, tint = TrophyGold, modifier = Modifier.size(18.dp))
            Text("RECRUTEMENT MERCATO", style = MaterialTheme.typography.labelMedium, color = MistGrey)
        }
        CareerCatalog.signingTargets.forEach { target ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(MidnightTunnel)
                    .border(1.dp, BorderGlass, RoundedCornerShape(16.dp))
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(SlateDugout)
                        .border(1.5.dp, TrophyGold, CircleShape)
                ) {
                    Text(
                        text = "${target.rating}",
                        fontFamily = BarlowCondensedFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = TrophyGold
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(target.name, style = MaterialTheme.typography.titleSmall, color = ChalkWhite)
                    Text("${target.role} • +${target.attBonus} ATT / +${target.defBonus} DEF", style = MaterialTheme.typography.bodySmall, color = MistGrey)
                }
                Button(
                    onClick = { onSignTarget(target) },
                    colors = ButtonDefaults.buttonColors(containerColor = PitchVolt, contentColor = ObsidianPitch),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                    modifier = Modifier.height(48.dp)
                ) {
                    Text("${target.costMillions} M€", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun StreetLegendPanel(
    player: PlayerEntity,
    career: CareerStateEntity,
    onChoice: (Boolean) -> Unit,
    onReset: () -> Unit
) {
    val stage = career.streetStage
    val event = CareerCatalog.streetEvents[career.streetStep % CareerCatalog.streetEvents.size]
    val won = career.streetReputation >= 100

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Hero Tier Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(Brush.linearGradient(listOf(HeroTop.copy(alpha = 0.35f), MidnightTunnel)))
                .border(1.5.dp, TrophyGold.copy(alpha = 0.7f), RoundedCornerShape(22.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("ASCENSION • PALIER ${stage.level}/4", style = MaterialTheme.typography.labelSmall, color = TrophyGold)
                    Text(stage.title.uppercase(), style = MaterialTheme.typography.headlineMedium, color = ChalkWhite)
                    Text(stage.rewardLabel, style = MaterialTheme.typography.bodySmall, color = MistGrey)
                }
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(TrophyGold.copy(alpha = 0.16f))
                        .border(1.5.dp, TrophyGold, CircleShape)
                ) {
                    Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = TrophyGold, modifier = Modifier.size(28.dp))
                }
            }

            // 4-step stage pills
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                StreetStage.entries.forEach { st ->
                    val reached = career.streetReputation >= st.minReputation
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(6.dp)
                            .clip(RoundedCornerShape(50))
                            .background(if (reached) TrophyGold else BorderGlass)
                    )
                }
            }

            Text(
                text = "Ballons d'Or remportés : ${career.streetTrophies} • ${player.displayName}",
                style = MaterialTheme.typography.labelSmall,
                color = PitchVolt
            )
        }

        // 3 Live Gauges
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(MidnightTunnel)
                .border(1.dp, BorderGlass, RoundedCornerShape(20.dp))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            GaugeBar("Notoriété (Hype → Ballon d'Or)", career.streetReputation, TrophyGold)
            GaugeBar("Flair de Rue", career.streetFlair, PitchVolt)
            GaugeBar("Discipline Pro", career.streetDiscipline, BroadcastCyan)
        }

        // Narrative Story Event Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(SlateDugout)
                .border(1.dp, BorderGlass, RoundedCornerShape(22.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = TrophyGold, modifier = Modifier.size(18.dp))
                Text(if (won) "COURONNEMENT MONDIAL" else event.title.uppercase(), style = MaterialTheme.typography.labelMedium, color = TrophyGold)
            }
            Text(
                text = career.streetLastSummary,
                style = MaterialTheme.typography.bodySmall,
                color = PitchVolt
            )
            if (won) {
                Text(
                    text = "Tu es passé du city stade au sommet du football mondial ! Relance une nouvelle ascension pour empiler les Ballons d'Or.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ChalkWhite
                )
                Button(
                    onClick = onReset,
                    colors = ButtonDefaults.buttonColors(containerColor = TrophyGold, contentColor = ObsidianPitch),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("street_restart_button")
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("NOUVELLE ASCENSION", fontWeight = FontWeight.Bold)
                }
            } else {
                Text(event.situation, style = MaterialTheme.typography.bodyMedium, color = ChalkWhite)
                Button(
                    onClick = { onChoice(true) },
                    colors = ButtonDefaults.buttonColors(containerColor = TrophyGold, contentColor = ObsidianPitch),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("street_choice_a")
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(vertical = 4.dp)) {
                        Text(event.choiceALabel, fontWeight = FontWeight.Bold)
                        Text(event.choiceAEffect, style = MaterialTheme.typography.labelSmall, color = ObsidianPitch.copy(alpha = 0.8f))
                    }
                }
                OutlinedButton(
                    onClick = { onChoice(false) },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("street_choice_b")
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(vertical = 4.dp)) {
                        Text(event.choiceBLabel, fontWeight = FontWeight.Bold, color = ChalkWhite)
                        Text(event.choiceBEffect, style = MaterialTheme.typography.labelSmall, color = MistGrey)
                    }
                }
            }
        }
    }
}

@Composable
private fun GaugeBar(label: String, value: Int, color: Color) {
    val progress by animateFloatAsState(value / 100f, spring(), label = label)
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.labelLarge, color = ChalkWhite)
            Text("$value%", style = MaterialTheme.typography.labelLarge, color = color)
        }
        LinearProgressIndicator(
            progress = { progress },
            color = color,
            trackColor = SlateDugout,
            strokeCap = StrokeCap.Round,
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(50))
        )
    }
}

@Composable
private fun CareerStatBox(label: String, value: String, color: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(MidnightTunnel)
            .border(1.dp, BorderGlass.copy(alpha = 0.7f), RoundedCornerShape(14.dp))
            .padding(vertical = 10.dp, horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontFamily = BarlowCondensedFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            color = color,
            maxLines = 1
        )
        Text(label, style = MaterialTheme.typography.labelSmall, color = MistGrey, maxLines = 1)
    }
}

@Composable
private fun KeyMomentDialog(
    moment: ActiveKeyMoment,
    player: PlayerEntity,
    onChoose: (MomentChoice) -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = MidnightTunnel,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.5.dp, PitchVolt.copy(alpha = 0.7f), RoundedCornerShape(26.dp))
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ClubCrestCanvas(club = player.club, size = 38.dp)
                    Text("VS", style = MaterialTheme.typography.headlineMedium, color = PitchVolt)
                    ClubCrestCanvas(club = moment.opponent, size = 38.dp)
                }
                Text(
                    text = "${moment.scenario.minute}' • ${moment.scenario.title.uppercase()}",
                    style = MaterialTheme.typography.titleLarge,
                    color = TrophyGold
                )
                Text(
                    text = moment.scenario.prompt,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ChalkWhite
                )
                Button(
                    onClick = { onChoose(moment.scenario.optionA) },
                    colors = ButtonDefaults.buttonColors(containerColor = PitchVolt, contentColor = ObsidianPitch),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("key_moment_option_a")
                ) {
                    Text(moment.scenario.optionA.label, fontWeight = FontWeight.Bold)
                }
                OutlinedButton(
                    onClick = { onChoose(moment.scenario.optionB) },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("key_moment_option_b")
                ) {
                    Text(moment.scenario.optionB.label, color = ChalkWhite, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
