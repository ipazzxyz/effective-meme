package mephi.practice.counter

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.navigation.compose.*

private const val TAG = "CounterLifecycle"

class MainActivity : ComponentActivity() {
    private val counter by viewModels<CounterViewModel>()

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize().safeDrawingPadding()) {
                    CounterApp(calculateWindowSizeClass(this).widthSizeClass, counter)
                }
            }
        }
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy") }
}

@Composable
private fun CounterApp(width: WindowWidthSizeClass, model: CounterViewModel) {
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
                if (wide) CounterPanel(model, Modifier.weight(1f)) {}
                Card(Modifier.weight(1f).padding(16.dp)) {
                    Column(Modifier.verticalScroll(rememberScrollState()).padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Статистика", style = MaterialTheme.typography.headlineSmall)
                        Text("Количество нажатий: ${model.count}")
                        Text("ViewModel сохраняет значение при повороте экрана.")
                        TextButton(onClick = { nav.popBackStack() }) { Text("Назад") }
                    }
                }
            }
        }
    }
}

@Composable
private fun CounterPanel(model: CounterViewModel, modifier: Modifier, actions: @Composable () -> Unit) {
    Column(modifier.verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Счётчик: ${model.count}", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = model::increment) { Text("+1") }
        actions()
    }
}
