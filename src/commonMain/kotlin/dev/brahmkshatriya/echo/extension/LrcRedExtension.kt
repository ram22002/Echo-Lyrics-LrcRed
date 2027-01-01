package dev.brahmkshatriya.echo.extension

import dev.brahmkshatriya.echo.Extension
import dev.brahmkshatriya.echo.dsl.extension
import dev.brahmkshatriya.echo.models.toFeedPage

/**
 * Echo Wasm entry point for lrc.red.
 */
@Extension("echo_lyrics_lrcred")
val echo_lyrics_lrcred = extension {
    val endpoint by settings.text(
        key = LrcRedSource.KEY_ENDPOINT,
        title = "API endpoint",
        default = "",
        summary = "Leave blank for https://lrc.red",
    )
    val lyricsSettings = LyricsSettings(
        strings = mapOf(LrcRedSource.KEY_ENDPOINT to { endpoint.value }),
        booleans = emptyMap(),
        ints = emptyMap(),
    )
    val source: LyricsSource = LrcRedSource()

    lyrics {
        forTrack { track, _ ->
            source.search(http, track, lyricsSettings).toFeedPage()
        }
        load { lyrics ->
            val loaded = source.load(http, lyrics, lyricsSettings)
            if (loaded.content == null) throw LyricsException("No lyrics available for this candidate")
            loaded
        }
    }
}
