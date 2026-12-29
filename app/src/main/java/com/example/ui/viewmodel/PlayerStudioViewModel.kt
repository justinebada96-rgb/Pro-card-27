package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.model.BeardStyle
import com.example.data.model.BootColorway
import com.example.data.model.CardTier
import com.example.data.model.CareerCatalog
import com.example.data.model.CareerModeType
import com.example.data.model.CareerStateEntity
import com.example.data.model.Club
import com.example.data.model.EarringStyle
import com.example.data.model.EyeShape
import com.example.data.model.EyebrowStyle
import com.example.data.model.FaceShape
import com.example.data.model.GlassesStyle
import com.example.data.model.HairStyle
import com.example.data.model.HeadbandStyle
import com.example.data.model.KeyMomentScenario
import com.example.data.model.ManagerSigningTarget
import com.example.data.model.ManagerTactic
import com.example.data.model.MomentChoice
import com.example.data.model.MouthStyle
import com.example.data.model.NeckStyle
import com.example.data.model.NoseStyle
import com.example.data.model.PlayStyle
import com.example.data.model.PlayerCatalog
import com.example.data.model.PlayerEntity
import com.example.data.model.PlayerPosition
import com.example.data.model.PreferredFoot
import com.example.data.model.RealClubsCatalog
import com.example.data.model.StatArchetype
import com.example.data.model.StatArchetypes
import com.example.data.model.StreetStage
import com.example.data.model.TattooStyle
import com.example.data.model.TrainingFocus
import com.example.data.repository.PlayerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

const val CAREER_BUDGET_POINTS = 480

enum class AppDestination {
    HUB,
    STUDIO,
    CLUBS,
    CAREER,
    SQUAD
}

enum class StudioTab(val label: String) {
    IDENTITY("Identité"),
    FACE("Visage"),
    HAIR("Coiffure"),
    ACCESSORIES("Style"),
    STATS("Stats")
}

data class ActiveKeyMoment(
    val opponent: Club,
    val scenario: KeyMomentScenario
)

