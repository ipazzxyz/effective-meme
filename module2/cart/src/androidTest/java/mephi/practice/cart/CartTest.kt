package mephi.practice.cart

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class CartTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test fun removesLastProductAndHidesDeleteWhenEmpty() {
        compose.onNodeWithText("Добавить товар").performClick()
        compose.onNodeWithText("Товар #4", substring = true).assertExists()
        compose.onNodeWithText("Удалить товар").performClick()
        compose.onNodeWithText("Товар #4", substring = true).assertDoesNotExist()
        compose.onNodeWithText("Товаров на сумму: 306 рублей").assertExists()
        repeat(3) { compose.onNodeWithText("Удалить товар").performClick() }
        compose.onNodeWithText("Удалить товар").assertDoesNotExist()
        compose.onNodeWithText("Товаров на сумму: 0 рублей").assertExists()
    }
}
