package com.isaix.feature.player

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.isaix.core.audio.IsaiXPlayer
import com.isaix.core.audio.PlayerState
import com.isaix.core.model.Track
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PlayerViewModel(
    private val player: IsaiXPlayer
) : ViewModel() {

    val playerState: StateFlow<PlayerState> = player.state

    fun playTrack(track: Track) {
        viewModelScope.launch {
            player.play(track)
        }
    }

    fun togglePlayback() {
        if (playerState.value.isPlaying) {
            player.pause()
        } else {
            player.resume()
        }
    }

    fun seekTo(position: Float) {
        val seekPos = (position * playerState.value.duration).toLong()
        player.seekTo(seekPos)
    }
}
