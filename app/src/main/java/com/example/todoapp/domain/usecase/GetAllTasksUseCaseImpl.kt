package com.example.todoapp.domain.usecase

import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllTasksUseCaseImpl @Inject constructor(
    private val repository: TaskRepository
) : GetAllTasksUseCase {
    override suspend fun invoke(): Flow<List<TaskEntity>> {
        return repository.getAllTasks()
    }
}
