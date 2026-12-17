package mephi.practice.todolist.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import mephi.practice.todolist.presentation.ui.screen.*
import mephi.practice.todolist.presentation.viewmodel.*

@Composable
fun TodoNavigation(model: TodoViewModel, width: WindowWidthSizeClass) {
    val state by model.state.collectAsStateWithLifecycle()
    when (val current = state) {
        TodoState.Loading -> CircularProgressIndicator(Modifier.padding(16.dp))
        TodoState.Error -> TextButton(onClick = { model.refresh() }) { Text("Повторить загрузку") }
        is TodoState.Content -> {
            val nav = rememberNavController()
            val wide = when (width) {
                WindowWidthSizeClass.Compact -> false
                WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> true
                else -> false
            }
            NavHost(nav, startDestination = "home", modifier = Modifier.fillMaxSize()) {
                composable("home") {
                    TodoLayout(wide, list = { modifier ->
                        TodoListScreen(current.tasks, { nav.navigate("details/$it") }, { model.toggle(it) },
                            { nav.navigate("counter") }, { nav.navigate("lazy") }, modifier)
                    }, details = { modifier -> Text("Выбери задачу из списка", modifier.padding(16.dp)) })
                }
                composable("details/{id}", arguments = listOf(navArgument("id") { type = NavType.IntType })) { entry ->
                    val task = current.tasks.find { it.id == entry.arguments?.getInt("id") }
                    TodoLayout(wide, showList = false, list = { modifier ->
                        TodoListScreen(current.tasks, { nav.navigate("details/$it") { popUpTo("home") } },
                            { model.toggle(it) }, { nav.navigate("counter") }, { nav.navigate("lazy") }, modifier)
                    }, details = { modifier -> TodoDetailScreen(task, { nav.popBackStack() }, modifier) })
                }
                composable("lazy") { LazyDemoScreen { nav.popBackStack() } }
                composable("counter") {
                    val counter: CounterViewModel = viewModel()
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        TextButton(onClick = { nav.popBackStack() }) { Text("Назад") }
                        Text("Счётчик: ${counter.count}", style = MaterialTheme.typography.headlineMedium)
                        Button(onClick = counter::increment) { Text("+1") }
                    }
                }
            }
        }
    }
}

@Composable
private fun TodoLayout(wide: Boolean, showList: Boolean = true,
                       list: @Composable (Modifier) -> Unit, details: @Composable (Modifier) -> Unit) {
    if (wide) {
        Row(Modifier.fillMaxSize()) {
            list(Modifier.weight(1f).fillMaxHeight())
            details(Modifier.weight(1f).fillMaxHeight())
        }
    } else if (showList) {
        list(Modifier.fillMaxSize())
    } else {
        details(Modifier.fillMaxSize())
    }
}
