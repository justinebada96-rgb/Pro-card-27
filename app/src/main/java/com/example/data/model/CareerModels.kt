package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class CareerModeType(
    val id: String,
    val title: String,
    val badge: String,
    val description: String
) {
    PLAYER(
        id = "player",
        title = "Carrière Joueur",
        badge = "FC27 PRO",
        description = "Entraînement, journées de championnat, moments clés décisifs, progression GEN et mercato vers de vrais clubs."
    ),
    MANAGER(
        id = "manager",
        title = "Carrière Manager",
        badge = "FC27 COACH",
        description = "Prends les commandes d'un vrai club, gère ta tactique, ton budget transferts, ton recrutement et la confiance du conseil."
    ),
    STREET_LEGEND(
        id = "street",
        title = "Rue → Ballon d'Or",
        badge = "MODE INÉDIT",
        description = "Du city stade de quartier au gala mondial : fais des choix de carrière, développe ta Hype et décroche le Ballon d'Or."
    )
}

enum class TrainingFocus(val label: String, val statKey: String, val shortCode: String) {
    PACE("Sprinter Pro", "pace", "VIT"),
    SHOOTING("Finition clinique", "shooting", "TIR"),
    PASSING("Vision & Passes", "passing", "PAS"),
    DRIBBLING("Dribble & Flair", "dribbling", "DRI"),
    DEFENDING("Duel défensif", "defending", "DEF"),
    PHYSICAL("Puissance athlétique", "physical", "PHY")
}

enum class ManagerTactic(val label: String, val bonusLabel: String, val attackBoost: Int, val defenseBoost: Int) {
    GEGENPRESS("Gegenpress", "+ATT / Risque DEF", 4, -1),
    TIKI_TAKA("Tiki-Taka", "Équilibre Possession", 2, 2),
    COUNTER("Contre-attaque", "+Vitesse Transitions", 3, 1),
    LOW_BLOCK("Bloc bas", "+Solidité Défensive", -1, 5)
}

enum class StreetStage(val level: Int, val title: String, val minReputation: Int, val rewardLabel: String) {
    STREET(1, "City Stade (5v5)", 0, "Quartier natal"),
    ACADEMY(2, "Académie Pro", 25, "Contrat jeune +1 GEN"),
    EUROPE(3, "Ligue Européenne", 55, "Titulaire pro +2 GEN"),
    BALLON_DOR(4, "Gala Ballon d'Or", 85, "Statut Légende Mondiale")
}

data class KeyMomentScenario(
    val minute: Int,
    val title: String,
    val prompt: String,
    val optionA: MomentChoice,
    val optionB: MomentChoice
)

data class MomentChoice(
    val label: String,
    val statTag: String,
    val successText: String,
    val failText: String,
    val isGoalChance: Boolean
)

data class StreetStoryEvent(
    val id: String,
    val title: String,
    val situation: String,
    val choiceALabel: String,
    val choiceAEffect: String,
    val choiceADeltaRep: Int,
    val choiceADeltaFlair: Int,
    val choiceADeltaDisc: Int,
    val choiceBLabel: String,
    val choiceBEffect: String,
    val choiceBDeltaRep: Int,
    val choiceBDeltaFlair: Int,
    val choiceBDeltaDisc: Int
)

data class ManagerSigningTarget(
    val id: String,
    val name: String,
    val role: String,
    val rating: Int,
    val costMillions: Int,
    val attBonus: Int,
    val defBonus: Int
)

data class MatchResultLog(
    val matchday: Int,
    val opponentName: String,
    val opponentCode: String,
    val teamGoals: Int,
    val oppGoals: Int,
    val summary: String,
    val playerContribution: String
)

