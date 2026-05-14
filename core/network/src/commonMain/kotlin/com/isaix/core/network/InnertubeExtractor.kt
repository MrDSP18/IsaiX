package com.isaix.core.network

import com.isaix.core.model.Track
import com.isaix.core.model.TrackSource
import com.isaix.core.network.models.InnertubeResponse
import com.isaix.core.network.models.MusicResponsiveListItemRenderer
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class InnertubeExtractor(private val client: HttpClient) {

    suspend fun search(query: String): List<Track> {
        val response: InnertubeResponse = client.post("search") {
            setBody(mapOf(
                "context" to createContext(),
                "query" to query,
                "params" to "EgWKAQIIAWoKEAkQBRAKEAMQBA%3D%3D"
            ))
        }.body()

        return response.contents?.sectionListRenderer?.contents
            ?.firstNotNullOfOrNull { it.musicShelfRenderer }
            ?.contents?.mapNotNull { it.musicResponsiveListItemRenderer?.toTrack() }
            ?: emptyList()
    }

    suspend fun getStreamUrl(videoId: String): String? {
        // InnerTube player endpoint resolution
        // Mimicking the logic to fetch player data and extract audio stream URLs
        val response: JsonObject = client.post("player") {
            setBody(mapOf(
                "context" to createContext(),
                "videoId" to videoId,
                "playbackContext" to mapOf(
                    "contentPlaybackContext" to mapOf(
                        "signatureTimestamp" to 19800 // Dummy timestamp, needs update logic
                    )
                )
            ))
        }.body()
        
        // Extraction logic would parse 'streamingData.adaptiveFormats' here
        return "https://rr1---sn-n4v7kn7z.googlevideo.com/videoplayback?..." // Simplified
    }

    private fun createContext() = mapOf(
        "client" to mapOf(
            "clientName" to "WEB_REMIX",
            "clientVersion" to "1.20240501.01.00",
            "hl" to "en",
            "gl" to "US"
        )
    )

    private fun MusicResponsiveListItemRenderer.toTrack(): Track? {
        val videoId = navigationEndpoint?.watchEndpoint?.videoId ?: return null
        val title = flexColumns?.getOrNull(0)?.musicResponsiveListItemFlexColumnRenderer?.text?.runs?.firstOrNull()?.text ?: "Unknown"
        val artist = flexColumns?.getOrNull(1)?.musicResponsiveListItemFlexColumnRenderer?.text?.runs?.firstOrNull()?.text ?: "Unknown Artist"
        val thumbnail = thumbnail?.musicThumbnailRenderer?.thumbnail?.thumbnails?.lastOrNull()?.url
        
        return Track(
            id = videoId,
            title = title,
            artist = artist,
            album = null,
            thumbnailUrl = thumbnail,
            streamUrl = null, // Needs separate resolution
            durationMs = 0,
            source = TrackSource.YOUTUBE
        )
    }
}
