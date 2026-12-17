package mephi.practice.todolist.data.local

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import mephi.practice.todolist.data.model.TodoItemDto

class TodoJsonDataSource(private val context: Context) {
    fun getTodos(): List<TodoItemDto> {
        val type = object : TypeToken<List<TodoItemDto>>() {}.type
        return context.assets.open("todos.json").bufferedReader().use { Gson().fromJson(it, type) }
    }
}
