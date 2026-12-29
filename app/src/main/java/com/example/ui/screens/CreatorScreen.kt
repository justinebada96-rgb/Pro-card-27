package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.Checkroom
import androidx.compose.material.icons.rounded.ContentCut
import androidx.compose.material.icons.rounded.Face
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.PlayStyle
import com.example.data.model.PlayerEntity
import com.example.data.model.StatArchetype
import com.example.ui.components.ClubCrestCanvas
import com.example.ui.components.PlayerAvatarCanvas
import com.example.ui.components.UltimatePlayerCard
import com.example.ui.theme.BarlowCondensedFamily
import com.example.ui.theme.BorderGlass
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.MidnightTunnel
import com.example.ui.theme.MistGrey
import com.example.ui.theme.ObsidianPitch
import com.example.ui.theme.PitchVolt
import com.example.ui.theme.SlateDugout
import com.example.ui.viewmodel.StudioTab

@Composable
fun CreatorScreen(
    player: PlayerEntity,
    activeTab: StudioTab,
    showCardPreview: Boolean,
    budgetMode: Boolean,
    onSelectTab: (StudioTab) -> Unit,
    onToggleCardPreview: (Boolean) -> Unit,
    onToggleBudgetMode: (Boolean) -> Unit,
    onUpdatePlayer: ((PlayerEntity) -> PlayerEntity) -> Unit,
    onStatChange: (String, Int) -> Unit,
    onApplyArchetype: (StatArchetype) -> Unit,
    onTogglePlayStyle: (PlayStyle) -> Unit,
    onRandomize: () -> Unit,
    onSave: () -> Unit,
    onOpenClubs: () -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianPitch)
    ) {
        val isWide = maxWidth >= 700.dp

        if (isWide) {
            Row(modifier = Modifier.fillMaxSize()) {
                PlayerPreviewStage(
                    player = player,
                    showCardPreview = showCardPreview,
                    onToggleCardPreview = onToggleCardPreview,
                    onRandomize = onRandomize,
                    onSave = onSave,
                    onOpenClubs = onOpenClubs,
                    modifier = Modifier
                        .weight(0.46f)
                        .fillMaxHeight()
                        .padding(16.dp)
                )
                Column(
                    modifier = Modifier
                        .weight(0.54f)
                        .fillMaxHeight()
                        .padding(top = 16.dp, end = 16.dp)
                ) {
                    StudioTabStrip(activeTab = activeTab, onSelectTab = onSelectTab)
                    Spacer(modifier = Modifier.height(10.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(bottom = 100.dp)
                    ) {
                        TabBodySwitch(
                            activeTab = activeTab,
                            player = player,
                            budgetMode = budgetMode,
                            onToggleBudgetMode = onToggleBudgetMode,
                            onUpdatePlayer = onUpdatePlayer,
                            onStatChange = onStatChange,
                            onApplyArchetype = onApplyArchetype,
                            onTogglePlayStyle = onTogglePlayStyle
                        )
                    }
                }
            }
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                PlayerPreviewStage(
                    player = player,
                    showCardPreview = showCardPreview,
                    onToggleCardPreview = onToggleCardPreview,
                    onRandomize = onRandomize,
                    onSave = onSave,
                    onOpenClubs = onOpenClubs,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(308.dp)
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                )

                StudioTabStrip(
                    activeTab = activeTab,
                    onSelectTab = onSelectTab,
                    modifier = Modifier.padding(horizontal = 12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 14.dp)
                        .padding(bottom = 24.dp)
                ) {
                    TabBodySwitch(
                        activeTab = activeTab,
                        player = player,
                        budgetMode = budgetMode,
                        onToggleBudgetMode = onToggleBudgetMode,
                        onUpdatePlayer = onUpdatePlayer,
                        onStatChange = onStatChange,
                        onApplyArchetype = onApplyArchetype,
                        onTogglePlayStyle = onTogglePlayStyle
                    )
                }
            }
        }
    }
}

