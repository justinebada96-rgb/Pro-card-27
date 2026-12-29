package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.BeardStyle
import com.example.data.model.BootColorway
import com.example.data.model.CardTier
import com.example.data.model.EarringStyle
import com.example.data.model.EyeShape
import com.example.data.model.EyebrowStyle
import com.example.data.model.FaceShape
import com.example.data.model.GlassesStyle
import com.example.data.model.HairStyle
import com.example.data.model.HeadbandStyle
import com.example.data.model.MouthStyle
import com.example.data.model.NeckStyle
import com.example.data.model.NoseStyle
import com.example.data.model.PlayStyle
import com.example.data.model.PlayerCatalog
import com.example.data.model.PlayerEntity
import com.example.data.model.PlayerPosition
import com.example.data.model.PreferredFoot
import com.example.data.model.StatArchetype
import com.example.data.model.StatArchetypes
import com.example.data.model.TattooStyle
import com.example.ui.components.StatRadarCanvas
import com.example.ui.theme.BarlowCondensedFamily
import com.example.ui.theme.BorderGlass
import com.example.ui.theme.BroadcastCyan
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.MatchCoral
import com.example.ui.theme.MidnightTunnel
import com.example.ui.theme.MistGrey
import com.example.ui.theme.ObsidianPitch
import com.example.ui.theme.PitchVolt
import com.example.ui.theme.SlateDugout
import com.example.ui.theme.TrophyGold
import com.example.ui.viewmodel.CAREER_BUDGET_POINTS
import kotlin.math.roundToInt

@Composable
fun IdentityTabContent(
    player: PlayerEntity,
    onUpdate: ((PlayerEntity) -> PlayerEntity) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        val textFieldColors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = PitchVolt,
            unfocusedBorderColor = BorderGlass,
            focusedLabelColor = PitchVolt,
            unfocusedLabelColor = MistGrey,
            focusedTextColor = ChalkWhite,
            unfocusedTextColor = ChalkWhite,
            cursorColor = PitchVolt,
            focusedContainerColor = MidnightTunnel,
            unfocusedContainerColor = MidnightTunnel
        )

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = player.firstName,
                onValueChange = { v -> onUpdate { it.copy(firstName = v.take(18)) } },
                label = { Text("Prénom") },
                singleLine = true,
                colors = textFieldColors,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("first_name_input")
            )
            OutlinedTextField(
                value = player.lastName,
                onValueChange = { v -> onUpdate { it.copy(lastName = v.take(18)) } },
                label = { Text("Nom") },
                singleLine = true,
                colors = textFieldColors,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("last_name_input")
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = player.shirtName,
                onValueChange = { v -> onUpdate { it.copy(shirtName = v.take(14).uppercase()) } },
                label = { Text("Nom sur la carte") },
                singleLine = true,
                colors = textFieldColors,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("shirt_name_input")
            )
            NumberStepperBox(
                label = "N°",
                value = player.jerseyNumber,
                onDecrement = { onUpdate { it.copy(jerseyNumber = (it.jerseyNumber - 1).coerceIn(1, 99)) } },
                onIncrement = { onUpdate { it.copy(jerseyNumber = (it.jerseyNumber + 1).coerceIn(1, 99)) } }
            )
        }

        OptionChipSection(
            title = "Poste principal",
            options = PlayerPosition.entries,
            selected = player.position,
            label = { "${it.code} · ${it.label}" },
            onSelect = { pos -> onUpdate { it.copy(positionName = pos.name, hasGloves = pos == PlayerPosition.GK) } }
        )

        OptionChipSection(
            title = "Pied fort",
            options = PreferredFoot.entries,
            selected = player.preferredFoot,
            label = { it.label },
            onSelect = { foot -> onUpdate { it.copy(preferredFootName = foot.name) } }
        )

        SectionHeader("Nationalité")
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(end = 8.dp)
        ) {
            items(PlayerCatalog.nations, key = { it.code }) { nation ->
                SelectablePill(
                    text = "${nation.flag} ${nation.name}",
                    selected = player.nationCode == nation.code,
                    onClick = { onUpdate { it.copy(nationCode = nation.code) } }
                )
            }
        }

        OptionChipSection(
            title = "Design de carte",
            options = CardTier.entries,
            selected = player.cardTier,
            label = { it.label },
            onSelect = { tier -> onUpdate { it.copy(cardTierName = tier.name) } }
        )

        BioSlider("Âge", player.age, 16..40, "ans") { v -> onUpdate { it.copy(age = v) } }
        BioSlider("Taille", player.heightCm, 160..205, "cm") { v -> onUpdate { it.copy(heightCm = v) } }
        BioSlider("Poids", player.weightKg, 55..105, "kg") { v -> onUpdate { it.copy(weightKg = v) } }
    }
}

