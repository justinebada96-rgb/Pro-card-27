package com.example.data.model

import androidx.compose.ui.graphics.Color
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlin.math.roundToInt

enum class PlayerPosition(val code: String, val label: String, val line: String) {
    ST("BU", "Buteur", "ATT"),
    LW("AG", "Ailier gauche", "ATT"),
    RW("AD", "Ailier droit", "ATT"),
    CAM("MOC", "Milieu off.", "MIL"),
    CM("MC", "Milieu central", "MIL"),
    CDM("MDC", "Milieu déf.", "MIL"),
    LB("DG", "Déf. gauche", "DEF"),
    CB("DC", "Déf. central", "DEF"),
    RB("DD", "Déf. droit", "DEF"),
    GK("G", "Gardien", "GAR")
}

enum class PreferredFoot(val label: String) {
    RIGHT("Droit"),
    LEFT("Gauche")
}

enum class CardTier(val label: String) {
    AUTO("Auto (GEN)"),
    BRONZE("Bronze"),
    SILVER("Argent"),
    GOLD("Or Rare"),
    STAR("Étoile"),
    HERO("Héros"),
    ICON("Icône")
}

enum class FaceShape(val label: String) {
    OVAL("Ovale"),
    SQUARE("Carré"),
    ANGULAR("Anguleux"),
    ROUND("Rond"),
    LONG("Allongé")
}

enum class EyeShape(val label: String) {
    CLASSIC("Classique"),
    SHARP("Perçant"),
    WIDE("Ouvert"),
    CALM("Posé"),
    FIERCE("Déterminé")
}

enum class EyebrowStyle(val label: String) {
    NATURAL("Naturels"),
    THICK("Épais"),
    ARCHED("Arqués"),
    SLIM("Fins"),
    STERN("Sévères")
}

enum class NoseStyle(val label: String) {
    SLIM("Fin"),
    CLASSIC("Classique"),
    BROAD("Large"),
    AQUILINE("Marqué")
}

enum class MouthStyle(val label: String) {
    DETERMINED("Déterminé"),
    SMILE("Sourire"),
    FOCUSED("Concentré"),
    PROUD("Fier")
}

enum class BeardStyle(val label: String) {
    NONE("Rasé"),
    STUBBLE("3 jours"),
    SHORT("Courte"),
    FULL("Fournie"),
    MUSTACHE("Moustache"),
    GOATEE("Bouc")
}

enum class HairStyle(val label: String) {
    BUZZ("Rasé"),
    SHORT("Court"),
    FADE("Dégradé"),
    CURLY("Bouclé"),
    AFRO("Afro"),
    DREADS("Dreads"),
    BRAIDS("Tresses"),
    BUN("Chignon"),
    QUIFF("Mèche"),
    MOHAWK("Crête"),
    CREW("Brosse"),
    MEDIUM("Mi-long")
}

enum class HeadbandStyle(val label: String) {
    NONE("Aucun"),
    THIN_BAND("Bandeau fin"),
    SPORT_BAND("Bandeau sport"),
    HEADGEAR("Casque")
}

enum class GlassesStyle(val label: String) {
    NONE("Aucune"),
    SPORT("Sport"),
    ROUND("Rondes"),
    AVIATOR("Aviateur")
}

enum class EarringStyle(val label: String) {
    NONE("Aucune"),
    GOLD_STUD("Puces or"),
    HOOPS("Anneaux"),
    DIAMOND("Diamant")
}

enum class NeckStyle(val label: String) {
    STANDARD("Standard"),
    TURTLENECK("Col montant"),
    SNOOD("Cache-cou")
}

enum class TattooStyle(val label: String) {
    NONE("Aucun"),
    STAR("Étoile"),
    BOLT("Éclair"),
    FLAME("Flamme")
}

enum class BootColorway(val label: String, val primary: Color, val accent: Color) {
    VOLT("Volt Pro", Color(0xFFB8FF2C), Color(0xFF0A0E17)),
    CRIMSON("Feu", Color(0xFFFF4D4D), Color(0xFFFFFFFF)),
    GLACIER("Glace", Color(0xFF38BDF8), Color(0xFFE0F2FE)),
    GOLD("Or Royal", Color(0xFFFFD166), Color(0xFF1F1A0D)),
    STEALTH("Obsidienne", Color(0xFF1E293B), Color(0xFF94A3B8))
}

enum class PlayStyle(val label: String) {
    FINESSE("Finesse"),
    ROCKET("Fusée"),
    TECHNIQUE("Technique"),
    POWER_SHOT("Frappe pure"),
    SLIDE("Tacle glissé"),
    LASER_PASS("Passe laser"),
    AERIAL("Jeu aérien"),
    WEAK_FOOT("Pied faible 5★")
}

