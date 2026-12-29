package com.example.data.model

import androidx.compose.ui.graphics.Color

enum class CrestPattern {
    STRIPES,
    HALVES,
    DIAGONAL,
    CHEVRON,
    SOLID_RING,
    CROSS,
    DIAMOND
}

enum class CrestShape {
    SHIELD,
    CIRCLE,
    HEX,
    MODERN
}

data class League(
    val id: String,
    val name: String,
    val country: String,
    val flag: String,
    val accent: Color
)

data class Club(
    val id: String,
    val name: String,
    val shortCode: String,
    val leagueId: String,
    val city: String,
    val stadium: String,
    val primaryColor: Color,
    val secondaryColor: Color,
    val accentColor: Color,
    val crestPattern: CrestPattern,
    val crestShape: CrestShape,
    val attack: Int,
    val midfield: Int,
    val defense: Int,
    val stars: Float
) {
    val league: League
        get() = RealClubsCatalog.leagueById(leagueId)

    val rating: Int
        get() = (attack + midfield + defense) / 3
}

object RealClubsCatalog {
    val leagues = listOf(
        League("ligue1", "Ligue 1", "France", "🇫🇷", Color(0xFF38BDF8)),
        League("laliga", "LaLiga", "Espagne", "🇪🇸", Color(0xFFFF5D5D)),
        League("epl", "Premier League", "Angleterre", "🏴󠁧󠁢󠁥󠁮󠁧󠁿", Color(0xFFC084FC)),
        League("seriea", "Serie A", "Italie", "🇮🇹", Color(0xFF22C55E)),
        League("bundesliga", "Bundesliga", "Allemagne", "🇩🇪", Color(0xFFF59E0B)),
        League("world", "Monde", "International", "🌍", Color(0xFFFFD166))
    )

