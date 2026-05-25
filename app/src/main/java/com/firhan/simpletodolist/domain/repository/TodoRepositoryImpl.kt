package com.firhan.simpletodolist.domain.repository

import com.firhan.simpletodolist.data.local.TodoDao
import com.firhan.simpletodolist.data.local.toEntity
import com.firhan.simpletodolist.domain.model.Todo
import com.firhan.simpletodolist.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepositoryImpl(
    private val dao: TodoDao
) : TodoRepository {
    override fun getTodos(): Flow<List<Todo>> {
        return dao.getTodos().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    override suspend fun insertTodo(todo: Todo) {
        dao.insertTodo(todo.toEntity())
    }
    override suspend fun deleteTodo(todo: Todo) {
        dao.deleteTodo(todo.toEntity())
    }
}