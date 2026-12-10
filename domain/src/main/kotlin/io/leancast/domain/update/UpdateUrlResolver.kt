// Modified by MagicAlexS to resolve update assets from the fork's releases.
package io.leancast.domain.update

/** Resolves update assets from the fork's GitHub Releases. */
object UpdateUrlResolver {

    private const val RELEASES_BASE = "https://github.com/MagicAlexS/leancast/releases"

    fun manifestUrls(): List<String> = listOf("$RELEASES_BASE/latest/download/latest.json")

    fun apkUrls(
        version: String,
        file: String,
    ): List<String> {
        val tag = version.trim().let { if (it.startsWith("v") || it.startsWith("V")) "v${it.drop(1)}" else "v$it" }
        val cleanFile = file.trim().trimStart('/')
        return listOf("$RELEASES_BASE/download/$tag/$cleanFile")
    }
}
