package mephi.practice.lessons

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class LazyListTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test fun lazyListOnlyComposesNearbyCards() {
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