object CareerCatalog {
    val keyMoments = listOf(
        KeyMomentScenario(
            minute = 78,
            title = "Face-à-face brûlant",
            prompt = "Tu pars dans le dos de la défense seul face au gardien.",
            optionA = MomentChoice("Frappe enroulée", "shooting", "BUUUT ! Lucarne opposée imparable !", "Le gardien détourne du bout des gants.", true),
            optionB = MomentChoice("Crochet + passe décisive", "dribbling", "Passe lumineuse ! Ton coéquipier conclut !", "Le défenseur revient in extremis.", false)
        ),
        KeyMomentScenario(
            minute = 64,
            title = "Coup franc à 22 mètres",
            prompt = "Le stade retient son souffle avant ta prise d'élan.",
            optionA = MomentChoice("Envelopper au-dessus du mur", "passing", "Chef-d'œuvre ! Ça retombe sous la barre !", "Écrasé dans le mur adverse.", true),
            optionB = MomentChoice("Frappe puissante côté ouvert", "physical", "Missile imparable ! Filets déchirés !", "Au-dessus de la transversale.", true)
        ),
        KeyMomentScenario(
            minute = 88,
            title = "Dernière contre-attaque",
            prompt = "Plus que quelques secondes pour faire basculer le match.",
            optionA = MomentChoice("Accélération foudroyante", "pace", "Tu déposes deux défenseurs et marques !", "Rattrapé à l'entrée de la surface.", true),
            optionB = MomentChoice("Ouverture laser dans l'espace", "passing", "Passe millimétrée décisive !", "Interceptée par le capitaine adverse.", false)
        ),
        KeyMomentScenario(
            minute = 52,
            title = "Duel décisif dans la zone",
            prompt = "L'attaquant adverse arme une frappe dangereuse.",
            optionA = MomentChoice("Tacle glissé parfait", "defending", "Intervention héroïque ! Contre lancé !", "Léger retard, faute sifflée.", false),
            optionB = MomentChoice("Épaule contre épaule", "physical", "Tu récupères le ballon en puissance !", "Tu te fais déborder sur l'extérieur.", false)
        )
    )

    val streetEvents = listOf(
        StreetStoryEvent(
            id = "scout_night",
            title = "Recruteur dans l'ombre",
            situation = "Un match 5v5 sous les lampadaires attire un recruteur d'un grand club européen.",
            choiceALabel = "Tenter un petit pont décisif",
            choiceAEffect = "+14 Hype, +12 Flair, -3 Discipline",
            choiceADeltaRep = 14, choiceADeltaFlair = 12, choiceADeltaDisc = -3,
            choiceBLabel = "Jouer collectif et propre",
            choiceBEffect = "+10 Hype, +2 Flair, +12 Discipline",
            choiceBDeltaRep = 10, choiceBDeltaFlair = 2, choiceBDeltaDisc = 12
        ),
        StreetStoryEvent(
            id = "agent_offer",
            title = "Offre d'un sponsor viral",
            situation = "Une marque de crampons te propose un tournage la veille de la finale locale.",
            choiceALabel = "Tourner la pub (Buzz viral)",
            choiceAEffect = "+16 Hype, +6 Flair, -6 Discipline",
            choiceADeltaRep = 16, choiceADeltaFlair = 6, choiceADeltaDisc = -6,
            choiceBLabel = "Rester focus à l'entraînement",
            choiceBEffect = "+6 Hype, +4 Flair, +15 Discipline",
            choiceBDeltaRep = 6, choiceBDeltaFlair = 4, choiceBDeltaDisc = 15
        ),
        StreetStoryEvent(
            id = "captain_duel",
            title = "Défi du capitaine",
            situation = "Le vestiaire hésite avant un choc européen décisif.",
            choiceALabel = "Prendre le brassard et haranguer",
            choiceAEffect = "+12 Hype, +4 Flair, +10 Discipline",
            choiceADeltaRep = 12, choiceADeltaFlair = 4, choiceADeltaDisc = 10,
            choiceBLabel = "Répondre sur le terrain en solo",
            choiceBEffect = "+10 Hype, +14 Flair, -2 Discipline",
            choiceBDeltaRep = 10, choiceBDeltaFlair = 14, choiceBDeltaDisc = -2
        ),
        StreetStoryEvent(
            id = "media_clash",
            title = "Conférence électrique",
            situation = "Un journaliste doute que tu puisses rivaliser avec les meilleurs du monde.",
            choiceALabel = "Promettre un triplé demain",
            choiceAEffect = "+18 Hype, +8 Flair, -4 Discipline",
            choiceADeltaRep = 18, choiceADeltaFlair = 8, choiceADeltaDisc = -4,
            choiceBLabel = "Réponse humble & déterminée",
            choiceBEffect = "+9 Hype, +2 Flair, +14 Discipline",
            choiceBDeltaRep = 9, choiceBDeltaFlair = 2, choiceBDeltaDisc = 14
        )
    )

