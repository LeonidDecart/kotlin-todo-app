package com.example.todoapp.domain.usecase

import com.example.todoapp.data.model.TaskEntity

interface CreateTaskUseCase {
    suspend operator fun invoke(task: TaskEntity)
}
