package mephi.practice.lessons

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

private data class LessonCard(
    val number: Int,
    val title: String,
    val description: String,
    @DrawableRes val imageId: Int
)

@Composable
fun LazyDemoScreen() {
    val cards = remember { createLessonCards() }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    // При прокрутке меняется каждый пиксель. Подпись обновляем только при смене номеров.
    val visibleRange by remember(listState) {
        derivedStateOf {
            val visible = listState.layoutInfo.visibleItemsInfo
            if (visible.isEmpty()) return@derivedStateOf ""
            val first = visible.first().index + 1
            val last = visible.last().index + 1
            "$first–$last"
        }
    }

    fun scrollTo(index: Int) {
        scope.launch { listState.scrollToItem(index) }
    }

    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("Задание 1", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.weight(1f))
            TextButton(onClick = { scrollTo(0) }) { Text("В начало") }
            TextButton(onClick = { scrollTo(cards.lastIndex) }) { Text("В конец") }
        }
        Text("LazyColumn", style = MaterialTheme.typography.headlineMedium)
        Text(
            text = "На экране: $visibleRange из ${cards.size}",
            modifier = Modifier.padding(vertical = 8.dp),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )

        // Данные готовы заранее. LazyColumn создаёт интерфейс карточек по мере прокрутки.
        LazyColumn(
            modifier = Modifier.weight(1f).testTag("lesson-list"),
            state = listState,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(cards, key = { it.number }) { card ->
                LessonCardView(card)
            }
        }
    }
}

@Composable
private fun LessonCardView(card: LessonCard) {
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

private fun createLessonCards(): List<LessonCard> {
    val topics = listOf(
        "Оформление текста", "Композиция в Row", "Разметка в Column",
        "Состояние экрана", "Обработка нажатий", "Изображения", "Темы Material",
        "Навигация", "Адаптивная вёрстка", "Тестирование UI"
    )
    return List(1000) { index ->
        val number = index + 1
        val block = index / topics.size + 1
        val topic = topics[index % topics.size]
        LessonCard(
            number = number,
            title = "Карточка №$number",
            description = "Блок $block · $topic",
            imageId = R.drawable.ic_task
        )
    }
}
