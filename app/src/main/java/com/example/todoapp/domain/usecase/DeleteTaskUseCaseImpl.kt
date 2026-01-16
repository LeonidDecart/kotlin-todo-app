package com.example.todoapp.domain.usecase

import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.repository.TaskRepository
import javax.inject.Inject

class DeleteTaskUseCaseImpl @Inject constructor(
    private val repository: TaskRepository
) : DeleteTaskUseCase {
    override suspend fun invoke(task: TaskEntity) {
        repository.deleteTask(task)
    }
}
