package com.firhan.simpletodolist.presentation.state

import com.firhan.simpletodolist.domain.model.Todo

data class TodoUiState(
    val todos: List<Todo> = emptyList(),
    val canUndo: Boolean = false,
    val canRedo: Boolean = false
)