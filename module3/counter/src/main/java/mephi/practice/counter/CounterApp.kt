package mephi.practice.counter

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*

@Composable
fun CounterApp(width: WindowWidthSizeClass, model: CounterViewModel) {
    val wide = when (width) {
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> true
        WindowWidthSizeClass.Compact -> false
        else -> false
    }
    val nav = rememberNavController()
    NavHost(nav, startDestination = "Home") {
        composable("Home") {
            Row(Modifier.fillMaxSize()) {
                CounterPanel(model, Modifier.weight(1f)) {
                    OutlinedButton(onClick = { nav.navigate("Details") }) { Text("Подробнее") }
                }
                if (wide) Card(Modifier.weight(1f).padding(16.dp)) {
                    Text("Откройте подробности, чтобы увидеть статистику нажатий.", Modifier.padding(20.dp))
                }
            }
        }
        composable("Details") {
            Row(Modifier.fillMaxSize()) {
                if (wide) CounterPanel(model, Modifier.weight(1f))
                StatisticsPanel(model.count, Modifier.weight(1f)) {
                    nav.popBackStack()
                }
            }
        }
    }
}

@Composable
private fun CounterPanel(
    model: CounterViewModel,
    modifier: Modifier,
    actions: @Composable () -> Unit = {}
) {
    Column(modifier.verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Счётчик: ${model.count}", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = model::increment) { Text("+1") }
        actions()
    }
}

@Composable
private fun StatisticsPanel(count: Int, modifier: Modifier, onBack: () -> Unit) {
    Card(modifier.padding(16.dp)) {
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Статистика", style = MaterialTheme.typography.headlineSmall)
            Text("Количество нажатий: $count")
            Text("ViewModel сохраняет значение при повороте экрана.")
            TextButton(onClick = onBack) { Text("Назад") }
        }
    }
}
