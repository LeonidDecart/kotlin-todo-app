package com.example.todoapp.domain.usecase

import com.example.todoapp.data.model.TaskEntity

interface UpdateTaskUseCase {
    suspend operator fun invoke(task: TaskEntity)
}
