package mephi.practice.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mephi.practice.todolist.domain.model.TodoItem
import mephi.practice.todolist.presentation.ui.component.TodoCard

@Composable
fun TodoListScreen(
    tasks: List<TodoItem>,
    onOpen: (Int) -> Unit,
    onToggle: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier.padding(16.dp)) {
        Text("Список задач", style = MaterialTheme.typography.headlineMedium)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(tasks, key = { it.id }) { task ->
                TodoCard(
                    task = task,
                    onOpen = { onOpen(task.id) },
                    onToggle = { onToggle(task.id) }
                )
            }
        }
    }
}
