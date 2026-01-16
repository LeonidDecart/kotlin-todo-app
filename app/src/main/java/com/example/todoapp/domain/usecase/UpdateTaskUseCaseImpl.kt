package com.example.todoapp.domain.usecase

import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.repository.TaskRepository
import javax.inject.Inject

class UpdateTaskUseCaseImpl @Inject constructor(
    private val repository: TaskRepository
) : UpdateTaskUseCase {
    override suspend fun invoke(task: TaskEntity) {
        repository.updateTask(task)
    }
}
