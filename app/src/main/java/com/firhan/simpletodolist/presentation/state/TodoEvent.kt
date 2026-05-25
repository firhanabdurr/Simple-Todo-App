package com.firhan.simpletodolist.presentation.state
import com.firhan.simpletodolist.domain.model.Todo

sealed interface TodoEvent{
    data class AddTodo(val title: String) : TodoEvent
    data class DeleteTodo(val todo: Todo) : TodoEvent
    data class ToggleTodo(val todo: Todo) : TodoEvent
    object Undo : TodoEvent
    object Redo : TodoEvent
}
