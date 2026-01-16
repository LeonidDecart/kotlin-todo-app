package com.example.todoapp.domain.usecase

import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.repository.TaskRepository
import javax.inject.Inject

class CreateTaskUseCaseImpl @Inject constructor(
    private val repository: TaskRepository
) : CreateTaskUseCase {
    override suspend fun invoke(task: TaskEntity) {
        repository.insertTask(task)
    }
}
