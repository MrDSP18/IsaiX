package com.isaix.core.model

import kotlinx.serialization.Serializable

@Serializable
data class Track(
    val id: String,
    val title: String,
    val artist: String,
    val album: String?,
    val thumbnailUrl: String?,
    val streamUrl: String?,
    val durationMs: Long,
    val source: TrackSource
)

@Serializable
enum class TrackSource {
    LOCAL, YOUTUBE, SPOTIFY, NETWORK
}
