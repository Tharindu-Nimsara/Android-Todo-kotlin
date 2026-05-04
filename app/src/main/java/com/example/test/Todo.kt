package com.example.test

data class Todo(
    val id: Long = System.currentTimeMillis(),
    val title: String,
    val isDone: Boolean = false
)
