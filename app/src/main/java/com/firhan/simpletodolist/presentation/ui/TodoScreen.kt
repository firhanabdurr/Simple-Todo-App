package com.firhan.simpletodolist.presentation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Redo
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.firhan.simpletodolist.presentation.components.TodoItem
import com.firhan.simpletodolist.presentation.state.TodoEvent
import com.firhan.simpletodolist.presentation.state.TodoUiState


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoScreen(
    state: TodoUiState,
    onEvent: (TodoEvent) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    var newTodoTitle by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Minimalist Todo") },
                actions = {
                    IconButton(
                        onClick = { onEvent(TodoEvent.Undo) },
                        enabled = state.canUndo
                    ) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.Undo, contentDescription = "Undo")
                    }
                    IconButton(
                        onClick = { onEvent(TodoEvent.Redo) },
                        enabled = state.canRedo
                    ) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.Redo, contentDescription = "Redo")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Tambah Todo")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(state.todos, key = { it.id }) { todo ->
                TodoItem(
                    todo = todo,
                    onToggleStatus = { onEvent(TodoEvent.ToggleDone(it)) },
                    onDelete = { onEvent(TodoEvent.DeleteTodo(it)) }
                )
            }
        }
        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("Todo Baru") },
                text = {
                    OutlinedTextField(
                        value = newTodoTitle,
                        onValueChange = { newTodoTitle = it },
                        placeholder = { Text("Mau ngerjain apa bray?") },
                        singleLine = true
                    )
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (newTodoTitle.isNotBlank()) {
                                onEvent(TodoEvent.AddTodo(newTodoTitle))
                                newTodoTitle = ""
                                showDialog = false
                            }
                        }
                    ) {
                        Text("Simpan")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text("Batal")
                    }
                }
            )
        }
    }
}