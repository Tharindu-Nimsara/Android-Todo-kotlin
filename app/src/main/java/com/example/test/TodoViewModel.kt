package com.example.test

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TodoViewModel : ViewModel() {
    private val _todos = MutableLiveData<List<Todo>>(emptyList())
    val todos: LiveData<List<Todo>> = _todos

    fun addTodo(title: String) {
        _todos.value = _todos.value.orEmpty() + Todo(title = title)
    }

    fun toggleDone(id: Long) {
        _todos.value = _todos.value.orEmpty().map { todo ->
            if (todo.id == id) todo.copy(isDone = !todo.isDone) else todo
        }
    }

    fun deleteTodo(id: Long) {
        _todos.value = _todos.value.orEmpty().filter { it.id != id }
    }
}