@Composable
fun FaceTabContent(
    player: PlayerEntity,
    onUpdate: ((PlayerEntity) -> PlayerEntity) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ColorSwatchRow(
            title = "Teint de peau",
            colors = PlayerCatalog.skinTones,
            selectedIndex = player.skinToneIndex,
            onSelect = { idx -> onUpdate { it.copy(skinToneIndex = idx) } }
        )

        OptionChipSection(
            title = "Forme du visage",
            options = FaceShape.entries,
            selected = player.faceShape,
            label = { it.label },
            onSelect = { v -> onUpdate { it.copy(faceShapeName = v.name) } }
        )

        OptionChipSection(
            title = "Forme des yeux",
            options = EyeShape.entries,
            selected = player.eyeShape,
            label = { it.label },
            onSelect = { v -> onUpdate { it.copy(eyeShapeName = v.name) } }
        )

        ColorSwatchRow(
            title = "Couleur des yeux",
            colors = PlayerCatalog.eyeColors,
            selectedIndex = player.eyeColorIndex,
            onSelect = { idx -> onUpdate { it.copy(eyeColorIndex = idx) } }
        )

        OptionChipSection(
            title = "Sourcils",
            options = EyebrowStyle.entries,
            selected = player.eyebrowStyle,
            label = { it.label },
            onSelect = { v -> onUpdate { it.copy(eyebrowStyleName = v.name) } }
        )

        OptionChipSection(
            title = "Nez",
            options = NoseStyle.entries,
            selected = player.noseStyle,
            label = { it.label },
            onSelect = { v -> onUpdate { it.copy(noseStyleName = v.name) } }
        )

        OptionChipSection(
            title = "Expression",
            options = MouthStyle.entries,
            selected = player.mouthStyle,
            label = { it.label },
            onSelect = { v -> onUpdate { it.copy(mouthStyleName = v.name) } }
        )

        OptionChipSection(
            title = "Barbe & pilosité",
            options = BeardStyle.entries,
            selected = player.beardStyle,
            label = { it.label },
            onSelect = { v -> onUpdate { it.copy(beardStyleName = v.name) } }
        )
    }
}

@Composable
fun HairTabContent(
    player: PlayerEntity,
    onUpdate: ((PlayerEntity) -> PlayerEntity) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        OptionChipSection(
            title = "Coupe de cheveux (12 styles)",
            options = HairStyle.entries,
            selected = player.hairStyle,
            label = { it.label },
            onSelect = { v -> onUpdate { it.copy(hairStyleName = v.name) } }
        )

        ColorSwatchRow(
            title = "Couleur des cheveux",
            colors = PlayerCatalog.hairColors,
            selectedIndex = player.hairColorIndex,
            onSelect = { idx -> onUpdate { it.copy(hairColorIndex = idx) } }
        )

        ToggleSettingRow(
            title = "Reflets / Mèches dorées",
            subtitle = "Ajoute un éclairage lumineux sur la coiffure",
            checked = player.hasHighlights,
            onCheckedChange = { c -> onUpdate { it.copy(hasHighlights = c) } }
        )
    }
}

