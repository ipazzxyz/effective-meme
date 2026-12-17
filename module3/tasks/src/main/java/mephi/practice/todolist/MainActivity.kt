package mephi.practice.todolist

import android.os.Bundle
import androidx.core.view.WindowCompat
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.ui.Modifier
import androidx.activity.viewModels
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import mephi.practice.todolist.data.local.TodoJsonDataSource
import mephi.practice.todolist.data.repository.TodoRepositoryImpl
import mephi.practice.todolist.domain.usecase.*
import mephi.practice.todolist.navigation.TodoNavigation
import mephi.practice.todolist.presentation.ui.theme.TodoTheme
import mephi.practice.todolist.presentation.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    private val model by viewModels<TodoViewModel> {
        viewModelFactory {
            initializer {
                val source = TodoJsonDataSource(applicationContext)
                val repository = TodoRepositoryImpl {
                    // Чтение файла не должно задерживать отрисовку экрана.
                    withContext(Dispatchers.IO) { source.getTodos() }
                }
                TodoViewModel(
                    getTodos = GetTodosUseCase(repository),
                    toggleTodo = ToggleTodoUseCase(repository)
                )
            }
        }
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        Log.d(TAG, "onCreate")
        setContent {
            val width = calculateWindowSizeClass(this).widthSizeClass
            TodoTheme {
                Surface(Modifier.fillMaxSize().safeDrawingPadding()) { TodoNavigation(model, width) }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }


    companion object {
        private const val TAG = "TodoLifecycle"
    }
}