    val clubs = listOf(
        // LIGUE 1
        Club("psg", "Paris Saint-Germain", "PSG", "ligue1", "Paris", "Parc des Princes",
            Color(0xFF0A224E), Color(0xFFDA291C), Color(0xFFFFFFFF), CrestPattern.STRIPES, CrestShape.CIRCLE, 87, 84, 83, 5f),
        Club("om", "Olympique de Marseille", "OM", "ligue1", "Marseille", "Orange Vélodrome",
            Color(0xFF009FE3), Color(0xFFFFFFFF), Color(0xFFD4AF37), CrestPattern.CROSS, CrestShape.SHIELD, 81, 79, 78, 4f),
        Club("ol", "Olympique Lyonnais", "OL", "ligue1", "Lyon", "Groupama Stadium",
            Color(0xFFFFFFFF), Color(0xFF003DA5), Color(0xFFDA291C), CrestPattern.CHEVRON, CrestShape.SHIELD, 79, 78, 76, 4f),
        Club("asm", "AS Monaco", "ASM", "ligue1", "Monaco", "Stade Louis-II",
            Color(0xFFE30613), Color(0xFFFFFFFF), Color(0xFFD4AF37), CrestPattern.DIAGONAL, CrestShape.SHIELD, 82, 80, 79, 4f),
        Club("lille", "LOSC Lille", "LIL", "ligue1", "Lille", "Stade Pierre-Mauroy",
            Color(0xFFD91E2A), Color(0xFF1A2952), Color(0xFFFFFFFF), CrestPattern.CHEVRON, CrestShape.HEX, 80, 80, 80, 4f),
        Club("lens", "RC Lens", "RCL", "ligue1", "Lens", "Stade Bollaert-Delelis",
            Color(0xFFEC1C24), Color(0xFFFFD100), Color(0xFF111827), CrestPattern.HALVES, CrestShape.SHIELD, 77, 77, 78, 3.5f),
        Club("nice", "OGC Nice", "NIC", "ligue1", "Nice", "Allianz Riviera",
            Color(0xFFDA291C), Color(0xFF111111), Color(0xFFD4AF37), CrestPattern.STRIPES, CrestShape.MODERN, 77, 77, 79, 3.5f),

        // LALIGA
        Club("rma", "Real Madrid", "RMA", "laliga", "Madrid", "Santiago Bernabéu",
            Color(0xFFFFFFFF), Color(0xFFD4AF37), Color(0xFF3E3B78), CrestPattern.SOLID_RING, CrestShape.CIRCLE, 91, 88, 86, 5f),
        Club("bar", "FC Barcelona", "BAR", "laliga", "Barcelone", "Spotify Camp Nou",
            Color(0xFF004D98), Color(0xFFA50044), Color(0xFFEDBB00), CrestPattern.STRIPES, CrestShape.SHIELD, 88, 87, 84, 5f),
        Club("atm", "Atlético de Madrid", "ATM", "laliga", "Madrid", "Riyadh Air Metropolitano",
            Color(0xFFCB3524), Color(0xFFFFFFFF), Color(0xFF1D3461), CrestPattern.STRIPES, CrestShape.SHIELD, 84, 83, 84, 4.5f),
        Club("ath", "Athletic Club", "ATH", "laliga", "Bilbao", "San Mamés",
            Color(0xFFEE2523), Color(0xFFFFFFFF), Color(0xFF111827), CrestPattern.STRIPES, CrestShape.MODERN, 80, 79, 80, 4f),
        Club("rso", "Real Sociedad", "RSO", "laliga", "Saint-Sébastien", "Reale Arena",
            Color(0xFF0067B1), Color(0xFFFFFFFF), Color(0xFFD4AF37), CrestPattern.STRIPES, CrestShape.CIRCLE, 78, 81, 79, 4f),
        Club("sev", "Sevilla FC", "SEV", "laliga", "Séville", "Ramón Sánchez-Pizjuán",
            Color(0xFFFFFFFF), Color(0xFFD00027), Color(0xFFD4AF37), CrestPattern.DIAGONAL, CrestShape.SHIELD, 77, 77, 77, 3.5f),
        Club("vil", "Villarreal CF", "VIL", "laliga", "Villarreal", "Estadio de la Cerámica",
            Color(0xFFFDE047), Color(0xFF005DAA), Color(0xFF111827), CrestPattern.SOLID_RING, CrestShape.MODERN, 80, 78, 77, 4f),

        // PREMIER LEAGUE
        Club("mci", "Manchester City", "MCI", "epl", "Manchester", "Etihad Stadium",
            Color(0xFF6CABDD), Color(0xFFFFFFFF), Color(0xFF1C2C5B), CrestPattern.SOLID_RING, CrestShape.CIRCLE, 88, 88, 85, 5f),
        Club("ars", "Arsenal", "ARS", "epl", "Londres", "Emirates Stadium",
            Color(0xFFEF0107), Color(0xFFFFFFFF), Color(0xFF063672), CrestPattern.HALVES, CrestShape.SHIELD, 85, 86, 87, 5f),
        Club("liv", "Liverpool", "LIV", "epl", "Liverpool", "Anfield",
            Color(0xFFC8102E), Color(0xFF00B2A9), Color(0xFFF6EB61), CrestPattern.SOLID_RING, CrestShape.MODERN, 88, 85, 86, 5f),
        Club("che", "Chelsea", "CHE", "epl", "Londres", "Stamford Bridge",
            Color(0xFF034694), Color(0xFFFFFFFF), Color(0xFFDBA111), CrestPattern.SOLID_RING, CrestShape.CIRCLE, 83, 83, 81, 4.5f),
        Club("mun", "Manchester United", "MUN", "epl", "Manchester", "Old Trafford",
            Color(0xFFDA291C), Color(0xFF111111), Color(0xFFFBE122), CrestPattern.CHEVRON, CrestShape.SHIELD, 82, 81, 80, 4.5f),
        Club("tot", "Tottenham Hotspur", "TOT", "epl", "Londres", "Tottenham Stadium",
            Color(0xFFFFFFFF), Color(0xFF132257), Color(0xFF94A3B8), CrestPattern.DIAGONAL, CrestShape.MODERN, 83, 80, 81, 4.5f),
        Club("new", "Newcastle United", "NEW", "epl", "Newcastle", "St James' Park",
            Color(0xFF111827), Color(0xFFFFFFFF), Color(0xFF00B6F0), CrestPattern.STRIPES, CrestShape.SHIELD, 82, 83, 81, 4.5f),
        Club("avl", "Aston Villa", "AVL", "epl", "Birmingham", "Villa Park",
            Color(0xFF670E36), Color(0xFF95BFE5), Color(0xFFFEE505), CrestPattern.HALVES, CrestShape.SHIELD, 82, 81, 80, 4f),

        // SERIE A
        Club("int", "Inter Milan", "INT", "seriea", "Milan", "Giuseppe Meazza",
            Color(0xFF010E80), Color(0xFF0A0A0A), Color(0xFFD4AF37), CrestPattern.STRIPES, CrestShape.CIRCLE, 86, 86, 86, 5f),
        Club("mil", "AC Milan", "MIL", "seriea", "Milan", "San Siro",
            Color(0xFFFB090B), Color(0xFF111111), Color(0xFFD4AF37), CrestPattern.STRIPES, CrestShape.SHIELD, 84, 82, 82, 4.5f),
        Club("juv", "Juventus", "JUV", "seriea", "Turin", "Allianz Stadium",
            Color(0xFF111111), Color(0xFFFFFFFF), Color(0xFFD4AF37), CrestPattern.STRIPES, CrestShape.MODERN, 83, 82, 84, 4.5f),
        Club("nap", "SSC Napoli", "NAP", "seriea", "Naples", "Stadio Maradona",
            Color(0xFF12A0D7), Color(0xFFFFFFFF), Color(0xFF003C82), CrestPattern.SOLID_RING, CrestShape.CIRCLE, 82, 82, 81, 4.5f),
        Club("rom", "AS Roma", "ROM", "seriea", "Rome", "Stadio Olimpico",
            Color(0xFF8E1F2F), Color(0xFFF0BC42), Color(0xFF111111), CrestPattern.CHEVRON, CrestShape.SHIELD, 81, 80, 80, 4f),
        Club("ata", "Atalanta", "ATA", "seriea", "Bergame", "Gewiss Stadium",
            Color(0xFF1E71B8), Color(0xFF111111), Color(0xFFFFFFFF), CrestPattern.STRIPES, CrestShape.CIRCLE, 83, 82, 81, 4.5f),
        Club("laz", "SS Lazio", "LAZ", "seriea", "Rome", "Stadio Olimpico",
            Color(0xFF87D8F7), Color(0xFFFFFFFF), Color(0xFF1E3A8A), CrestPattern.DIAMOND, CrestShape.HEX, 80, 79, 79, 4f),

        // BUNDESLIGA
        Club("fcb", "Bayern Munich", "FCB", "bundesliga", "Munich", "Allianz Arena",
            Color(0xFFDC052D), Color(0xFFFFFFFF), Color(0xFF0066B2), CrestPattern.DIAMOND, CrestShape.CIRCLE, 89, 86, 85, 5f),
        Club("bvb", "Borussia Dortmund", "BVB", "bundesliga", "Dortmund", "Signal Iduna Park",
            Color(0xFFFDE100), Color(0xFF111111), Color(0xFFFFFFFF), CrestPattern.HALVES, CrestShape.CIRCLE, 84, 82, 82, 4.5f),
        Club("b04", "Bayer Leverkusen", "B04", "bundesliga", "Leverkusen", "BayArena",
            Color(0xFFE32221), Color(0xFF111111), Color(0xFFFDE047), CrestPattern.DIAGONAL, CrestShape.SHIELD, 85, 85, 84, 4.5f),
        Club("rbl", "RB Leipzig", "RBL", "bundesliga", "Leipzig", "Red Bull Arena",
            Color(0xFFFFFFFF), Color(0xFFDD0741), Color(0xFF001F47), CrestPattern.DIAGONAL, CrestShape.MODERN, 83, 81, 81, 4.5f),
        Club("sge", "Eintracht Francfort", "SGE", "bundesliga", "Francfort", "Deutsche Bank Park",
            Color(0xFF111111), Color(0xFFE1000F), Color(0xFFFFFFFF), CrestPattern.CROSS, CrestShape.CIRCLE, 81, 79, 78, 4f),
        Club("vfb", "VfB Stuttgart", "VFB", "bundesliga", "Stuttgart", "MHP Arena",
            Color(0xFFFFFFFF), Color(0xFFE32219), Color(0xFFFFD166), CrestPattern.CHEVRON, CrestShape.SHIELD, 80, 79, 79, 4f),

        // WORLD
        Club("mia", "Inter Miami CF", "MIA", "world", "Miami", "Chase Stadium",
            Color(0xFFF7B5CD), Color(0xFF111111), Color(0xFFFFFFFF), CrestPattern.SOLID_RING, CrestShape.CIRCLE, 82, 78, 73, 4f),
        Club("nsr", "Al-Nassr", "NSR", "world", "Riyad", "Al-Awwal Park",
            Color(0xFFFACC15), Color(0xFF1D4ED8), Color(0xFFFFFFFF), CrestPattern.HALVES, CrestShape.SHIELD, 84, 79, 77, 4f),
        Club("hil", "Al-Hilal", "HIL", "world", "Riyad", "Kingdom Arena",
            Color(0xFF0057B8), Color(0xFFFFFFFF), Color(0xFFD4AF37), CrestPattern.CHEVRON, CrestShape.MODERN, 84, 83, 81, 4.5f),
        Club("slb", "SL Benfica", "SLB", "world", "Lisbonne", "Estádio da Luz",
            Color(0xFFEF2B2D), Color(0xFFFFFFFF), Color(0xFFD4AF37), CrestPattern.CHEVRON, CrestShape.SHIELD, 81, 81, 81, 4f),
        Club("fcp", "FC Porto", "FCP", "world", "Porto", "Estádio do Dragão",
            Color(0xFF004289), Color(0xFFFFFFFF), Color(0xFFD4AF37), CrestPattern.STRIPES, CrestShape.SHIELD, 80, 80, 81, 4f),
        Club("aja", "AFC Ajax", "AJA", "world", "Amsterdam", "Johan Cruijff ArenA",
            Color(0xFFFFFFFF), Color(0xFFD2122E), Color(0xFF111111), CrestPattern.STRIPES, CrestShape.CIRCLE, 79, 78, 77, 4f),
        Club("scp", "Sporting CP", "SCP", "world", "Lisbonne", "Estádio José Alvalade",
            Color(0xFF008057), Color(0xFFFFFFFF), Color(0xFFD4AF37), CrestPattern.STRIPES, CrestShape.SHIELD, 83, 81, 80, 4.5f)
    )

    fun leagueById(id: String): League =
        leagues.firstOrNull { it.id == id } ?: leagues.first()

    fun byId(id: String): Club =
        clubs.firstOrNull { it.id == id } ?: clubs.first()

    fun byLeague(leagueId: String?): List<Club> =
        if (leagueId == null) clubs else clubs.filter { it.leagueId == leagueId }
}
