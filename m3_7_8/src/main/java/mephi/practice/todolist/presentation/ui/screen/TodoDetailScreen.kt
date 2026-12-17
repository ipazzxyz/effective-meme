package mephi.practice.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import mephi.practice.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(task: TodoItem?, back: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.padding(16.dp).testTag("todo-detail"), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TextButton(onClick = back) { Text("Назад") }
        if (task == null) {
            Text("Задача не найдена")
        } else {
            Text(task.title, style = MaterialTheme.typography.headlineMedium)
            Text(task.description)
            Text(if (task.isCompleted) "Выполнена" else "Не выполнена")
        }
    }
}
