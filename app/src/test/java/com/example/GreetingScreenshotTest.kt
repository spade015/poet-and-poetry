package com.example

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.example.data.db.PoemEntity
import com.example.ui.components.KeepsakeCard
import com.example.ui.theme.MyApplicationTheme
import com.github.takahirom.roborazzi.RobolectricDeviceQualifiers
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = RobolectricDeviceQualifiers.Pixel8, sdk = [36])
class GreetingScreenshotTest {

  @get:Rule val composeTestRule = createComposeRule()

  @Test
  fun greeting_screenshot() {
    val samplePoem = PoemEntity(
        id = 1L,
        originalInput = "I missed the rain today.",
        poeticProse = "The clouds wept for a world that forgot to look up, and I, in my shelter, mourned the silver cadence of a sky I chose to ignore.",
        moodStyle = "Melancholic & Reflective",
        cardTheme = "Mulberry Muse",
        isFavorite = true
    )

    composeTestRule.setContent {
      MyApplicationTheme {
        KeepsakeCard(
            poem = samplePoem,
            onFavoriteToggle = {},
            onCopy = {},
            onShare = {},
            onReadAloud = {},
            onExpand = {},
            onThemeChange = {}
        )
      }
    }

    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/greeting.png")
  }
}
