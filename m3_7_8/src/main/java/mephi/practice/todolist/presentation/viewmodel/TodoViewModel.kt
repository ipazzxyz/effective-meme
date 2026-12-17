package mephi.practice.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mephi.practice.todolist.domain.model.TodoItem
import mephi.practice.todolist.domain.usecase.GetTodosUseCase
import mephi.practice.todolist.domain.usecase.ToggleTodoUseCase

sealed interface TodoState {
    data object Loading : TodoState
    data class Content(val tasks: List<TodoItem>) : TodoState
    data object Error : TodoState
}

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase
) : ViewModel() {
    private val mutableState = MutableStateFlow<TodoState>(TodoState.Loading)
    val state = mutableState.asStateFlow()

    init { refresh() }

    fun refresh() = update {}
    fun toggle(id: Int) = update { toggleTodo(id) }

    private fun update(action: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                action()
                mutableState.value = TodoState.Content(getTodos())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                mutableState.value = TodoState.Error
            }
        }
    }
}
