package mephi.practice.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mephi.practice.todolist.R
import mephi.practice.todolist.domain.model.TodoItem
import mephi.practice.todolist.presentation.ui.component.*

@Composable
fun TodoListScreen(tasks: List<TodoItem>, open: (Int) -> Unit, toggle: (Int) -> Unit,
                   showCounter: () -> Unit, showDemo: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.padding(16.dp)) {
        Text("Список задач", style = MaterialTheme.typography.headlineMedium)
        FilledTonalButton(onClick = showDemo) { Text("Задание 1 · LazyColumn") }
        TextButton(onClick = showCounter) { Text("Счётчик ViewModel") }
        val cards = tasks.map { TodoCardContent(it, R.drawable.ic_task) }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(cards, key = { it.task.id }) { card ->
                TodoCard(card, onOpen = { open(card.task.id) }, onToggle = { toggle(card.task.id) })
            }
        }
    }
}
