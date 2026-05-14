package com.isaix.feature.player

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.isaix.core.designsystem.components.DotMatrixSeekbar
import com.isaix.core.designsystem.theme.NothingBlack
import com.isaix.core.designsystem.theme.NothingWhite
import com.isaix.core.designsystem.theme.NothingRed
import kotlin.math.roundToInt

@Composable
fun PlayerScreen(
    onDismiss: () -> Unit
) {
    var offsetY by remember { mutableStateOf(0f) }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NothingBlack)
            .offset { IntOffset(0, offsetY.roundToInt()) }
            .draggable(
                state = rememberDraggableState { delta ->
                    if (offsetY + delta > 0) offsetY += delta
                },
                orientation = Orientation.Vertical,
                onDragStopped = {
                    if (offsetY > 300) onDismiss() else offsetY = 0f
                }
            )
    ) {
        // Animated Gradient Background
        PlayerBackgroundGradient()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header
            PlayerHeader(onDismiss)

            // Artwork
            PlayerArtwork()

            // Metadata
            PlayerMetadata()

            // Controls
            PlayerControls()

            // Footer
            PlayerFooter()
        }
    }
}

@Composable
fun PlayerBackgroundGradient() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        NothingBlack,
                        Color(0xFF1A1A1A),
                        NothingBlack
                    )
                )
            )
            .blur(100.dp)
    )
}

@Composable
fun PlayerHeader(onDismiss: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onDismiss) {
            Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, tint = NothingWhite)
        }
        Text(
            text = "NOW PLAYING",
            style = MaterialTheme.typography.labelLarge,
            color = NothingWhite,
            letterSpacing = 4.sp
        )
        IconButton(onClick = {}) {
            Icon(Icons.Default.MoreVert, contentDescription = null, tint = NothingWhite)
        }
    }
}

@Composable
fun PlayerArtwork() {
    Box(
        modifier = Modifier
            .size(320.dp)
            .clip(RoundedCornerShape(0.dp)) // Sharp Brutalist
            .border(1.dp, NothingWhite.copy(alpha = 0.2f))
            .background(Color.DarkGray)
    ) {
        // Placeholder for artwork
    }
}

@Composable
fun PlayerMetadata() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "TRACK TITLE",
            style = MaterialTheme.typography.displayLarge,
            color = NothingWhite,
            fontSize = 32.sp
        )
        Text(
            text = "ARTIST NAME",
            style = MaterialTheme.typography.headlineMedium,
            color = NothingRed,
            fontSize = 18.sp
        )
    }
}

@Composable
fun PlayerControls() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        DotMatrixSeekbar(progress = 0.4f)
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Refresh, contentDescription = null, tint = NothingWhite)
            }
            IconButton(onClick = {}, modifier = Modifier.size(64.dp)) {
                Icon(Icons.Default.PlayArrow, contentDescription = null, tint = NothingWhite, modifier = Modifier.size(48.dp))
            }
            IconButton(onClick = {}) {
                Icon(Icons.Default.List, contentDescription = null, tint = NothingWhite)
            }
        }
    }
}

@Composable
fun PlayerFooter() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Icon(Icons.Default.Share, contentDescription = null, tint = NothingWhite.copy(alpha = 0.5f))
        Icon(Icons.Default.FavoriteBorder, contentDescription = null, tint = NothingWhite.copy(alpha = 0.5f))
    }
}
