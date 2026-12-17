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

    init {
        refresh()
    }

    fun refresh() {
        loadTasks()
    }

    fun toggle(id: Int) {
        loadTasks(toggleId = id)
    }

    private fun loadTasks(toggleId: Int? = null) {
        viewModelScope.launch {
            try {
                // После нажатия на флажок сначала меняем задачу, затем публикуем весь список.
                if (toggleId != null) toggleTodo(toggleId)
                mutableState.value = TodoState.Content(getTodos())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                mutableState.value = TodoState.Error
            }
        }
    }
}
