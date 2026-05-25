package com.firhan.simpletodolist.core.di
import android.app.Application
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import androidx.room.Room
import com.firhan.simpletodolist.data.local.TodoDatabase
import com.firhan.simpletodolist.domain.repository.TodoRepository
import com.firhan.simpletodolist.domain.repository.TodoRepositoryImpl
import com.firhan.simpletodolist.domain.usecase.AddTodoUseCase
import com.firhan.simpletodolist.domain.usecase.DeleteTodoUseCase
import com.firhan.simpletodolist.domain.usecase.GetTodosUseCase
import com.firhan.simpletodolist.domain.usecase.TodoUseCases


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideTodoDatabase(app: Application): TodoDatabase {
        return Room.databaseBuilder(
            app,
            TodoDatabase::class.java,
            TodoDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideTodoRepository(db: TodoDatabase): TodoRepository {
        return TodoRepositoryImpl(db.dao)
    }

    @Provides
    @Singleton
    fun provideTodoUseCases(repository: TodoRepository): TodoUseCases {
        return TodoUseCases(
            getTodos = GetTodosUseCase(repository),
            addTodo = AddTodoUseCase(repository),
            deleteTodo = DeleteTodoUseCase(repository)
        )
    }
}