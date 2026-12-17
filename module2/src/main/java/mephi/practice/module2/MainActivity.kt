package mephi.practice.module2

import android.os.Bundle
import androidx.core.view.WindowCompat
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent { MaterialTheme { Practice() } }
    }
}

@Composable
private fun Practice() {
    var exercise by rememberSaveable { mutableIntStateOf(0) }
    BackHandler(exercise != 0) { exercise = 0 }
    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp)) {
            if (exercise != 0) TextButton(onClick = { exercise = 0 }) { Text("К заданиям") }
            when (exercise) {
                1 -> Hello(if (BuildConfig.HELLO_NULL) null else "Максим")
                3 -> TextStyles()
                4 -> StyledButton()
                5 -> Initials()
                6 -> {
                    CornerCircle()
                    Spacer(Modifier.height(12.dp))
                    StretchedCircle()
                }
                7 -> Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    SingleContact()
                    ContactList()
                    ContactRow()
                }
                8 -> WaterTracker()
                10 -> ShoppingCart()
                else -> {
                    Text("Модуль 2", style = MaterialTheme.typography.headlineMedium)
                    val labels = mapOf(1 to "Приветствие", 3 to "Текст", 4 to "Кнопка",
                        5 to "Инициалы", 6 to "Вектор", 7 to "Column и Row",
                        8 to "Трекер воды", 10 to "Корзина")
                    labels.forEach { (number, name) ->
                        TextButton(onClick = { exercise = number }) { Text("$number. $name") }
                    }
                    Text("Задание 2 открывается в Preview. Задание 9 находится в androidTest.")
                }
            }
        }
    }
}