@Composable
fun AccessoriesTabContent(
    player: PlayerEntity,
    onUpdate: ((PlayerEntity) -> PlayerEntity) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        OptionChipSection(
            title = "Bandeau / Protection",
            options = HeadbandStyle.entries,
            selected = player.headbandStyle,
            label = { it.label },
            onSelect = { v -> onUpdate { it.copy(headbandStyleName = v.name) } }
        )

        OptionChipSection(
            title = "Lunettes",
            options = GlassesStyle.entries,
            selected = player.glassesStyle,
            label = { it.label },
            onSelect = { v -> onUpdate { it.copy(glassesStyleName = v.name) } }
        )

        OptionChipSection(
            title = "Boucles d'oreilles",
            options = EarringStyle.entries,
            selected = player.earringStyle,
            label = { it.label },
            onSelect = { v -> onUpdate { it.copy(earringStyleName = v.name) } }
        )

        OptionChipSection(
            title = "Col / Cache-cou",
            options = NeckStyle.entries,
            selected = player.neckStyle,
            label = { it.label },
            onSelect = { v -> onUpdate { it.copy(neckStyleName = v.name) } }
        )

        OptionChipSection(
            title = "Tatouage visage / cou",
            options = TattooStyle.entries,
            selected = player.tattooStyle,
            label = { it.label },
            onSelect = { v -> onUpdate { it.copy(tattooStyleName = v.name) } }
        )

        ColorSwatchRow(
            title = "Couleur des accessoires",
            colors = PlayerCatalog.accessoryColors,
            selectedIndex = player.accessoryColorIndex,
            onSelect = { idx -> onUpdate { it.copy(accessoryColorIndex = idx) } }
        )

        SectionHeader("Crampons")
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(BootColorway.entries) { boot ->
                val selected = player.bootColorway == boot
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .height(48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (selected) PitchVolt.copy(alpha = 0.16f) else MidnightTunnel)
                        .border(1.5.dp, if (selected) PitchVolt else BorderGlass, RoundedCornerShape(14.dp))
                        .clickable { onUpdate { it.copy(bootColorwayName = boot.name) } }
                        .padding(horizontal = 12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(18.dp)
                            .clip(CircleShape)
                            .background(boot.primary)
                            .border(2.dp, boot.accent, CircleShape)
                    )
                    Text(
                        text = boot.label,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (selected) PitchVolt else ChalkWhite
                    )
                }
            }
        }

        ToggleSettingRow(
            title = "Straps poignets / manches",
            subtitle = "Bande de maintien aux couleurs de tes accessoires",
            checked = player.hasWristTape,
            onCheckedChange = { c -> onUpdate { it.copy(hasWristTape = c) } }
        )

        ToggleSettingRow(
            title = "Gants de match",
            subtitle = "Recommandé pour les gardiens et l'hiver",
            checked = player.hasGloves,
            onCheckedChange = { c -> onUpdate { it.copy(hasGloves = c) } }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StatsTabContent(
    player: PlayerEntity,
    budgetMode: Boolean,
    onToggleBudgetMode: (Boolean) -> Unit,
    onStatChange: (String, Int) -> Unit,
    onApplyArchetype: (StatArchetype) -> Unit,
    onTogglePlayStyle: (PlayStyle) -> Unit
) {
    val remaining = (CAREER_BUDGET_POINTS - player.statTotal).coerceAtLeast(0)

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Radar + Budget card
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(MidnightTunnel)
                .border(1.dp, BorderGlass, RoundedCornerShape(20.dp))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            StatRadarCanvas(player = player, size = 150.dp)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "${player.overall} GEN",
                    fontFamily = BarlowCondensedFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 36.sp,
                    color = PitchVolt
                )
                Text(
                    text = "Total : ${player.statTotal} pts",
                    style = MaterialTheme.typography.bodySmall,
                    color = MistGrey
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = if (budgetMode) "Budget : $remaining" else "Mode libre",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (budgetMode) TrophyGold else BroadcastCyan
                    )
                    Switch(
                        checked = budgetMode,
                        onCheckedChange = onToggleBudgetMode,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = ObsidianPitch,
                            checkedTrackColor = TrophyGold
                        ),
                        modifier = Modifier.testTag("budget_mode_switch")
                    )
                }
            }
        }

        // Quick Archetype presets
        SectionHeader("Archétypes rapides")
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(StatArchetypes.all, key = { it.id }) { arch ->
                SelectablePill(
                    text = "${arch.position.code} · ${arch.label}",
                    selected = false,
                    onClick = { onApplyArchetype(arch) }
                )
            }
        }

        // 6 Core Stats Sliders
        SectionHeader("Attributs principaux")
        StatSliderRow("VIT", "Vitesse", player.pace, PitchVolt) { onStatChange("pace", it) }
        StatSliderRow("TIR", "Tir", player.shooting, TrophyGold) { onStatChange("shooting", it) }
        StatSliderRow("PAS", "Passe", player.passing, BroadcastCyan) { onStatChange("passing", it) }
        StatSliderRow("DRI", "Dribble", player.dribbling, Color(0xFFC084FC)) { onStatChange("dribbling", it) }
        StatSliderRow("DEF", "Défense", player.defending, Color(0xFF22C55E)) { onStatChange("defending", it) }
        StatSliderRow("PHY", "Physique", player.physical, MatchCoral) { onStatChange("physical", it) }

        // PlayStyles (max 3)
        SectionHeader("Styles de jeu (${player.playStyles.size}/3)")
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PlayStyle.entries.forEach { style ->
                val active = player.playStyles.contains(style)
                SelectablePill(
                    text = if (active) "★ ${style.label}" else style.label,
                    selected = active,
                    onClick = { onTogglePlayStyle(style) }
                )
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title.uppercase(),
        style = MaterialTheme.typography.labelMedium,
        color = MistGrey,
        letterSpacing = 1.sp
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun <T> OptionChipSection(
    title: String,
    options: List<T>,
    selected: T,
    label: (T) -> String,
    onSelect: (T) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionHeader(title)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            options.forEach { option ->
                SelectablePill(
                    text = label(option),
                    selected = option == selected,
                    onClick = { onSelect(option) }
                )
            }
        }
    }
}

