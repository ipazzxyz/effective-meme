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
        setContent { MaterialTheme { ExerciseScreen() } }
    }
}

@Composable
private fun ExerciseScreen() {
    // null означает, что открыто меню заданий.
    var exercise by rememberSaveable { mutableStateOf<Int?>(null) }
    BackHandler(exercise != null) { exercise = null }
    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp)) {
            if (exercise != null) {
                TextButton(onClick = { exercise = null }) { Text("К заданиям") }
            }
            when (exercise) {
                1 -> {
                    // Параметр сборки -PhelloNull=true включает пример без имени.
                    val name = if (BuildConfig.HELLO_NULL) null else "Максим"
                    Hello(name)
                }
                3 -> TextStyles()
                4 -> StyledButton()
                5 -> Initials()
                else -> ExerciseMenu { number -> exercise = number }
            }
        }
    }
}

@Composable
private fun ExerciseMenu(onSelect: (Int) -> Unit) {
    Text("Модуль 2 · 1–5", style = MaterialTheme.typography.headlineMedium)
    val labels = mapOf(
        1 to "Приветствие",
        3 to "Текст",
        4 to "Кнопка",
        5 to "Инициалы"
    )
    labels.forEach { (number, name) ->
        TextButton(onClick = { onSelect(number) }) { Text("$number. $name") }
    }
    Text("Задание 2 открывается в Preview.")
}
