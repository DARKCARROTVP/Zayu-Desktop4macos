package com.zayu.app.data.update

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UpdatePlatformTest {
    private fun withPlatform(os: String, arch: String, block: () -> Unit) {
        val originalOs = System.getProperty("os.name")
        val originalArch = System.getProperty("os.arch")
        try {
            System.setProperty("os.name", os)
            System.setProperty("os.arch", arch)
            block()
        } finally {
            System.setProperty("os.name", originalOs)
            System.setProperty("os.arch", originalArch)
        }
    }

    private fun asset(name: String) = UpdateChecker.Asset(name, "https://example.com/$name")

    @Test
    fun appleSiliconRejectsWindowsAndIntelPackages() = withPlatform("Mac OS X", "aarch64") {
        val assets = listOf(
            asset("Zayu-Desktop-setup.exe"),
            asset("Zayu-Desktop-portable.zip"),
            asset("Zayu-Desktop-macos-x64.dmg"),
            asset("Zayu-Desktop-macos-arm64.dmg"),
            asset("Zayu-Desktop-universal.dmg")
        )
        assertEquals(
            listOf("Zayu-Desktop-macos-arm64.dmg", "Zayu-Desktop-universal.dmg"),
            UpdateChecker.compatibleAssets(assets).map { it.name }
        )
    }

    @Test
    fun macCannotBeLockedByWindowsOnlyMandatoryRelease() = withPlatform("Mac OS X", "aarch64") {
        val windowsRelease = UpdateChecker.Release(
            tagName = "v1.3.7", body = "", assets = listOf(asset("Zayu-setup.exe")),
            publishedAt = "", mandatory = true, minMandatoryVersion = "v1.3.0"
        )
        assertFalse(windowsRelease.isMandatoryFor("1.3.6"))
        assertTrue(windowsRelease.copy(assets = listOf(asset("Zayu-arm64.dmg"))).isMandatoryFor("1.3.6"))
    }

    @Test
    fun windowsKeepsItsInstallerAndPortableChoices() = withPlatform("Windows 11", "amd64") {
        val windowsAssets = listOf(asset("Zayu-setup.exe"), asset("Zayu-portable.zip"))
        assertEquals(windowsAssets, UpdateChecker.compatibleAssets(windowsAssets + asset("Zayu-arm64.dmg")))
    }
}
