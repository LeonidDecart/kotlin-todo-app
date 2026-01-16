package com.example.todoapp.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.todoapp.data.db.TaskDao
import com.example.todoapp.data.db.TaskDatabase
import com.example.todoapp.data.repository.TaskRepository
import com.example.todoapp.data.repository.TaskRepositoryImpl
import com.example.todoapp.domain.usecase.*
import dagger.Binds
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
interface AppBindsModule {
    
    @Binds
    @Singleton
    fun bindTaskRepository(impl: TaskRepositoryImpl): TaskRepository
    
    @Binds
    @Singleton
    fun bindGetAllTasksUseCase(impl: GetAllTasksUseCaseImpl): GetAllTasksUseCase
    
    @Binds
    @Singleton
    fun bindGetTaskByIdUseCase(impl: GetTaskByIdUseCaseImpl): GetTaskByIdUseCase
    
    @Binds
    @Singleton
    fun bindCreateTaskUseCase(impl: CreateTaskUseCaseImpl): CreateTaskUseCase
    
    @Binds
    @Singleton
    fun bindUpdateTaskUseCase(impl: UpdateTaskUseCaseImpl): UpdateTaskUseCase
    
    @Binds
    @Singleton
    fun bindDeleteTaskUseCase(impl: DeleteTaskUseCaseImpl): DeleteTaskUseCase
    
    companion object {
        
        @Provides
        fun provideContext(app: Application): Context = app.applicationContext
        
        @Provides
        @Singleton
        fun provideDatabase(context: Context): TaskDatabase {
            return Room.databaseBuilder(
                context,
                TaskDatabase::class.java,
                "tasks.db"
            ).build()
        }
        
        @Provides
        @Singleton
        fun provideTaskDao(database: TaskDatabase): TaskDao {
            return database.taskDao()
        }
    }
}
