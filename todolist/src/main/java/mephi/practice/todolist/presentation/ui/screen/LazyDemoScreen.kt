package mephi.practice.todolist.presentation.ui.screen

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import mephi.practice.todolist.R

private data class LessonCard(
    val number: Int,
    val title: String,
    val description: String,
    @DrawableRes val imageId: Int
)

@Composable
fun LazyDemoScreen(back: () -> Unit) {
    val cards = remember {
        val topics = listOf("Оформление текста", "Композиция в Row", "Разметка в Column",
            "Состояние экрана", "Обработка нажатий", "Изображения", "Темы Material",
            "Навигация", "Адаптивная вёрстка", "Тестирование UI")
        List(1000) { i ->
            LessonCard(i + 1, "Карточка №${i + 1}",
                "Блок ${i / topics.size + 1} · ${topics[i % topics.size]}", R.drawable.ic_task)
        }
    }
    val state = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val range by remember {
        derivedStateOf {
            val visible = state.layoutInfo.visibleItemsInfo
            if (visible.isEmpty()) "" else "${visible.first().index + 1}–${visible.last().index + 1}"
        }
    }
    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = back) { Text("Назад") }
            Spacer(Modifier.weight(1f))
            TextButton(onClick = { scope.launch { state.scrollToItem(0) } }) { Text("В начало") }
            TextButton(onClick = { scope.launch { state.scrollToItem(cards.lastIndex) } }) { Text("В конец") }
        }
        Text("LazyColumn", style = MaterialTheme.typography.headlineMedium)
        Text("На экране: $range из ${cards.size}", Modifier.padding(vertical = 8.dp),
            style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        LazyColumn(Modifier.weight(1f).testTag("lesson-list"), state = state,
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(cards, key = { it.number }) { card ->
                Card(Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Image(painterResource(card.imageId), null, Modifier.size(36.dp))
                        Column(Modifier.padding(start = 12.dp)) {
                            Text(card.title, style = MaterialTheme.typography.titleMedium)
                            Text(card.description, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
