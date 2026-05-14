package com.isaix.core.network.models

import kotlinx.serialization.Serializable

@Serializable
data class InnertubeResponse(
    val contents: Contents? = null,
    val continuationContents: ContinuationContents? = null
)

@Serializable
data class Contents(
    val sectionListRenderer: SectionListRenderer? = null,
    val singleColumnBrowseResultsRenderer: SingleColumnBrowseResultsRenderer? = null
)

@Serializable
data class SectionListRenderer(
    val contents: List<SectionContent>? = null
)

@Serializable
data class SectionContent(
    val musicShelfRenderer: MusicShelfRenderer? = null
)

@Serializable
data class MusicShelfRenderer(
    val contents: List<MusicShelfContent>? = null,
    val title: TextWrapper? = null
)

@Serializable
data class MusicShelfContent(
    val musicResponsiveListItemRenderer: MusicResponsiveListItemRenderer? = null
)

@Serializable
data class MusicResponsiveListItemRenderer(
    val trackingParams: String? = null,
    val thumbnail: ThumbnailWrapper? = null,
    val flexColumns: List<FlexColumn>? = null,
    val navigationEndpoint: NavigationEndpoint? = null
)

@Serializable
data class FlexColumn(
    val musicResponsiveListItemFlexColumnRenderer: FlexColumnRenderer? = null
)

@Serializable
data class FlexColumnRenderer(
    val text: TextWrapper? = null
)

@Serializable
data class TextWrapper(
    val runs: List<Run>? = null
)

@Serializable
data class Run(
    val text: String,
    val navigationEndpoint: NavigationEndpoint? = null
)

@Serializable
data class ThumbnailWrapper(
    val musicThumbnailRenderer: MusicThumbnailRenderer? = null
)

@Serializable
data class MusicThumbnailRenderer(
    val thumbnail: Thumbnails? = null
)

@Serializable
data class Thumbnails(
    val thumbnails: List<Thumbnail>? = null
)

@Serializable
data class Thumbnail(
    val url: String,
    val width: Int,
    val height: Int
)

@Serializable
data class NavigationEndpoint(
    val watchEndpoint: WatchEndpoint? = null,
    val browseEndpoint: BrowseEndpoint? = null
)

@Serializable
data class WatchEndpoint(
    val videoId: String,
    val playlistId: String? = null
)

@Serializable
data class BrowseEndpoint(
    val browseId: String
)

@Serializable
data class SingleColumnBrowseResultsRenderer(
    val tabs: List<Tab>? = null
)

@Serializable
data class Tab(
    val tabRenderer: TabRenderer? = null
)

@Serializable
data class TabRenderer(
    val content: TabContent? = null
)

@Serializable
data class TabContent(
    val sectionListRenderer: SectionListRenderer? = null
)

@Serializable
data class ContinuationContents(
    val musicShelfContinuation: MusicShelfRenderer? = null
)
