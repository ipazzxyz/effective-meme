package mephi.practice.todolist.domain.usecase

import mephi.practice.todolist.domain.repository.TodoRepository

class GetTodosUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke() = repository.getTodos()
}
