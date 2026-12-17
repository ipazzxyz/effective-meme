package mephi.practice.water

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.*
import androidx.compose.ui.text.*
import androidx.compose.ui.text.style.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*

@Composable
fun WaterTracker() {
    var water by rememberSaveable { mutableIntStateOf(100) }
    var streak by rememberSaveable { mutableIntStateOf(0) }
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Трекер воды", style = MaterialTheme.typography.headlineLarge)
        Text("$water мл", style = MaterialTheme.typography.displaySmall)
        Text("Дней подряд: $streak")
        Button(onClick = { water += 250 }) { Text("+250 мл") }
        Button(onClick = {
            streak = if (water >= 1500) streak + 1 else 0
            water = 0
        }) { Text("Завершить день") }
    }
}