data class NationOption(
    val code: String,
    val name: String,
    val flag: String
)

object PlayerCatalog {
    val skinTones = listOf(
        Color(0xFFF6D5C0), // Porcelain
        Color(0xFFEAC0A2), // Fair warm
        Color(0xFFDBA47D), // Light olive
        Color(0xFFC6865E), // Golden tan
        Color(0xFFA86B47), // Caramel
        Color(0xFF8B5436), // Bronze
        Color(0xFF6B3D26), // Deep chestnut
        Color(0xFF472818)  // Espresso
    )

    val hairColors = listOf(
        Color(0xFF17171A), // Jet black
        Color(0xFF342219), // Dark brown
        Color(0xFF5A3B28), // Chestnut
        Color(0xFF8D5D38), // Light brown
        Color(0xFFD6A856), // Blonde
        Color(0xFFECE6D4), // Platinum
        Color(0xFFA53F2B), // Auburn/Red
        Color(0xFF8E9AAF), // Silver grey
        Color(0xFF38BDF8), // Ice blue
        Color(0xFFEF4444)  // Fire red
    )

    val eyeColors = listOf(
        Color(0xFF3E2723), // Dark brown
        Color(0xFF6D4C41), // Hazel brown
        Color(0xFF2E7D32), // Emerald green
        Color(0xFF1E88E5), // Ocean blue
        Color(0xFF78909C), // Storm grey
        Color(0xFFD4A017)  // Amber
    )

    val accessoryColors = listOf(
        Color(0xFFB8FF2C), // Pitch volt
        Color(0xFFFFFFFF), // White
        Color(0xFF111827), // Obsidian
        Color(0xFFFFD166), // Gold
        Color(0xFFEF4444), // Red
        Color(0xFF38BDF8)  // Cyan
    )

    val nations = listOf(
        NationOption("FRA", "France", "🇫🇷"),
        NationOption("BRA", "Brésil", "🇧🇷"),
        NationOption("ARG", "Argentine", "🇦🇷"),
        NationOption("ESP", "Espagne", "🇪🇸"),
        NationOption("POR", "Portugal", "🇵🇹"),
        NationOption("ENG", "Angleterre", "🏴󠁧󠁢󠁥󠁮󠁧󠁿"),
        NationOption("GER", "Allemagne", "🇩🇪"),
        NationOption("ITA", "Italie", "🇮🇹"),
        NationOption("NED", "Pays-Bas", "🇳🇱"),
        NationOption("BEL", "Belgique", "🇧🇪"),
        NationOption("MAR", "Maroc", "🇲🇦"),
        NationOption("SEN", "Sénégal", "🇸🇳"),
        NationOption("CIV", "Côte d'Ivoire", "🇨🇮"),
        NationOption("CMR", "Cameroun", "🇨🇲"),
        NationOption("DZA", "Algérie", "🇩🇿"),
        NationOption("NGA", "Nigeria", "🇳🇬"),
        NationOption("NOR", "Norvège", "🇳🇴"),
        NationOption("URU", "Uruguay", "🇺🇾"),
        NationOption("COL", "Colombie", "🇨🇴"),
        NationOption("CRO", "Croatie", "🇭🇷"),
        NationOption("JPN", "Japon", "🇯🇵"),
        NationOption("KOR", "Corée du Sud", "🇰🇷"),
        NationOption("USA", "États-Unis", "🇺🇸"),
        NationOption("CAN", "Canada", "🇨🇦")
    )

    fun nationByCode(code: String): NationOption =
        nations.firstOrNull { it.code == code } ?: nations.first()
}

data class StatArchetype(
    val id: String,
    val label: String,
    val position: PlayerPosition,
    val pace: Int,
    val shooting: Int,
    val passing: Int,
    val dribbling: Int,
    val defending: Int,
    val physical: Int,
    val suggestedPlayStyles: List<PlayStyle>
)

