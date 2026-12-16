package mephi.practice.module2

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class WaterTrackerTest {
    @get:Rule val compose = createComposeRule()

    @Test fun adds250Ml() {
        compose.setContent { WaterTracker() }
        compose.onNodeWithText("+250 мл").assertExists().performClick()
        compose.onNodeWithText("350 мл").assertExists()
    }

    @Test fun endDayResetsWater() {
        compose.setContent { WaterTracker() }
        compose.onNodeWithText("Завершить день").assertExists().performClick()
        compose.onNodeWithText("0 мл").assertExists()
    }

    @Test fun countsAndResetsStreak() {
        compose.setContent { WaterTracker() }
        compose.onNodeWithText("Дней подряд: 0").assertExists()
        repeat(2) {
            repeat(6) { compose.onNodeWithText("+250 мл").performClick() }
            compose.onNodeWithText("Завершить день").performClick()
            compose.onNodeWithText("Дней подряд: ${it + 1}").assertExists()
        }
        compose.onNodeWithText("Завершить день").performClick()
        compose.onNodeWithText("Дней подряд: 0").assertExists()
    }
}