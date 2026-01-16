package com.example.todoapp.domain.usecase

import com.example.todoapp.data.model.TaskEntity
import kotlinx.coroutines.flow.Flow

interface GetAllTasksUseCase {
    suspend operator fun invoke(): Flow<List<TaskEntity>>
}
