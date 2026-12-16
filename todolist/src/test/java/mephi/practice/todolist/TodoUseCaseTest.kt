package mephi.practice.todolist

import kotlinx.coroutines.test.runTest
import mephi.practice.todolist.data.model.TodoItemDto
import mephi.practice.todolist.data.repository.TodoRepositoryImpl
import mephi.practice.todolist.domain.usecase.GetTodosUseCase
import mephi.practice.todolist.domain.usecase.ToggleTodoUseCase
import org.junit.Assert.*
import org.junit.Test

class TodoUseCaseTest {
    private val repo = TodoRepositoryImpl {
        listOf(
            TodoItemDto(1, "Купить молоко", "2 литра", false),
            TodoItemDto(2, "Позвонить маме", "Спросить про выходные", true),
            TodoItemDto(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
        )
    }

    @Test fun getTodosReturnsThreeTasks() = runTest {
        assertEquals(listOf(1, 2, 3), GetTodosUseCase(repo)().map { it.id })
    }

    @Test fun toggleChangesCompletionAndKeepsOtherTasks() = runTest {
        val get = GetTodosUseCase(repo)
        val toggle = ToggleTodoUseCase(repo)
        val before = get()
        toggle(1)
        val after = get()
        assertTrue(after.first().isCompleted)
        assertEquals(before.drop(1), after.drop(1))
        toggle(1)
        assertEquals(before, get())
    }
}