class PlayerStudioViewModel(
    private val repository: PlayerRepository
) : ViewModel() {

    val savedPlayers: StateFlow<List<PlayerEntity>> = repository.players
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val careerState: StateFlow<CareerStateEntity> = repository.careerState
        .map { it ?: CareerStateEntity() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = CareerStateEntity()
        )

    private val _draft = MutableStateFlow(PlayerEntity())
    val draft: StateFlow<PlayerEntity> = _draft.asStateFlow()

    private val _currentDestination = MutableStateFlow(AppDestination.HUB)
    val currentDestination: StateFlow<AppDestination> = _currentDestination.asStateFlow()

    private val _studioTab = MutableStateFlow(StudioTab.FACE)
    val studioTab: StateFlow<StudioTab> = _studioTab.asStateFlow()

    private val _showCardPreview = MutableStateFlow(false)
    val showCardPreview: StateFlow<Boolean> = _showCardPreview.asStateFlow()

    private val _budgetMode = MutableStateFlow(false)
    val budgetMode: StateFlow<Boolean> = _budgetMode.asStateFlow()

    private val _selectedLeagueId = MutableStateFlow<String?>(null)
    val selectedLeagueId: StateFlow<String?> = _selectedLeagueId.asStateFlow()

    private val _clubSearchQuery = MutableStateFlow("")
    val clubSearchQuery: StateFlow<String> = _clubSearchQuery.asStateFlow()

    private val _showcasePlayer = MutableStateFlow<PlayerEntity?>(null)
    val showcasePlayer: StateFlow<PlayerEntity?> = _showcasePlayer.asStateFlow()

    private val _activeKeyMoment = MutableStateFlow<ActiveKeyMoment?>(null)
    val activeKeyMoment: StateFlow<ActiveKeyMoment?> = _activeKeyMoment.asStateFlow()

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    fun navigateTo(destination: AppDestination) {
        _currentDestination.value = destination
    }

    fun selectStudioTab(tab: StudioTab) {
        _studioTab.value = tab
    }

    fun toggleCardPreview(showCard: Boolean) {
        _showCardPreview.value = showCard
    }

    fun toggleBudgetMode(enabled: Boolean) {
        _budgetMode.value = enabled
        if (enabled && _draft.value.statTotal > CAREER_BUDGET_POINTS) {
            rebalanceToBudget(_draft.value)
        }
    }

    fun selectLeague(leagueId: String?) {
        _selectedLeagueId.value = leagueId
    }

    fun updateClubSearch(query: String) {
        _clubSearchQuery.value = query
    }

    fun openShowcase(player: PlayerEntity) {
        _showcasePlayer.value = player
    }

    fun closeShowcase() {
        _showcasePlayer.value = null
    }

    fun clearToast() {
        _toastMessage.value = null
    }

    fun startNewPlayer(archetype: StatArchetype? = null) {
        val base = if (archetype != null) {
            PlayerEntity(
                id = 0,
                firstName = "Lucas",
                lastName = "Diallo",
                shirtName = "DIALLO",
                jerseyNumber = when (archetype.position) {
                    PlayerPosition.GK -> 1
                    PlayerPosition.CB -> 4
                    PlayerPosition.CM -> 8
                    PlayerPosition.CAM -> 10
                    PlayerPosition.RW -> 7
                    else -> 9
                },
                positionName = archetype.position.name,
                pace = archetype.pace,
                shooting = archetype.shooting,
                passing = archetype.passing,
                dribbling = archetype.dribbling,
                defending = archetype.defending,
                physical = archetype.physical,
                playStylesCsv = archetype.suggestedPlayStyles.joinToString(",") { it.name },
                hasGloves = archetype.position == PlayerPosition.GK
            )
        } else {
            PlayerEntity(id = 0)
        }
        _draft.value = base
        _showCardPreview.value = false
        _currentDestination.value = AppDestination.STUDIO
    }

    fun editPlayer(player: PlayerEntity) {
        _draft.value = player
        _showcasePlayer.value = null
        _showCardPreview.value = false
        _currentDestination.value = AppDestination.STUDIO
    }

    fun assignClub(club: Club) {
        _draft.update { it.copy(clubId = club.id) }
        saveCareerTransform { it.copy(managerClubId = club.id) }
        _toastMessage.value = "Signé à ${club.name} !"
    }

    fun updateDraft(transform: (PlayerEntity) -> PlayerEntity) {
        _draft.update(transform)
    }

    fun updateStat(statKey: String, requestedValue: Int) {
        val clamped = requestedValue.coerceIn(40, 99)
        _draft.update { current ->
            val currentVal = when (statKey) {
                "pace" -> current.pace
                "shooting" -> current.shooting
                "passing" -> current.passing
                "dribbling" -> current.dribbling
                "defending" -> current.defending
                "physical" -> current.physical
                else -> return@update current
            }
            val finalVal = if (_budgetMode.value && clamped > currentVal) {
                val remaining = CAREER_BUDGET_POINTS - current.statTotal
                (currentVal + remaining.coerceAtLeast(0)).coerceAtMost(clamped)
            } else {
                clamped
            }
            when (statKey) {
                "pace" -> current.copy(pace = finalVal)
                "shooting" -> current.copy(shooting = finalVal)
                "passing" -> current.copy(passing = finalVal)
                "dribbling" -> current.copy(dribbling = finalVal)
                "defending" -> current.copy(defending = finalVal)
                "physical" -> current.copy(physical = finalVal)
                else -> current
            }
        }
    }

    fun applyArchetype(archetype: StatArchetype) {
        _draft.update { current ->
            current.copy(
                positionName = archetype.position.name,
                pace = archetype.pace,
                shooting = archetype.shooting,
                passing = archetype.passing,
                dribbling = archetype.dribbling,
                defending = archetype.defending,
                physical = archetype.physical,
                playStylesCsv = archetype.suggestedPlayStyles.joinToString(",") { it.name },
                hasGloves = archetype.position == PlayerPosition.GK
            )
        }
        if (_budgetMode.value && _draft.value.statTotal > CAREER_BUDGET_POINTS) {
            rebalanceToBudget(_draft.value)
        }
        _toastMessage.value = "Archétype ${archetype.label} appliqué"
    }

    fun togglePlayStyle(style: PlayStyle) {
        _draft.update { current ->
            val existing = current.playStyles.toMutableList()
            if (existing.contains(style)) {
                existing.remove(style)
            } else if (existing.size < 3) {
                existing.add(style)
            } else {
                _toastMessage.value = "Maximum 3 styles de jeu"
                return@update current
            }
            current.copy(playStylesCsv = existing.joinToString(",") { it.name })
        }
    }

    fun randomizePlayer() {
        val firstNames = listOf("Léo", "Yanis", "Mateo", "Ibrahima", "Noah", "Sandro", "Hugo", "Enzo", "Rafael", "Ziyad", "Amine", "Kai")
        val lastNames = listOf("Moreau", "Silva", "Koulibaly", "Navarro", "Bellini", "Traoré", "Saito", "Hakimi", "Ferreira", "Bernard", "Diallo", "Costa")
        val pickFirst = firstNames.random()
        val pickLast = lastNames.random()
        val pickClub = RealClubsCatalog.clubs.random()
        val pickArch = StatArchetypes.all.random()
        val jitter = { v: Int -> (v + Random.nextInt(-5, 6)).coerceIn(45, 96) }

        val randomPlayer = PlayerEntity(
            id = _draft.value.id,
            firstName = pickFirst,
            lastName = pickLast,
            shirtName = pickLast.uppercase(),
            jerseyNumber = Random.nextInt(1, 32),
            nationCode = PlayerCatalog.nations.random().code,
            positionName = pickArch.position.name,
            preferredFootName = PreferredFoot.entries.random().name,
            age = Random.nextInt(17, 32),
            heightCm = Random.nextInt(169, 198),
            weightKg = Random.nextInt(64, 92),
            clubId = pickClub.id,
            cardTierName = CardTier.AUTO.name,
            skinToneIndex = Random.nextInt(PlayerCatalog.skinTones.size),
            faceShapeName = FaceShape.entries.random().name,
            eyeShapeName = EyeShape.entries.random().name,
            eyeColorIndex = Random.nextInt(PlayerCatalog.eyeColors.size),
            eyebrowStyleName = EyebrowStyle.entries.random().name,
            noseStyleName = NoseStyle.entries.random().name,
            mouthStyleName = MouthStyle.entries.random().name,
            beardStyleName = BeardStyle.entries.random().name,
            hairStyleName = HairStyle.entries.random().name,
            hairColorIndex = Random.nextInt(PlayerCatalog.hairColors.size),
            hasHighlights = Random.nextBoolean(),
            headbandStyleName = if (Random.nextFloat() < 0.4f) HeadbandStyle.entries.random().name else HeadbandStyle.NONE.name,
            glassesStyleName = if (Random.nextFloat() < 0.25f) GlassesStyle.entries.random().name else GlassesStyle.NONE.name,
            earringStyleName = if (Random.nextFloat() < 0.45f) EarringStyle.entries.random().name else EarringStyle.NONE.name,
            neckStyleName = if (Random.nextFloat() < 0.35f) NeckStyle.entries.random().name else NeckStyle.STANDARD.name,
            tattooStyleName = if (Random.nextFloat() < 0.35f) TattooStyle.entries.random().name else TattooStyle.NONE.name,
            accessoryColorIndex = Random.nextInt(PlayerCatalog.accessoryColors.size),
            hasWristTape = Random.nextBoolean(),
            hasGloves = pickArch.position == PlayerPosition.GK,
            bootColorwayName = BootColorway.entries.random().name,
            pace = jitter(pickArch.pace),
            shooting = jitter(pickArch.shooting),
            passing = jitter(pickArch.passing),
            dribbling = jitter(pickArch.dribbling),
            defending = jitter(pickArch.defending),
            physical = jitter(pickArch.physical),
            playStylesCsv = PlayStyle.entries.shuffled().take(Random.nextInt(1, 4)).joinToString(",") { it.name }
        )
        _draft.value = randomPlayer
        if (_budgetMode.value && randomPlayer.statTotal > CAREER_BUDGET_POINTS) {
            rebalanceToBudget(randomPlayer)
        }
        _toastMessage.value = "Joueur aléatoire (${pickClub.shortCode})"
    }

    fun saveCurrentDraft() {
        val current = _draft.value
        viewModelScope.launch {
            val savedId = repository.savePlayer(current).toInt()
            _draft.update { it.copy(id = savedId) }
            _toastMessage.value = "${current.displayName} enregistré !"
        }
    }

    fun duplicatePlayer(player: PlayerEntity) {
        viewModelScope.launch {
            repository.savePlayer(
                player.copy(id = 0, shirtName = "${player.cardShortName} II")
            )
            _toastMessage.value = "Carte dupliquée"
        }
    }

    fun deletePlayer(player: PlayerEntity) {
        viewModelScope.launch {
            repository.deletePlayer(player.id)
            if (_showcasePlayer.value?.id == player.id) {
                _showcasePlayer.value = null
            }
            if (_draft.value.id == player.id) {
                _draft.update { it.copy(id = 0) }
            }
            _toastMessage.value = "Carte supprimée"
        }
    }

    // ---- CAREER MODES ----

    fun selectCareerMode(mode: CareerModeType) {
        saveCareerTransform { it.copy(selectedModeId = mode.id) }
    }

    fun selectTrainingFocus(focus: TrainingFocus) {
        saveCareerTransform { it.copy(trainingFocusName = focus.name) }
    }

    fun runTrainingSession() {
        val state = careerState.value
        val focus = state.trainingFocus
        _draft.update { p ->
            when (focus.statKey) {
                "pace" -> p.copy(pace = (p.pace + 1).coerceAtMost(99))
                "shooting" -> p.copy(shooting = (p.shooting + 1).coerceAtMost(99))
                "passing" -> p.copy(passing = (p.passing + 1).coerceAtMost(99))
                "dribbling" -> p.copy(dribbling = (p.dribbling + 1).coerceAtMost(99))
                "defending" -> p.copy(defending = (p.defending + 1).coerceAtMost(99))
                "physical" -> p.copy(physical = (p.physical + 1).coerceAtMost(99))
                else -> p
            }
        }
        saveCareerTransform {
            it.copy(
                xp = (it.xp + 25).coerceAtMost(100),
                morale = (it.morale + 4).coerceAtMost(99),
                marketValueMillions = (it.marketValueMillions + 1).coerceAtMost(250),
                lastMatchSummary = "Séance ${focus.label} validée : +1 ${focus.shortCode} !"
            )
        }
        _toastMessage.value = "+1 ${focus.shortCode} à l'entraînement !"
    }

    fun launchPlayerMatch() {
        val playerClub = _draft.value.club
        val sameLeague = RealClubsCatalog.byLeague(playerClub.leagueId).filter { it.id != playerClub.id }
        val opponent = (if (sameLeague.isNotEmpty()) sameLeague else RealClubsCatalog.clubs.filter { it.id != playerClub.id }).random()
        val scenario = CareerCatalog.keyMoments.random()
        _activeKeyMoment.value = ActiveKeyMoment(opponent, scenario)
    }

    fun dismissKeyMoment() {
        _activeKeyMoment.value = null
    }

    fun resolveKeyMoment(choice: MomentChoice) {
        val active = _activeKeyMoment.value ?: return
        val player = _draft.value
        val statVal = when (choice.statTag) {
            "pace" -> player.pace
            "shooting" -> player.shooting
            "passing" -> player.passing
            "dribbling" -> player.dribbling
            "defending" -> player.defending
            "physical" -> player.physical
            else -> 75
        }
        val chance = (statVal + 8).coerceIn(45, 95)
        val success = Random.nextInt(100) < chance

        var teamGoals = Random.nextInt(0, 3)
        var oppGoals = Random.nextInt(0, 3)
        var addGoal = 0
        var addAssist = 0

        if (success) {
            if (choice.isGoalChance) {
                teamGoals += 1
                addGoal = 1
            } else {
                addAssist = 1
                teamGoals += 1
            }
        } else if (!choice.isGoalChance) {
            oppGoals += 1
        }

        val pts = when {
            teamGoals > oppGoals -> 3
            teamGoals == oppGoals -> 1
            else -> 0
        }
        val nextDay = careerState.value.matchday + 1
        val nextSeason = if (nextDay > 38) careerState.value.season + 1 else careerState.value.season
        val wrappedDay = if (nextDay > 38) 1 else nextDay
        val summary = "${player.club.shortCode} $teamGoals - $oppGoals ${active.opponent.shortCode} • ${if (success) choice.successText else choice.failText}"

        saveCareerTransform { s ->
            s.copy(
                season = nextSeason,
                matchday = wrappedDay,
                matchesPlayed = s.matchesPlayed + 1,
                goals = s.goals + addGoal,
                assists = s.assists + addAssist,
                leaguePoints = if (nextDay > 38) pts else s.leaguePoints + pts,
                morale = (s.morale + if (success) 6 else -4).coerceIn(30, 99),
                marketValueMillions = (s.marketValueMillions + if (success) 3 else 0).coerceAtMost(280),
                xp = (s.xp + if (success) 35 else 15) % 100,
                lastMatchScore = "$teamGoals - $oppGoals",
                lastMatchSummary = summary
            )
        }
        _activeKeyMoment.value = null
        _toastMessage.value = if (success) "Moment clé réussi !" else "Match terminé ($teamGoals-$oppGoals)"
    }

    fun acceptTransferOffer(targetClub: Club) {
        _draft.update { it.copy(clubId = targetClub.id) }
        saveCareerTransform {
            it.copy(
                managerClubId = targetClub.id,
                marketValueMillions = (it.marketValueMillions + 8).coerceAtMost(280),
                morale = (it.morale + 10).coerceAtMost(99),
                lastMatchSummary = "Transfert officiel vers ${targetClub.name} !"
            )
        }
        _toastMessage.value = "Bienvenue à ${targetClub.name} !"
    }

    // Manager Career
    fun selectManagerTactic(tactic: ManagerTactic) {
        saveCareerTransform { it.copy(managerTacticName = tactic.name) }
    }

    fun simulateManagerMatchday() {
        val state = careerState.value
        val club = state.managerClub
        val sameLeague = RealClubsCatalog.byLeague(club.leagueId).filter { it.id != club.id }
        val opponent = (if (sameLeague.isNotEmpty()) sameLeague else RealClubsCatalog.clubs).random()

        val ourAttack = club.attack + state.managerAttackBonus + state.managerTactic.attackBoost
        val ourDefense = club.defense + state.managerDefenseBonus + state.managerTactic.defenseBoost
        val ourGoals = ((ourAttack - opponent.defense) / 6 + Random.nextInt(1, 3)).coerceIn(0, 5)
        val oppGoals = ((opponent.attack - ourDefense) / 6 + Random.nextInt(0, 3)).coerceIn(0, 4)

        val win = ourGoals > oppGoals
        val draw = ourGoals == oppGoals
        val nextDay = if (state.managerMatchday >= 38) 1 else state.managerMatchday + 1
        val resultLabel = when {
            win -> "Victoire"
            draw -> "Nul"
            else -> "Défaite"
        }

        saveCareerTransform { s ->
            s.copy(
                managerWins = s.managerWins + if (win) 1 else 0,
                managerDraws = s.managerDraws + if (draw) 1 else 0,
                managerLosses = s.managerLosses + if (!win && !draw) 1 else 0,
                managerMatchday = nextDay,
                managerBudgetMillions = s.managerBudgetMillions + if (win) 6 else 2,
                boardConfidence = (s.boardConfidence + when {
                    win -> 5
                    draw -> 0
                    else -> -6
                }).coerceIn(15, 100),
                managerLastSummary = "$resultLabel vs ${opponent.name} ($ourGoals - $oppGoals) · Tactique ${s.managerTactic.label}"
            )
        }
        _toastMessage.value = "$resultLabel $ourGoals - $oppGoals vs ${opponent.shortCode}"
    }

    fun signManagerTarget(target: ManagerSigningTarget) {
        val state = careerState.value
        if (state.managerBudgetMillions < target.costMillions) {
            _toastMessage.value = "Budget insuffisant (${state.managerBudgetMillions} M€)"
            return
        }
        saveCareerTransform { s ->
            s.copy(
                managerBudgetMillions = s.managerBudgetMillions - target.costMillions,
                managerAttackBonus = (s.managerAttackBonus + target.attBonus).coerceAtMost(15),
                managerDefenseBonus = (s.managerDefenseBonus + target.defBonus).coerceAtMost(15),
                boardConfidence = (s.boardConfidence + 4).coerceAtMost(100),
                managerLastSummary = "Recrue signée : ${target.name} (${target.costMillions} M€) !"
            )
        }
        _toastMessage.value = "${target.name} rejoint ton club !"
    }

    // Street -> Ballon d'Or Original Career Mode
    fun makeStreetChoice(isChoiceA: Boolean) {
        val state = careerState.value
        val event = CareerCatalog.streetEvents[state.streetStep % CareerCatalog.streetEvents.size]
        val dRep = if (isChoiceA) event.choiceADeltaRep else event.choiceBDeltaRep
        val dFlair = if (isChoiceA) event.choiceADeltaFlair else event.choiceBDeltaFlair
        val dDisc = if (isChoiceA) event.choiceADeltaDisc else event.choiceBDeltaDisc
        val prevStage = state.streetStage
        val nextRep = (state.streetReputation + dRep).coerceIn(0, 100)
        val nextStage = when {
            nextRep >= StreetStage.BALLON_DOR.minReputation -> StreetStage.BALLON_DOR
            nextRep >= StreetStage.EUROPE.minReputation -> StreetStage.EUROPE
            nextRep >= StreetStage.ACADEMY.minReputation -> StreetStage.ACADEMY
            else -> StreetStage.STREET
        }
        val leveledUp = nextStage.level > prevStage.level
        val wonBallonDor = nextRep >= 100

        if (leveledUp) {
            _draft.update {
                it.copy(
                    dribbling = (it.dribbling + 2).coerceAtMost(99),
                    pace = (it.pace + 1).coerceAtMost(99),
                    shooting = (it.shooting + 1).coerceAtMost(99)
                )
            }
        }

        val summary = if (wonBallonDor) {
            "BALLON D'OR REMPORTÉ ! Ta légende entre dans l'histoire !"
        } else if (leveledUp) {
            "NOUVEAU PALIER : ${nextStage.title} ! Ton joueur gagne +GEN !"
        } else {
            "${if (isChoiceA) event.choiceALabel else event.choiceBLabel} → ${if (isChoiceA) event.choiceAEffect else event.choiceBEffect}"
        }

        saveCareerTransform { s ->
            s.copy(
                streetReputation = if (wonBallonDor) 100 else nextRep,
                streetFlair = (s.streetFlair + dFlair).coerceIn(0, 100),
                streetDiscipline = (s.streetDiscipline + dDisc).coerceIn(0, 100),
                streetStep = s.streetStep + 1,
                streetTrophies = s.streetTrophies + if (wonBallonDor) 1 else 0,
                streetLastSummary = summary
            )
        }
        _toastMessage.value = if (wonBallonDor) "Ballon d'Or gagné !" else if (leveledUp) "Palier : ${nextStage.title}" else "Choix enregistré !"
    }

    fun resetStreetRun() {
        saveCareerTransform {
            it.copy(
                streetReputation = 12,
                streetFlair = 34,
                streetDiscipline = 28,
                streetStep = 0,
                streetLastSummary = "Nouvelle ascension depuis le city stade !"
            )
        }
        _toastMessage.value = "Nouvelle saison Rue lancée"
    }

    private fun saveCareerTransform(transform: (CareerStateEntity) -> CareerStateEntity) {
        viewModelScope.launch {
            val next = transform(careerState.value)
            repository.saveCareerState(next)
        }
    }

    private fun rebalanceToBudget(player: PlayerEntity) {
        val total = player.statTotal
        if (total <= CAREER_BUDGET_POINTS) return
        val factor = CAREER_BUDGET_POINTS.toFloat() / total.toFloat()
        _draft.value = player.copy(
            pace = (player.pace * factor).toInt().coerceIn(40, 99),
            shooting = (player.shooting * factor).toInt().coerceIn(40, 99),
            passing = (player.passing * factor).toInt().coerceIn(40, 99),
            dribbling = (player.dribbling * factor).toInt().coerceIn(40, 99),
            defending = (player.defending * factor).toInt().coerceIn(40, 99),
            physical = (player.physical * factor).toInt().coerceIn(40, 99)
        )
    }

    class Factory(private val repository: PlayerRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return PlayerStudioViewModel(repository) as T
        }
    }
}
