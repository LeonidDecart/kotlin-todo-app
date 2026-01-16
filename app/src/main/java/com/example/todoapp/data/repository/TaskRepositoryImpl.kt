package com.example.todoapp.data.repository

import com.example.todoapp.data.db.TaskDao
import com.example.todoapp.data.model.TaskEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao
) : TaskRepository {
    
    override fun getAllTasks(): Flow<List<TaskEntity>> = taskDao.getAllTasks()
    
    override suspend fun getTaskById(taskId: Int): TaskEntity? = taskDao.getTaskById(taskId)
    
    override suspend fun insertTask(task: TaskEntity) = taskDao.insertTask(task)
    
    override suspend fun updateTask(task: TaskEntity) = taskDao.updateTask(task)
    
    override suspend fun deleteTask(task: TaskEntity) = taskDao.deleteTask(task)
}
