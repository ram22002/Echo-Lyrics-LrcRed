plugins {
    id("dev.brahmkshatriya.echo.wasm") version "1.1.1"
}

echoExtensionRepo {
    packageId = "dev.brahmkshatriya.echo.extension.echo_lyrics_lrcred"
    version = "1.1.1"
    versionCode = 2
    minEchoVersion = "0.1.0"
    author("ram22002", "https://github.com/ram22002")
    repoUrl = "https://github.com/ram22002/Echo-Lyrics-LrcRed"
    license = "GPL-3.0"

    extension("echo_lyrics_lrcred") {
        name = "lrc.red"
        description = "lrc.red TTML lyrics, keyed by ISRC."
        icon = "icon.png"
        tags("lyrics")

        permissions {
            http("lrc.red")
        }
    }
}
