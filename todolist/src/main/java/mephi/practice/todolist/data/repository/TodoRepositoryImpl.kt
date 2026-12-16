package mephi.practice.todolist.data.repository

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import mephi.practice.todolist.data.model.TodoItemDto
import mephi.practice.todolist.domain.model.TodoItem
import mephi.practice.todolist.domain.repository.TodoRepository

class TodoRepositoryImpl(private val load: suspend () -> List<TodoItemDto>) : TodoRepository {
    private val mutex = Mutex()
    private var tasks: List<TodoItem>? = null

    override suspend fun getTodos() = mutex.withLock { currentTasks() }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            tasks = currentTasks().map { if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it }
        }
    }

    private suspend fun currentTasks(): List<TodoItem> =
        tasks ?: load().map { TodoItem(it.id, it.title, it.description, it.isCompleted) }
            .also { tasks = it }
}