    val signingTargets = listOf(
        ManagerSigningTarget("sig_st", "Mateo Varga", "BU · Finisseur", 86, 48, 3, 0),
        ManagerSigningTarget("sig_cam", "Sandro Bellini", "MOC · Créateur", 85, 42, 2, 1),
        ManagerSigningTarget("sig_cb", "Ibrahima Diop", "DC · Roc", 84, 36, 0, 3),
        ManagerSigningTarget("sig_rw", "Kaito Sato", "AD · Dynamiteur", 83, 30, 2, 0),
        ManagerSigningTarget("sig_cdm", "Nassim Haddad", "MDC · Sentinelle", 82, 26, 1, 2),
        ManagerSigningTarget("sig_gk", "Tomas Novak", "G · Mur", 85, 32, 0, 3)
    )
}

@Entity(tableName = "career_state")
data class CareerStateEntity(
    @PrimaryKey val id: Int = 1,
    val selectedModeId: String = CareerModeType.PLAYER.id,
    // Player Career
    val season: Int = 1,
    val matchday: Int = 1,
    val matchesPlayed: Int = 0,
    val goals: Int = 0,
    val assists: Int = 0,
    val leaguePoints: Int = 0,
    val marketValueMillions: Int = 22,
    val morale: Int = 82,
    val xp: Int = 0,
    val trainingFocusName: String = TrainingFocus.SHOOTING.name,
    val lastMatchSummary: String = "Prêt pour le coup d'envoi de ta saison pro.",
    val lastMatchScore: String = "-",
    // Manager Career
    val managerClubId: String = "psg",
    val managerTacticName: String = ManagerTactic.TIKI_TAKA.name,
    val managerBudgetMillions: Int = 110,
    val boardConfidence: Int = 78,
    val managerWins: Int = 0,
    val managerDraws: Int = 0,
    val managerLosses: Int = 0,
    val managerAttackBonus: Int = 0,
    val managerDefenseBonus: Int = 0,
    val managerMatchday: Int = 1,
    val managerLastSummary: String = "Définis ta tactique et lance la 1re journée.",
    // Street -> Ballon d'Or Story Mode
    val streetReputation: Int = 12,
    val streetFlair: Int = 34,
    val streetDiscipline: Int = 28,
    val streetStep: Int = 0,
    val streetTrophies: Int = 0,
    val streetLastSummary: String = "Tout commence sous les projecteurs du city stade.",
    val updatedAt: Long = System.currentTimeMillis()
) {
    val selectedMode: CareerModeType
        get() = CareerModeType.entries.firstOrNull { it.id == selectedModeId } ?: CareerModeType.PLAYER

    val trainingFocus: TrainingFocus
        get() = TrainingFocus.entries.firstOrNull { it.name == trainingFocusName } ?: TrainingFocus.SHOOTING

    val managerTactic: ManagerTactic
        get() = ManagerTactic.entries.firstOrNull { it.name == managerTacticName } ?: ManagerTactic.TIKI_TAKA

    val managerClub: Club
        get() = RealClubsCatalog.byId(managerClubId)

    val managerPoints: Int
        get() = managerWins * 3 + managerDraws

    val streetStage: StreetStage
        get() = when {
            streetReputation >= StreetStage.BALLON_DOR.minReputation -> StreetStage.BALLON_DOR
            streetReputation >= StreetStage.EUROPE.minReputation -> StreetStage.EUROPE
            streetReputation >= StreetStage.ACADEMY.minReputation -> StreetStage.ACADEMY
            else -> StreetStage.STREET
        }
}
