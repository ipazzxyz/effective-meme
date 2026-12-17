package mephi.practice.counter

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class CounterTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test fun counterSurvivesActivityRecreation() {
        compose.onNodeWithText("+1").performClick()
        compose.onNodeWithText("Счётчик: 1").assertIsDisplayed()
        compose.activityRule.scenario.recreate()
        compose.onNodeWithText("Счётчик: 1").assertIsDisplayed()
    }

    @Test fun opensStatisticsAndReturns() {
        compose.onNodeWithText("+1").performClick()
        compose.onNodeWithText("Подробнее").performClick()
        compose.onNodeWithText("Количество нажатий: 1").assertIsDisplayed()
        compose.onNodeWithText("Назад").performClick()
        compose.onNodeWithText("Счётчик: 1").assertIsDisplayed()
    }
}
