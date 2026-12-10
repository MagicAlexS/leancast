// Modified by MagicAlexS to verify the fork's update URLs.
package io.leancast.domain.update

import org.junit.Assert.assertEquals
import org.junit.Test

class UpdateUrlResolverTest {

    @Test
    fun `manifestUrls uses the fork's latest GitHub release`() {
        assertEquals(
            listOf(
                "https://github.com/MagicAlexS/leancast/releases/latest/download/latest.json",
            ),
            UpdateUrlResolver.manifestUrls(),
        )
    }

    @Test
    fun `apkUrls uses the fork and normalizes the asset name and version prefix`() {
        assertEquals(
            listOf(
                "https://github.com/MagicAlexS/leancast/releases/download/v0.4.0/LeanCast-0.4.0.apk",
            ),
            UpdateUrlResolver.apkUrls(
                version = "0.4.0",
                file = " /LeanCast-0.4.0.apk ",
            ),
        )
        assertEquals(
            listOf(
                "https://github.com/MagicAlexS/leancast/releases/download/v0.4.0/LeanCast-0.4.0.apk",
            ),
            UpdateUrlResolver.apkUrls(version = "v0.4.0", file = "LeanCast-0.4.0.apk"),
        )
    }
}
