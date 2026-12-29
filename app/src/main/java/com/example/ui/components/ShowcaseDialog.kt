package com.example.ui.components

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.PlayerEntity
import com.example.ui.theme.BorderGlass
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.MatchCoral
import com.example.ui.theme.MidnightTunnel
import com.example.ui.theme.MistGrey
import com.example.ui.theme.ObsidianPitch
import com.example.ui.theme.PitchVolt
import com.example.ui.theme.SlateDugout

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ShowcaseDialog(
    player: PlayerEntity,
    onDismiss: () -> Unit,
    onEdit: () -> Unit,
    onDuplicate: () -> Unit,
    onDelete: () -> Unit
) {
    val context = LocalContext.current
    val club = player.club

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .widthIn(max = 520.dp)
                .border(1.dp, BorderGlass, RoundedCornerShape(28.dp)),
            shape = RoundedCornerShape(28.dp),
            color = MidnightTunnel
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(club.primaryColor.copy(alpha = 0.25f), MidnightTunnel, ObsidianPitch)
                        )
                    )
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = player.displayName.uppercase(),
                            style = MaterialTheme.typography.headlineMedium,
                            color = ChalkWhite
                        )
                        Text(
                            text = "${player.nation.flag} ${player.nation.name} • ${player.age} ans • ${player.heightCm} cm",
                            style = MaterialTheme.typography.bodySmall,
                            color = MistGrey
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("close_showcase_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Fermer l'aperçu",
                            tint = ChalkWhite
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                UltimatePlayerCard(
                    player = player,
                    compact = false,
                    modifier = Modifier.width(230.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Club Contract Pill
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(SlateDugout)
                        .border(1.dp, BorderGlass, RoundedCornerShape(16.dp))
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ClubCrestCanvas(club = club, size = 40.dp)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = club.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = ChalkWhite
                        )
                        Text(
                            text = "${club.league.flag} ${club.league.name} • ${club.stadium}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MistGrey
                        )
                    }
                    Text(
                        text = "#${player.jerseyNumber}",
                        style = MaterialTheme.typography.headlineMedium,
                        color = PitchVolt
                    )
                }

                if (player.playStyles.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        player.playStyles.forEach { style ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(PitchVolt.copy(alpha = 0.14f))
                                    .border(1.dp, PitchVolt.copy(alpha = 0.45f), RoundedCornerShape(50))
                                    .padding(horizontal = 12.dp, vertical = 5.dp)
                            ) {
                                Text(
                                    text = "★ ${style.label}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PitchVolt
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                StatRadarCanvas(player = player, size = 190.dp)
                Spacer(modifier = Modifier.height(12.dp))

                // Primary Edit + Share row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onEdit,
                        colors = ButtonDefaults.buttonColors(containerColor = PitchVolt, contentColor = ObsidianPitch),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("showcase_edit_button")
                    ) {
                        Icon(Icons.Rounded.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Modifier", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = { sharePlayerSummary(context, player) },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("showcase_share_button")
                    ) {
                        Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp), tint = ChalkWhite)
                        Spacer(Modifier.width(6.dp))
                        Text("Partager", color = ChalkWhite)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDuplicate,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("showcase_duplicate_button")
                    ) {
                        Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(18.dp), tint = MistGrey)
                        Spacer(Modifier.width(6.dp))
                        Text("Dupliquer", color = MistGrey)
                    }
                    if (player.id != 0) {
                        OutlinedButton(
                            onClick = onDelete,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("showcase_delete_button")
                        ) {
                            Icon(Icons.Rounded.Delete, contentDescription = null, modifier = Modifier.size(18.dp), tint = MatchCoral)
                            Spacer(Modifier.width(6.dp))
                            Text("Supprimer", color = MatchCoral)
                        }
                    }
                }
            }
        }
    }
}

fun sharePlayerSummary(context: Context, player: PlayerEntity) {
    val club = player.club
    val text = buildString {
        appendLine("⚽ ${player.displayName.uppercase()} — ${player.overall} GEN (${player.position.code})")
        appendLine("🏟️ ${club.name} (${club.league.name}) • #${player.jerseyNumber}")
        appendLine("${player.nation.flag} ${player.nation.name} | Pied : ${player.preferredFoot.label} | ${player.heightCm} cm")
        appendLine("Stats : VIT ${player.pace} • TIR ${player.shooting} • PAS ${player.passing} • DRI ${player.dribbling} • DEF ${player.defending} • PHY ${player.physical}")
        if (player.playStyles.isNotEmpty()) {
            appendLine("Styles : ${player.playStyles.joinToString(", ") { it.label }}")
        }
        append("Créé avec ProCard 27")
    }
    val sendIntent = Intent().apply {
        action = Intent.ACTION_SEND
        putExtra(Intent.EXTRA_TEXT, text)
        type = "text/plain"
    }
    context.startActivity(Intent.createChooser(sendIntent, "Partager ma carte ProCard 27"))
}
