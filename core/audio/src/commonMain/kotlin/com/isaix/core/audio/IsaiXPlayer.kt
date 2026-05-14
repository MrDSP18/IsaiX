package com.isaix.core.audio

import com.isaix.core.model.Track
import kotlinx.coroutines.flow.StateFlow

interface IsaiXPlayer {
    val state: StateFlow<PlayerState>
    
    fun play(track: Track)
    fun pause()
    fun resume()
    fun stop()
    fun seekTo(positionMs: Long)
    fun setVolume(volume: Float)
}

data class PlayerState(
    val currentTrack: Track? = null,
    val isPlaying: Boolean = false,
    val playbackPosition: Long = 0,
    val duration: Long = 0,
    val isLoading: Boolean = false,
    val error: String? = null
)
