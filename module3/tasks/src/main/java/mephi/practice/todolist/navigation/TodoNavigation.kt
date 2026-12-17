package mephi.practice.todolist.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import mephi.practice.todolist.domain.model.TodoItem
import mephi.practice.todolist.presentation.ui.screen.*
import mephi.practice.todolist.presentation.viewmodel.*

@Composable
fun TodoNavigation(model: TodoViewModel, width: WindowWidthSizeClass) {
    val state by model.state.collectAsStateWithLifecycle()
    when (val current = state) {
        TodoState.Loading -> CircularProgressIndicator(Modifier.padding(16.dp))
        TodoState.Error -> TextButton(onClick = { model.refresh() }) { Text("Повторить загрузку") }
        is TodoState.Content -> TaskScreens(current.tasks, width, model::toggle)
    }
}

@Composable
private fun TaskScreens(
    tasks: List<TodoItem>,
    width: WindowWidthSizeClass,
    onToggle: (Int) -> Unit
) {
    val nav = rememberNavController()
    val wide = width != WindowWidthSizeClass.Compact

    fun openTask(id: Int) {
        // При выборе другой задачи в двух колонках заменяем старые подробности.
        // Поэтому кнопка «Назад» всегда ведёт к списку.
        nav.navigate("details/$id") { popUpTo("home") }
    }

    NavHost(nav, startDestination = "home", modifier = Modifier.fillMaxSize()) {
        composable("home") {
            Row(Modifier.fillMaxSize()) {
                TodoListScreen(tasks, ::openTask, onToggle, Modifier.weight(1f).fillMaxHeight())
                if (wide) {
                    Text("Выбери задачу из списка", Modifier.weight(1f).padding(16.dp))
                }
            }
        }

        composable(
            route = "details/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            val selectedId = entry.arguments?.getInt("id")
            val selectedTask = tasks.find { it.id == selectedId }

            Row(Modifier.fillMaxSize()) {
                if (wide) {
                    TodoListScreen(tasks, ::openTask, onToggle, Modifier.weight(1f).fillMaxHeight())
                }
                TodoDetailScreen(
                    task = selectedTask,
                    back = { nav.popBackStack() },
                    modifier = Modifier.weight(1f).fillMaxHeight()
                )
            }
        }
    }
}