@Composable
private fun PlayerPreviewStage(
    player: PlayerEntity,
    showCardPreview: Boolean,
    onToggleCardPreview: (Boolean) -> Unit,
    onRandomize: () -> Unit,
    onSave: () -> Unit,
    onOpenClubs: () -> Unit,
    modifier: Modifier = Modifier
) {
    val club = player.club
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_stadium_tunnel_1798567722691)
    } else null

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(26.dp))
            .background(MidnightTunnel)
            .border(1.dp, BorderGlass, RoundedCornerShape(26.dp))
    ) {
        AsyncImage(
            model = R.drawable.img_stadium_tunnel_1798567722691,
            contentDescription = null,
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.35f)
        )
        // Club color atmospheric spotlight
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            club.primaryColor.copy(alpha = 0.35f),
                            ObsidianPitch.copy(alpha = 0.85f)
                        )
                    )
                )
        )

        // Center Live Avatar OR Ultimate Card
        AnimatedContent(
            targetState = showCardPreview,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "preview_mode_switch",
            modifier = Modifier
                .align(Alignment.Center)
                .padding(top = 18.dp, bottom = 36.dp)
        ) { isCard ->
            if (isCard) {
                UltimatePlayerCard(
                    player = player,
                    compact = false,
                    modifier = Modifier.height(238.dp)
                )
            } else {
                PlayerAvatarCanvas(
                    player = player,
                    modifier = Modifier.size(230.dp)
                )
            }
        }

        // Top-Left: OVR & Position Badge + Tappable Club Pill
        Column(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(ObsidianPitch.copy(alpha = 0.78f))
                    .border(1.dp, PitchVolt.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "${player.overall}",
                    fontFamily = BarlowCondensedFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 26.sp,
                    color = PitchVolt
                )
                Column {
                    Text(
                        text = player.position.code,
                        style = MaterialTheme.typography.labelMedium,
                        color = ChalkWhite
                    )
                    Text(
                        text = "#${player.jerseyNumber}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MistGrey
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(ObsidianPitch.copy(alpha = 0.80f))
                    .border(1.dp, BorderGlass, RoundedCornerShape(14.dp))
                    .clickable(onClick = onOpenClubs)
                    .padding(horizontal = 8.dp, vertical = 6.dp)
                    .testTag("studio_club_picker_pill")
            ) {
                ClubCrestCanvas(club = club, size = 26.dp, showCode = false)
                Text(
                    text = club.shortCode,
                    style = MaterialTheme.typography.labelLarge,
                    color = ChalkWhite
                )
            }
        }

        // Top-Right: Randomize + Save buttons
        Row(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            IconButton(
                onClick = onRandomize,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(ObsidianPitch.copy(alpha = 0.78f))
                    .testTag("studio_randomize_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Casino,
                    contentDescription = stringResource(R.string.cd_randomize),
                    tint = ChalkWhite
                )
            }
            Button(
                onClick = onSave,
                colors = ButtonDefaults.buttonColors(containerColor = PitchVolt, contentColor = ObsidianPitch),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("studio_save_button")
            ) {
                Icon(Icons.Rounded.Save, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(4.dp))
                Text("Sauver", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }

        // Bottom: Avatar vs Card Toggle + Player Name
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${player.nation.flag} ${player.displayName}",
                style = MaterialTheme.typography.titleSmall,
                color = ChalkWhite,
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(ObsidianPitch.copy(alpha = 0.72f))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            )
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(ObsidianPitch.copy(alpha = 0.85f))
                    .border(1.dp, BorderGlass, RoundedCornerShape(50))
                    .padding(2.dp)
            ) {
                ModeChip(
                    label = stringResource(R.string.studio_view_avatar),
                    selected = !showCardPreview,
                    onClick = { onToggleCardPreview(false) },
                    testTag = "preview_mode_avatar"
                )
                ModeChip(
                    label = stringResource(R.string.studio_view_card),
                    selected = showCardPreview,
                    onClick = { onToggleCardPreview(true) },
                    testTag = "preview_mode_card"
                )
            }
        }
    }
}

@Composable
private fun ModeChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(if (selected) PitchVolt else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .testTag(testTag)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) ObsidianPitch else MistGrey,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun StudioTabStrip(
    activeTab: StudioTab,
    onSelectTab: (StudioTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val tabIcon: (StudioTab) -> ImageVector = {
        when (it) {
            StudioTab.IDENTITY -> Icons.Rounded.Person
            StudioTab.FACE -> Icons.Rounded.Face
            StudioTab.HAIR -> Icons.Rounded.ContentCut
            StudioTab.ACCESSORIES -> Icons.Rounded.Checkroom
            StudioTab.STATS -> Icons.Rounded.BarChart
        }
    }

    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(StudioTab.entries) { tab ->
            val selected = tab == activeTab
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .height(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (selected) PitchVolt else SlateDugout)
                    .border(
                        width = 1.dp,
                        color = if (selected) PitchVolt else BorderGlass,
                        shape = RoundedCornerShape(14.dp)
                    )
                    .clickable { onSelectTab(tab) }
                    .padding(horizontal = 14.dp)
                    .testTag("studio_tab_${tab.name.lowercase()}")
            ) {
                Icon(
                    imageVector = tabIcon(tab),
                    contentDescription = null,
                    tint = if (selected) ObsidianPitch else ChalkWhite,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = tab.label,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (selected) ObsidianPitch else ChalkWhite
                )
            }
        }
    }
}

@Composable
private fun TabBodySwitch(
    activeTab: StudioTab,
    player: PlayerEntity,
    budgetMode: Boolean,
    onToggleBudgetMode: (Boolean) -> Unit,
    onUpdatePlayer: ((PlayerEntity) -> PlayerEntity) -> Unit,
    onStatChange: (String, Int) -> Unit,
    onApplyArchetype: (StatArchetype) -> Unit,
    onTogglePlayStyle: (PlayStyle) -> Unit
) {
    AnimatedContent(
        targetState = activeTab,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "studio_tab_switch"
    ) { tab ->
        when (tab) {
            StudioTab.IDENTITY -> IdentityTabContent(player, onUpdatePlayer)
            StudioTab.FACE -> FaceTabContent(player, onUpdatePlayer)
            StudioTab.HAIR -> HairTabContent(player, onUpdatePlayer)
            StudioTab.ACCESSORIES -> AccessoriesTabContent(player, onUpdatePlayer)
            StudioTab.STATS -> StatsTabContent(
                player = player,
                budgetMode = budgetMode,
                onToggleBudgetMode = onToggleBudgetMode,
                onStatChange = onStatChange,
                onApplyArchetype = onApplyArchetype,
                onTogglePlayStyle = onTogglePlayStyle
            )
        }
    }
}
