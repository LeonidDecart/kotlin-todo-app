package com.example.todoapp.domain.usecase

import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.repository.TaskRepository
import javax.inject.Inject

class GetTaskByIdUseCaseImpl @Inject constructor(
    private val repository: TaskRepository
) : GetTaskByIdUseCase {
    override suspend fun invoke(taskId: Int): TaskEntity? {
        return repository.getTaskById(taskId)
    }
}
