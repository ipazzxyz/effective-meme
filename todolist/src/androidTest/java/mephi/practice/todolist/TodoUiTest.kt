package mephi.practice.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class TodoUiTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    private fun waitForList() {
        compose.waitUntil(5_000) {
            compose.onAllNodesWithText("Купить молоко").fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test fun rendersEveryTaskFromJson() {
        waitForList()
        listOf("Купить молоко", "Позвонить маме", "Сделать ДЗ по Android").forEach {
            compose.onNodeWithText(it).performScrollTo().assertIsDisplayed()
        }
    }

    @Test fun checkboxTogglesCompletion() {
        waitForList()
        val checkbox = compose.onNodeWithTag("todo-check-1")
        checkbox.assertIsOff().performClick()
        compose.waitUntil(5_000) { compose.onAllNodes(hasTestTag("todo-check-1") and isOn()).fetchSemanticsNodes().isNotEmpty() }
        checkbox.assertIsOn()
    }

    @Test fun navigatesFromListToDetailsAndBack() {
        waitForList()
        compose.onNodeWithText("Купить молоко").performClick()
        compose.onNodeWithTag("todo-detail").assertIsDisplayed()
        compose.onNodeWithText("Назад").performClick()
        compose.onNodeWithTag("todo-detail").assertDoesNotExist()
        compose.onNodeWithText("Список задач").assertIsDisplayed()
    }

    @Test fun counterSurvivesActivityRecreation() {
        waitForList()
        compose.onNodeWithText("Счётчик ViewModel").performClick()
        compose.onNodeWithText("+1").performClick()
        compose.onNodeWithText("Счётчик: 1").assertIsDisplayed()
        compose.activityRule.scenario.recreate()
        compose.onNodeWithText("Счётчик: 1").assertIsDisplayed()
    }

    @Test fun lazyListOnlyComposesNearbyCards() {
        waitForList()
        compose.onNodeWithText("Задание 1 · LazyColumn").performClick()
        compose.onNodeWithText("Карточка №1").assertIsDisplayed()
        compose.onNodeWithText("Карточка №1000").assertDoesNotExist()
        compose.onNodeWithTag("lesson-list").performScrollToIndex(499)
        compose.onNodeWithText("Карточка №500").assertIsDisplayed()
        compose.onNodeWithText("В конец").performClick()
        compose.onNodeWithText("Карточка №1000").assertIsDisplayed()
        compose.onNodeWithText("Карточка №1").assertDoesNotExist()
        compose.onNodeWithText("В начало").performClick()
        compose.onNodeWithText("Карточка №1").assertIsDisplayed()
    }
}