object StatArchetypes {
    val all = listOf(
        StatArchetype(
            "poacher", "Renard", PlayerPosition.ST,
            pace = 86, shooting = 91, passing = 70, dribbling = 82, defending = 36, physical = 80,
            suggestedPlayStyles = listOf(PlayStyle.FINESSE, PlayStyle.POWER_SHOT, PlayStyle.AERIAL)
        ),
        StatArchetype(
            "winger", "Ailier éclair", PlayerPosition.RW,
            pace = 94, shooting = 80, passing = 81, dribbling = 90, defending = 38, physical = 67,
            suggestedPlayStyles = listOf(PlayStyle.ROCKET, PlayStyle.TECHNIQUE, PlayStyle.FINESSE)
        ),
        StatArchetype(
            "maestro", "Maestro", PlayerPosition.CAM,
            pace = 80, shooting = 82, passing = 92, dribbling = 91, defending = 48, physical = 65,
            suggestedPlayStyles = listOf(PlayStyle.LASER_PASS, PlayStyle.TECHNIQUE, PlayStyle.WEAK_FOOT)
        ),
        StatArchetype(
            "box", "Box-to-Box", PlayerPosition.CM,
            pace = 79, shooting = 76, passing = 85, dribbling = 83, defending = 80, physical = 84,
            suggestedPlayStyles = listOf(PlayStyle.LASER_PASS, PlayStyle.POWER_SHOT, PlayStyle.SLIDE)
        ),
        StatArchetype(
            "wall", "Mur défensif", PlayerPosition.CB,
            pace = 74, shooting = 45, passing = 70, dribbling = 65, defending = 91, physical = 90,
            suggestedPlayStyles = listOf(PlayStyle.AERIAL, PlayStyle.SLIDE)
        ),
        StatArchetype(
            "keeper", "Gardien chat", PlayerPosition.GK,
            pace = 72, shooting = 48, passing = 79, dribbling = 74, defending = 90, physical = 86,
            suggestedPlayStyles = listOf(PlayStyle.LASER_PASS, PlayStyle.AERIAL)
        )
    )
}

