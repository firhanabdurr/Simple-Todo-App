package com.firhan.simpletodolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.firhan.simpletodolist.domain.model.Todo
import com.firhan.simpletodolist.domain.usecase.TodoUseCases
import com.firhan.simpletodolist.presentation.state.TodoEvent
import com.firhan.simpletodolist.presentation.state.TodoUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoViewModel @Inject constructor(
    private val todoUseCases: TodoUseCases
) : ViewModel() {

    private val _state = MutableStateFlow(TodoUiState())
    val state = _state.asStateFlow()

    private val undoStack = ArrayDeque<TodoAction>()
    private val redoStack = ArrayDeque<TodoAction>()

    init {
        getTodos()
    }

    private fun getTodos() {
        viewModelScope.launch {
            todoUseCases.getTodos().collect { todoList ->
                _state.update { it.copy(todos = todoList) }
            }
        }
    }

    fun onEvent(event: TodoEvent) {
        when (event) {
            is TodoEvent.AddTodo -> {
                val newTodo = Todo(title = event.title, isDone = false)
                viewModelScope.launch {
                    todoUseCases.addTodo(newTodo)
                    clearRedoStack()
                }
            }

            is TodoEvent.DeleteTodo -> {
                viewModelScope.launch {
                    todoUseCases.deleteTodo(event.todo)
                    pushToUndo(TodoAction.Delete(event.todo))
                }
            }

            is TodoEvent.ToggleDone -> {
                viewModelScope.launch {
                    val updatedTodo = event.todo.copy(isDone = !event.todo.isDone)
                    todoUseCases.addTodo(updatedTodo)

                    pushToUndo(TodoAction.Update(oldTodo = event.todo, newTodo = updatedTodo))
                }
            }

            TodoEvent.Undo -> performUndo()
            TodoEvent.Redo -> performRedo()
        }
    }

    private fun performUndo() {
        if (undoStack.isEmpty()) return

        viewModelScope.launch {
            val lastAction = undoStack.removeLast()

            when (lastAction) {
                is TodoAction.Delete -> todoUseCases.addTodo(lastAction.todo)
                is TodoAction.Add -> todoUseCases.deleteTodo(lastAction.todo)
                is TodoAction.Update -> todoUseCases.addTodo(lastAction.oldTodo)
            }

            redoStack.addLast(lastAction)
            updateStackState()
        }
    }

    private fun performRedo() {
        if (redoStack.isEmpty()) return

        viewModelScope.launch {
            val redoAction = redoStack.removeLast()

            when (redoAction) {
                is TodoAction.Delete -> todoUseCases.deleteTodo(redoAction.todo)
                is TodoAction.Add -> todoUseCases.addTodo(redoAction.todo)
                is TodoAction.Update -> todoUseCases.addTodo(redoAction.newTodo)
            }

            undoStack.addLast(redoAction)
            updateStackState()
        }
    }

    private fun pushToUndo(action: TodoAction) {
        undoStack.addLast(action)
        clearRedoStack()
        updateStackState()
    }

    private fun clearRedoStack() {
        redoStack.clear()
        updateStackState()
    }

    private fun updateStackState() {
        _state.update {
            it.copy(
                canUndo = undoStack.isNotEmpty(),
                canRedo = redoStack.isNotEmpty()
            )
        }
    }
}