package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.browser.AppThemeMode
import com.example.browser.DownloadProvider
import com.example.browser.FingerprintPreset
import com.example.browser.NewTabStyle
import com.example.browser.ReaderTheme
import com.example.browser.SearchEngine
import com.example.browser.ToolbarPosition
import com.example.ui.components.ErrorPageHtml
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
class LocalizationUnitTest {

    @Test
    @Config(sdk = [34], qualifiers = "zh-rCN")
    fun chineseResources_resolveCorrectlyForAppAndEnums() {
        val context = ApplicationProvider.getApplicationContext<Context>()

        assertEquals("Feather 浏览器", context.getString(R.string.app_name))
        assertEquals("新标签页", context.getString(R.string.new_tab))
        assertEquals("设置", context.getString(R.string.settings))
        assertEquals("隐私盾", context.getString(R.string.privacy_shield))

        SearchEngine.entries.forEach { engine ->
            assertTrue(context.getString(engine.displayNameRes).isNotBlank())
        }
        AppThemeMode.entries.forEach { mode ->
            assertTrue(context.getString(mode.displayNameRes).isNotBlank())
        }
        NewTabStyle.entries.forEach { style ->
            assertTrue(context.getString(style.displayNameRes).isNotBlank())
        }
        ToolbarPosition.entries.forEach { pos ->
            assertTrue(context.getString(pos.displayNameRes).isNotBlank())
            assertTrue(context.getString(pos.descriptionRes).isNotBlank())
        }
        ReaderTheme.entries.forEach { theme ->
            assertTrue(context.getString(theme.displayNameRes).isNotBlank())
        }
        DownloadProvider.entries.forEach { provider ->
            assertTrue(context.getString(provider.displayNameRes).isNotBlank())
            assertTrue(context.getString(provider.descriptionRes).isNotBlank())
        }
        FingerprintPreset.entries.forEach { preset ->
            assertTrue(context.getString(preset.displayNameRes).isNotBlank())
            assertTrue(context.getString(preset.descriptionRes).isNotBlank())
        }
    }

    @Test
    @Config(sdk = [34], qualifiers = "zh-rCN")
    fun errorPageHtml_usesLocalizedChineseCopy() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val html = ErrorPageHtml.buildErrorPage(
            failingUrl = "https://example.invalid/test",
            errorCode = -2,
            description = "ERR_NAME_NOT_RESOLVED",
            isDarkTheme = true,
            searchQueryUrl = "https://www.google.com/search?q=",
            context = context
        )

        assertTrue(html.contains("<html lang=\"zh-CN\">"))
        assertTrue(html.contains("无法访问此网站"))
        assertTrue(html.contains("example.invalid"))
        assertTrue(html.contains("重试"))
        assertTrue(html.contains("返回主页"))
    }
}