@Entity(tableName = "players")
data class PlayerEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val firstName: String = "Kylian",
    val lastName: String = "Moreau",
    val shirtName: String = "MOREAU",
    val jerseyNumber: Int = 10,
    val nationCode: String = "FRA",
    val positionName: String = PlayerPosition.ST.name,
    val preferredFootName: String = PreferredFoot.RIGHT.name,
    val age: Int = 21,
    val heightCm: Int = 182,
    val weightKg: Int = 76,
    val clubId: String = "psg",
    val cardTierName: String = CardTier.AUTO.name,
    // Appearance
    val skinToneIndex: Int = 2,
    val faceShapeName: String = FaceShape.ANGULAR.name,
    val eyeShapeName: String = EyeShape.SHARP.name,
    val eyeColorIndex: Int = 0,
    val eyebrowStyleName: String = EyebrowStyle.THICK.name,
    val noseStyleName: String = NoseStyle.CLASSIC.name,
    val mouthStyleName: String = MouthStyle.DETERMINED.name,
    val beardStyleName: String = BeardStyle.STUBBLE.name,
    val hairStyleName: String = HairStyle.FADE.name,
    val hairColorIndex: Int = 0,
    val hasHighlights: Boolean = false,
    // Accessories
    val headbandStyleName: String = HeadbandStyle.NONE.name,
    val glassesStyleName: String = GlassesStyle.NONE.name,
    val earringStyleName: String = EarringStyle.NONE.name,
    val neckStyleName: String = NeckStyle.STANDARD.name,
    val tattooStyleName: String = TattooStyle.NONE.name,
    val accessoryColorIndex: Int = 0,
    val hasWristTape: Boolean = true,
    val hasGloves: Boolean = false,
    val bootColorwayName: String = BootColorway.VOLT.name,
    // Stats (40..99)
    val pace: Int = 88,
    val shooting: Int = 85,
    val passing: Int = 79,
    val dribbling: Int = 87,
    val defending: Int = 42,
    val physical: Int = 76,
    // Comma-separated PlayStyle names (up to 3)
    val playStylesCsv: String = "FINESSE,ROCKET",
    val updatedAt: Long = System.currentTimeMillis()
) {
    val position: PlayerPosition
        get() = PlayerPosition.entries.firstOrNull { it.name == positionName } ?: PlayerPosition.ST

    val preferredFoot: PreferredFoot
        get() = PreferredFoot.entries.firstOrNull { it.name == preferredFootName } ?: PreferredFoot.RIGHT

    val cardTier: CardTier
        get() = CardTier.entries.firstOrNull { it.name == cardTierName } ?: CardTier.AUTO

    val faceShape: FaceShape
        get() = FaceShape.entries.firstOrNull { it.name == faceShapeName } ?: FaceShape.OVAL

    val eyeShape: EyeShape
        get() = EyeShape.entries.firstOrNull { it.name == eyeShapeName } ?: EyeShape.CLASSIC

    val eyebrowStyle: EyebrowStyle
        get() = EyebrowStyle.entries.firstOrNull { it.name == eyebrowStyleName } ?: EyebrowStyle.NATURAL

    val noseStyle: NoseStyle
        get() = NoseStyle.entries.firstOrNull { it.name == noseStyleName } ?: NoseStyle.CLASSIC

    val mouthStyle: MouthStyle
        get() = MouthStyle.entries.firstOrNull { it.name == mouthStyleName } ?: MouthStyle.DETERMINED

    val beardStyle: BeardStyle
        get() = BeardStyle.entries.firstOrNull { it.name == beardStyleName } ?: BeardStyle.NONE

    val hairStyle: HairStyle
        get() = HairStyle.entries.firstOrNull { it.name == hairStyleName } ?: HairStyle.SHORT

    val headbandStyle: HeadbandStyle
        get() = HeadbandStyle.entries.firstOrNull { it.name == headbandStyleName } ?: HeadbandStyle.NONE

    val glassesStyle: GlassesStyle
        get() = GlassesStyle.entries.firstOrNull { it.name == glassesStyleName } ?: GlassesStyle.NONE

    val earringStyle: EarringStyle
        get() = EarringStyle.entries.firstOrNull { it.name == earringStyleName } ?: EarringStyle.NONE

    val neckStyle: NeckStyle
        get() = NeckStyle.entries.firstOrNull { it.name == neckStyleName } ?: NeckStyle.STANDARD

    val tattooStyle: TattooStyle
        get() = TattooStyle.entries.firstOrNull { it.name == tattooStyleName } ?: TattooStyle.NONE

    val bootColorway: BootColorway
        get() = BootColorway.entries.firstOrNull { it.name == bootColorwayName } ?: BootColorway.VOLT

    val playStyles: List<PlayStyle>
        get() = playStylesCsv
            .split(",")
            .mapNotNull { name -> PlayStyle.entries.firstOrNull { it.name == name.trim() } }

    val statTotal: Int
        get() = pace + shooting + passing + dribbling + defending + physical

    val displayName: String
        get() = "$firstName $lastName".trim().ifEmpty { "Nouveau Joueur" }

    val cardShortName: String
        get() = shirtName.trim().uppercase().ifEmpty { lastName.trim().uppercase() }.ifEmpty { "JOUEUR" }

    val skinColor: Color
        get() = PlayerCatalog.skinTones.getOrElse(skinToneIndex) { PlayerCatalog.skinTones[2] }

    val hairColor: Color
        get() = PlayerCatalog.hairColors.getOrElse(hairColorIndex) { PlayerCatalog.hairColors[0] }

    val eyeColor: Color
        get() = PlayerCatalog.eyeColors.getOrElse(eyeColorIndex) { PlayerCatalog.eyeColors[0] }

    val accessoryColor: Color
        get() = PlayerCatalog.accessoryColors.getOrElse(accessoryColorIndex) { PlayerCatalog.accessoryColors[0] }

    val nation: NationOption
        get() = PlayerCatalog.nationByCode(nationCode)

    val club: Club
        get() = RealClubsCatalog.byId(clubId)

    /**
     * Weighted FC-style overall rating (GEN) depending on player position.
     */
    val overall: Int
        get() {
            val weighted = when (position) {
                PlayerPosition.ST -> pace * 0.20 + shooting * 0.36 + passing * 0.08 + dribbling * 0.22 + defending * 0.02 + physical * 0.12
                PlayerPosition.LW, PlayerPosition.RW -> pace * 0.26 + shooting * 0.20 + passing * 0.18 + dribbling * 0.30 + defending * 0.01 + physical * 0.05
                PlayerPosition.CAM -> pace * 0.12 + shooting * 0.22 + passing * 0.29 + dribbling * 0.32 + defending * 0.01 + physical * 0.04
                PlayerPosition.CM -> pace * 0.08 + shooting * 0.12 + passing * 0.32 + dribbling * 0.22 + defending * 0.16 + physical * 0.10
                PlayerPosition.CDM -> pace * 0.08 + shooting * 0.04 + passing * 0.24 + dribbling * 0.12 + defending * 0.32 + physical * 0.20
                PlayerPosition.LB, PlayerPosition.RB -> pace * 0.25 + shooting * 0.02 + passing * 0.18 + dribbling * 0.12 + defending * 0.27 + physical * 0.16
                PlayerPosition.CB -> pace * 0.10 + shooting * 0.02 + passing * 0.08 + dribbling * 0.06 + defending * 0.44 + physical * 0.30
                PlayerPosition.GK -> pace * 0.08 + shooting * 0.02 + passing * 0.18 + dribbling * 0.12 + defending * 0.38 + physical * 0.22
            }
            return (weighted + 2.5).roundToInt().coerceIn(45, 99)
        }

    val resolvedCardTier: CardTier
        get() = if (cardTier != CardTier.AUTO) {
            cardTier
        } else {
            when {
                overall >= 93 -> CardTier.ICON
                overall >= 88 -> CardTier.STAR
                overall >= 75 -> CardTier.GOLD
                overall >= 65 -> CardTier.SILVER
                else -> CardTier.BRONZE
            }
        }
}
