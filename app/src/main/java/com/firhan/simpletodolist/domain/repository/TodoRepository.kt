package com.firhan.simpletodolist.domain.repository

import  com.firhan.simpletodolist.domain.model.Todo
import  kotlinx.coroutines.flow.Flow

interface TodoRepository {
    fun getTodos(): Flow<List<Todo>>
    suspend fun insertTodo(todo: Todo)
    suspend fun deleteTodo(todo: Todo)
}