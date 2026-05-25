package com.firhan.simpletodolist.presentation.viewmodel

import com.firhan.simpletodolist.domain.model.Todo

sealed class TodoAction {
    data class Add(val todo: Todo) : TodoAction()
    data class Delete(val todo: Todo) : TodoAction()
    data class Update(val oldTodo: Todo, val newTodo: Todo) : TodoAction()
}