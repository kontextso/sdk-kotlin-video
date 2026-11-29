package so.kontext.video.example

import android.graphics.Color
import so.kontext.video.AdFormat

/**
 * One video per ad format in a short-drama app. Its page says where in the app the player is; the ad server
 * answers every format of that page, and the app asks for the one it shows.
 */
data class Video(
    val id: String,
    val title: String,
    val format: AdFormat,
    /** Sent with every ads request of this video: `VideoAds(content, page = …)`. */
    val page: String,
    val color: Int,
    /** What happens once the video plays. */
    val caption: String,
) {
    /** The format is shown while the content is paused: a card, or the whole player. */
    val isPause: Boolean get() = format == AdFormat.PAUSE

    companion object {
        /** The home list, in this order. */
        val all = listOf(
            Video("demo-overlay", "Revenge of the Heiress", AdFormat.OVERLAY, "bottomOverlay",
                Color.rgb(255, 87, 34), "An overlay after 3 s of playing; pausing ends it"),
            Video("demo-overlay-top", "Midnight Vows", AdFormat.OVERLAY, "topOverlay",
                Color.rgb(255, 193, 7),
                "An overlay after 3 s of playing, placed as its page's configuration says (the top, for example); pausing ends it"),
            Video("demo-linear", "The CEO's Secret", AdFormat.LINEAR, "linear",
                Color.rgb(156, 39, 176), "A linear ad after 3 s of playing"),
            Video("demo-pause", "Moonlit Contract", AdFormat.PAUSE, "pause",
                Color.rgb(63, 81, 181),
                "Tap to pause: a pause ad shows, the whole player on this page; tap again, or the ad's Resume, to play on"),
            Video("demo-pause-card", "Second Chance Bride", AdFormat.PAUSE, "pauseCard",
                Color.rgb(0, 150, 136),
                "Tap to pause: a pause ad shows, a card over the paused video on this page; tap again to play on"),
        )

        /**
         * The video an id opens: a video's own id, or a format's name (`overlay`, `linear`, `pause`),
         * which opens its `demo-<format>` video. `null` when none matches.
         */
        fun find(id: String): Video? = all.firstOrNull { it.id == id || it.id == "demo-$id" }
            ?: all.firstOrNull { it.format.name.equals(id, ignoreCase = true) }
    }
}
