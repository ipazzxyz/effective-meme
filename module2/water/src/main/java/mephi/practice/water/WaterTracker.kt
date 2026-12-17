package mephi.practice.water

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.unit.dp

private const val GLASS_ML = 250
private const val DAILY_GOAL_ML = 1500

@Composable
fun WaterTracker() {
    // rememberSaveable сохраняет оба счётчика при повороте экрана.
    var waterMl by rememberSaveable { mutableIntStateOf(100) }
    var streakDays by rememberSaveable { mutableIntStateOf(0) }

    fun finishDay() {
        // Сначала проверяем итог дня, затем обнуляем объём воды.
        val goalReached = waterMl >= DAILY_GOAL_ML
        streakDays = if (goalReached) streakDays + 1 else 0
        waterMl = 0
    }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Трекер воды", style = MaterialTheme.typography.headlineLarge)
        Text("$waterMl мл", style = MaterialTheme.typography.displaySmall)
        Text("Дней подряд: $streakDays")

        Button(onClick = { waterMl += GLASS_ML }) {
            Text("+$GLASS_ML мл")
        }
        Button(onClick = ::finishDay) {
            Text("Завершить день")
        }
    }
}
