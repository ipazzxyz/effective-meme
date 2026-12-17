package mephi.practice.module2

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class BasicsTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test fun greetingAndButtonAreAccessible() {
        compose.onNodeWithText("1. Приветствие").performClick()
        compose.onNodeWithText(if (BuildConfig.HELLO_NULL) "Имя не задано" else "Привет, Максим!").assertIsDisplayed()
        compose.onNodeWithText("К заданиям").performClick()
        compose.onNodeWithText("4. Кнопка").performClick()
        compose.onNodeWithText("Нажми на меня").assertIsDisplayed()
    }
}
