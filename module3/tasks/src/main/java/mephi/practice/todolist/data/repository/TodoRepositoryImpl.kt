package mephi.practice.todolist.data.repository

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import mephi.practice.todolist.data.model.TodoItemDto
import mephi.practice.todolist.domain.model.TodoItem
import mephi.practice.todolist.domain.repository.TodoRepository

class TodoRepositoryImpl(private val load: suspend () -> List<TodoItemDto>) : TodoRepository {
    // Блокировка защищает общий список при одновременной загрузке и смене статуса.
    private val mutex = Mutex()
    private var tasks: List<TodoItem>? = null

    override suspend fun getTodos() = mutex.withLock { currentTasks() }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            tasks = currentTasks().map { task ->
                if (task.id == id) {
                    task.copy(isCompleted = !task.isCompleted)
                } else {
                    task
                }
            }
        }
    }

    private suspend fun currentTasks(): List<TodoItem> {
        // JSON задаёт начальные значения. Повторное чтение сбросило бы отметки пользователя.
        val cached = tasks
        if (cached != null) return cached

        val loaded = load().map { dto ->
            TodoItem(
                id = dto.id,
                title = dto.title,
                description = dto.description,
                isCompleted = dto.isCompleted
            )
        }
        tasks = loaded
        return loaded
    }
}
