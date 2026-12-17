package mephi.practice.water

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
                else -> ExerciseMenu { number -> exercise = number }
            }
        }
    }
}

@Composable
private fun ExerciseMenu(onSelect: (Int) -> Unit) {
    Text("Модуль 2 · 6–9", style = MaterialTheme.typography.headlineMedium)
    val labels = mapOf(
        6 to "Вектор",
        7 to "Column и Row",
        8 to "Трекер воды"
    )
    labels.forEach { (number, name) ->
        TextButton(onClick = { onSelect(number) }) { Text("$number. $name") }
    }
    Text("Задание 9 находится в androidTest.")
}
