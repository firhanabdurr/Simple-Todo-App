package com.firhan.simpletodolist.domain.usecase
import com.firhan.simpletodolist.domain.model.Todo
import com.firhan.simpletodolist.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow


// 1. Get List UseCase
class GetTodosUseCase(private val repository: TodoRepository) {
    operator fun invoke(): Flow<List<Todo>> {
        return repository.getTodos()
    }
}

// 2. Add / Update UseCase (Room REPLACE menghandle insert & update berdasarkan ID)
class AddTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(todo: Todo) {
        if (todo.title.isBlank()) {
            throw IllegalArgumentException("Judul Todo gak boleh kosong bray")
        }
        repository.insertTodo(todo)
    }
}

// 3. Delete UseCase
class DeleteTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(todo: Todo) {
        repository.deleteTodo(todo)
    }
}

data class TodoUseCases(
    val getTodos: GetTodosUseCase,
    val addTodo: AddTodoUseCase,
    val deleteTodo: DeleteTodoUseCase
)