package com.example.todoapp.domain.usecase

import com.example.todoapp.data.model.TaskEntity

interface GetTaskByIdUseCase {
    suspend operator fun invoke(taskId: Int): TaskEntity?
}
