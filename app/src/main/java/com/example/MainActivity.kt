package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.local.AppDatabase
import com.example.data.repository.PlayerRepository
import com.example.ui.components.ShowcaseDialog
import com.example.ui.screens.CareerScreen
import com.example.ui.screens.ClubsScreen
import com.example.ui.screens.CreatorScreen
import com.example.ui.screens.HubScreen
import com.example.ui.screens.SquadScreen
import com.example.ui.theme.MidnightTunnel
import com.example.ui.theme.MistGrey
import com.example.ui.theme.ObsidianPitch
import com.example.ui.theme.PitchVolt
import com.example.ui.theme.PitchVoltContainer
import com.example.ui.theme.ProCardTheme
import com.example.ui.theme.SlateDugout
import com.example.ui.viewmodel.AppDestination
import com.example.ui.viewmodel.PlayerStudioViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        val db = AppDatabase.getInstance(applicationContext)
        val repository = PlayerRepository(db.playerDao(), db.careerDao())

        setContent {
            ProCardTheme {
                val studioViewModel: PlayerStudioViewModel = viewModel(
                    factory = PlayerStudioViewModel.Factory(repository)
                )
                ProCardApp(viewModel = studioViewModel)
            }
        }
    }
}

private data class NavItem(
    val destination: AppDestination,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val navItems = listOf(
    NavItem(AppDestination.HUB, R.string.nav_hub, Icons.Rounded.Home, Icons.Outlined.Home),
    NavItem(AppDestination.STUDIO, R.string.nav_studio, Icons.Rounded.Tune, Icons.Outlined.Tune),
    NavItem(AppDestination.CLUBS, R.string.nav_clubs, Icons.Rounded.Shield, Icons.Outlined.Shield),
    NavItem(AppDestination.CAREER, R.string.nav_career, Icons.Rounded.EmojiEvents, Icons.Outlined.EmojiEvents),
    NavItem(AppDestination.SQUAD, R.string.nav_squad, Icons.Rounded.Groups, Icons.Outlined.Groups)
)

@Composable
fun ProCardApp(viewModel: PlayerStudioViewModel) {
    val destination by viewModel.currentDestination.collectAsStateWithLifecycle()
    val draft by viewModel.draft.collectAsStateWithLifecycle()
    val savedPlayers by viewModel.savedPlayers.collectAsStateWithLifecycle()
    val studioTab by viewModel.studioTab.collectAsStateWithLifecycle()
    val showCardPreview by viewModel.showCardPreview.collectAsStateWithLifecycle()
    val budgetMode by viewModel.budgetMode.collectAsStateWithLifecycle()
    val selectedLeagueId by viewModel.selectedLeagueId.collectAsStateWithLifecycle()
    val clubSearchQuery by viewModel.clubSearchQuery.collectAsStateWithLifecycle()
    val showcasePlayer by viewModel.showcasePlayer.collectAsStateWithLifecycle()
    val careerState by viewModel.careerState.collectAsStateWithLifecycle()
    val activeKeyMoment by viewModel.activeKeyMoment.collectAsStateWithLifecycle()
    val toastMessage by viewModel.toastMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(toastMessage) {
        val msg = toastMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearToast()
        }
    }

    if (destination != AppDestination.HUB) {
        BackHandler {
            viewModel.navigateTo(AppDestination.HUB)
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianPitch)
    ) {
        val useRail = maxWidth >= 840.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = ObsidianPitch,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState) { data ->
                    Snackbar(
                        snackbarData = data,
                        containerColor = SlateDugout,
                        contentColor = PitchVolt,
                        shape = RoundedCornerShape(14.dp)
                    )
                }
            },
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        containerColor = MidnightTunnel,
                        tonalElevation = 0.dp,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        navItems.forEach { item ->
                            val selected = destination == item.destination
                            val label = stringResource(item.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.navigateTo(item.destination) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = {
                                    Text(
                                        text = label,
                                        fontSize = 11.sp,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = PitchVolt,
                                    selectedTextColor = PitchVolt,
                                    indicatorColor = PitchVoltContainer,
                                    unselectedIconColor = MistGrey,
                                    unselectedTextColor = MistGrey
                                ),
                                modifier = Modifier.testTag("nav_${item.destination.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MidnightTunnel,
                        modifier = Modifier
                            .fillMaxHeight()
                            .windowInsetsPadding(WindowInsets.navigationBars)
                    ) {
                        navItems.forEach { item ->
                            val selected = destination == item.destination
                            val label = stringResource(item.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.navigateTo(item.destination) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label, maxLines = 1) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = PitchVolt,
                                    selectedTextColor = PitchVolt,
                                    indicatorColor = PitchVoltContainer,
                                    unselectedIconColor = MistGrey,
                                    unselectedTextColor = MistGrey
                                ),
                                modifier = Modifier.testTag("rail_${item.destination.name.lowercase()}")
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    AnimatedContent(
                        targetState = destination,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "destination_switch"
                    ) { dest ->
                        when (dest) {
                            AppDestination.HUB -> HubScreen(
                                draftPlayer = draft,
                                savedPlayers = savedPlayers,
                                onStartNew = { arch -> viewModel.startNewPlayer(arch) },
                                onOpenStudio = { viewModel.navigateTo(AppDestination.STUDIO) },
                                onOpenClubs = { viewModel.navigateTo(AppDestination.CLUBS) },
                                onSelectSavedPlayer = { viewModel.openShowcase(it) }
                            )
                            AppDestination.STUDIO -> CreatorScreen(
                                player = draft,
                                activeTab = studioTab,
                                showCardPreview = showCardPreview,
                                budgetMode = budgetMode,
                                onSelectTab = viewModel::selectStudioTab,
                                onToggleCardPreview = viewModel::toggleCardPreview,
                                onToggleBudgetMode = viewModel::toggleBudgetMode,
                                onUpdatePlayer = viewModel::updateDraft,
                                onStatChange = viewModel::updateStat,
                                onApplyArchetype = viewModel::applyArchetype,
                                onTogglePlayStyle = viewModel::togglePlayStyle,
                                onRandomize = viewModel::randomizePlayer,
                                onSave = viewModel::saveCurrentDraft,
                                onOpenClubs = { viewModel.navigateTo(AppDestination.CLUBS) }
                            )
                            AppDestination.CLUBS -> ClubsScreen(
                                assignedClubId = draft.clubId,
                                selectedLeagueId = selectedLeagueId,
                                searchQuery = clubSearchQuery,
                                onSelectLeague = viewModel::selectLeague,
                                onSearchChange = viewModel::updateClubSearch,
                                onAssignClub = viewModel::assignClub,
                                onGoToStudio = { viewModel.navigateTo(AppDestination.STUDIO) }
                            )
                            AppDestination.CAREER -> CareerScreen(
                                player = draft,
                                career = careerState,
                                activeKeyMoment = activeKeyMoment,
                                onSelectMode = viewModel::selectCareerMode,
                                onSelectTraining = viewModel::selectTrainingFocus,
                                onRunTraining = viewModel::runTrainingSession,
                                onLaunchMatch = viewModel::launchPlayerMatch,
                                onResolveKeyMoment = viewModel::resolveKeyMoment,
                                onDismissKeyMoment = viewModel::dismissKeyMoment,
                                onAcceptTransfer = viewModel::acceptTransferOffer,
                                onSelectTactic = viewModel::selectManagerTactic,
                                onSimulateManagerMatch = viewModel::simulateManagerMatchday,
                                onSignTarget = viewModel::signManagerTarget,
                                onStreetChoice = viewModel::makeStreetChoice,
                                onResetStreetRun = viewModel::resetStreetRun,
                                onOpenClubs = { viewModel.navigateTo(AppDestination.CLUBS) }
                            )
                            AppDestination.SQUAD -> SquadScreen(
                                activeDraft = draft,
                                savedPlayers = savedPlayers,
                                onSelectPlayer = viewModel::openShowcase,
                                onEditPlayer = viewModel::editPlayer
                            )
                        }
                    }
                }
            }
        }
    }

    val preview = showcasePlayer
    if (preview != null) {
        ShowcaseDialog(
            player = preview,
            onDismiss = viewModel::closeShowcase,
            onEdit = { viewModel.editPlayer(preview) },
            onDuplicate = { viewModel.duplicatePlayer(preview) },
            onDelete = { viewModel.deletePlayer(preview) }
        )
    }
}
