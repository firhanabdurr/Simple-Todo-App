package com.firhan.simpletodolist.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.firhan.simpletodolist.domain.model.Todo

@Entity(tableName = "todo_table")
data class TodoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val isDone: Boolean
) {
    // Fungsi mapper dari Entity ke Domain Model
    fun toDomain(): Todo = Todo(
        id = id,
        title = title,
        isDone = isDone
    )
}

// Extension function mapper dari Domain Model ke Entity
fun Todo.toEntity(): TodoEntity = TodoEntity(
    id = id,
    title = title,
    isDone = isDone
)