@Composable
private fun SelectablePill(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .height(48.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(if (selected) PitchVolt.copy(alpha = 0.18f) else MidnightTunnel)
            .border(
                width = if (selected) 1.5.dp else 1.dp,
                color = if (selected) PitchVolt else BorderGlass,
                shape = RoundedCornerShape(14.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) PitchVolt else ChalkWhite
        )
    }
}

@Composable
private fun ColorSwatchRow(
    title: String,
    colors: List<Color>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionHeader(title)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            items(colors.size) { index ->
                val color = colors[index]
                val selected = index == selectedIndex
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .size(48.dp)
                        .clip(CircleShape)
                        .clickable { onSelect(index) }
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(if (selected) 40.dp else 34.dp)
                            .clip(CircleShape)
                            .background(color)
                            .border(
                                width = if (selected) 3.dp else 1.5.dp,
                                color = if (selected) PitchVolt else BorderGlass,
                                shape = CircleShape
                            )
                    ) {
                        if (selected) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = "Sélectionné",
                                tint = if (color == Color(0xFFECE6D4) || color == Color(0xFFFFFFFF) || color == Color(0xFFF6D5C0) || color == Color(0xFFB8FF2C) || color == Color(0xFFFFD166)) ObsidianPitch else ChalkWhite,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NumberStepperBox(
    label: String,
    value: Int,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(MidnightTunnel)
            .border(1.dp, BorderGlass, RoundedCornerShape(14.dp))
    ) {
        IconButton(onClick = onDecrement) {
            Icon(Icons.Rounded.Remove, contentDescription = "Diminuer $label", tint = ChalkWhite, modifier = Modifier.size(18.dp))
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = MistGrey)
            Text(
                text = "$value",
                fontFamily = BarlowCondensedFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = PitchVolt
            )
        }
        IconButton(onClick = onIncrement) {
            Icon(Icons.Rounded.Add, contentDescription = "Augmenter $label", tint = ChalkWhite, modifier = Modifier.size(18.dp))
        }
    }
}

@Composable
private fun BioSlider(
    label: String,
    value: Int,
    range: IntRange,
    unit: String,
    onValueChange: (Int) -> Unit
) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.titleSmall, color = ChalkWhite)
            Text("$value $unit", style = MaterialTheme.typography.titleSmall, color = PitchVolt)
        }
        Slider(
            value = value.toFloat(),
            onValueChange = { onValueChange(it.roundToInt()) },
            valueRange = range.first.toFloat()..range.last.toFloat(),
            colors = SliderDefaults.colors(
                thumbColor = PitchVolt,
                activeTrackColor = PitchVolt,
                inactiveTrackColor = SlateDugout
            )
        )
    }
}

@Composable
private fun StatSliderRow(
    code: String,
    label: String,
    value: Int,
    accent: Color,
    onValueChange: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MidnightTunnel)
            .border(1.dp, BorderGlass.copy(alpha = 0.7f), RoundedCornerShape(16.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(accent.copy(alpha = 0.16f))
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(code, style = MaterialTheme.typography.labelMedium, color = accent)
                }
                Text(label, style = MaterialTheme.typography.titleSmall, color = ChalkWhite)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { onValueChange(value - 1) }) {
                    Icon(Icons.Rounded.Remove, contentDescription = "Diminuer $label", tint = MistGrey, modifier = Modifier.size(18.dp))
                }
                Text(
                    text = "$value",
                    fontFamily = BarlowCondensedFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = accent,
                    modifier = Modifier.width(34.dp)
                )
                IconButton(onClick = { onValueChange(value + 1) }) {
                    Icon(Icons.Rounded.Add, contentDescription = "Augmenter $label", tint = ChalkWhite, modifier = Modifier.size(18.dp))
                }
            }
        }
        Slider(
            value = value.toFloat(),
            onValueChange = { onValueChange(it.roundToInt()) },
            valueRange = 40f..99f,
            colors = SliderDefaults.colors(
                thumbColor = accent,
                activeTrackColor = accent,
                inactiveTrackColor = SlateDugout
            )
        )
    }
}

@Composable
private fun ToggleSettingRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MidnightTunnel)
            .border(1.dp, BorderGlass, RoundedCornerShape(16.dp))
            .clickable { onCheckedChange(!checked) }
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = ChalkWhite)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MistGrey)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = ObsidianPitch,
                checkedTrackColor = PitchVolt
            )
        )
    }
}
