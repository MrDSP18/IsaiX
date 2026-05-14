package com.isaix.feature.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.isaix.core.designsystem.components.NothingButton
import com.isaix.core.designsystem.components.DotMatrixSeekbar
import com.isaix.core.designsystem.theme.NothingBlack
import com.isaix.core.designsystem.theme.NothingWhite
import com.isaix.core.model.Track
import org.koin.androidx.compose.getViewModel

@Composable
fun HomeScreen(
    onTrackClick: (Track) -> Unit,
    viewModel: HomeViewModel = getViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            Text(
                text = "ISAIX",
                style = MaterialTheme.typography.displayLarge,
                modifier = Modifier.padding(16.dp),
                color = NothingWhite
            )
        },
        containerColor = NothingBlack
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            when (val state = uiState) {
                is HomeUiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center), color = NothingWhite)
                }
                is HomeUiState.Error -> {
                    Text(text = state.message, color = NothingWhite, modifier = Modifier.align(Alignment.Center))
                }
                is HomeUiState.Success -> {
                    HomeContent(state.tracks, onTrackClick)
                }
            }
        }
    }
}

@Composable
fun HomeContent(
    tracks: List<Track>,
    onTrackClick: (Track) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            Text(
                text = "DISCOVER NEW SOUNDS",
                style = MaterialTheme.typography.headlineMedium,
                color = NothingWhite
            )
        }
        
        items(tracks) { track ->
            TrackItem(track, onClick = { onTrackClick(track) })
        }
    }
}

@Composable
fun TrackItem(track: Track, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable(onClick = onClick),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = track.title, color = NothingWhite, style = MaterialTheme.typography.bodyLarge)
            Text(text = track.artist, color = NothingWhite.copy(alpha = 0.6f), style = MaterialTheme.typography.bodyMedium)
        }
        Text(text = "YTM", color = NothingWhite, fontFamily = MaterialTheme.typography.displayLarge.fontFamily)
    }
}
