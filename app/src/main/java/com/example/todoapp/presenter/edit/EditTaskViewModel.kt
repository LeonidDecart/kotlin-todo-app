package com.example.todoapp.presenter.edit

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.model.TaskStatus
import com.example.todoapp.domain.usecase.DeleteTaskUseCase
import com.example.todoapp.domain.usecase.GetTaskByIdUseCase
import com.example.todoapp.domain.usecase.UpdateTaskUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

class EditTaskViewModel @Inject constructor(
    private val getTaskByIdUseCase: GetTaskByIdUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModel() {
    
    private val _task = MutableLiveData<TaskEntity>()
    val task: LiveData<TaskEntity> = _task
    
    private val _taskUpdated = MutableLiveData<Boolean>()
    val taskUpdated: LiveData<Boolean> = _taskUpdated
    
    private val _taskDeleted = MutableLiveData<Boolean>()
    val taskDeleted: LiveData<Boolean> = _taskDeleted
    
    fun loadTask(taskId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val task = getTaskByIdUseCase(taskId)
            _task.postValue(task)
        }
    }
    
    fun updateTask(taskId: Int, title: String, description: String, status: TaskStatus) {
        if (title.isBlank()) {
            return
        }
        
        viewModelScope.launch(Dispatchers.IO) {
            val task = TaskEntity(
                id = taskId,
                title = title,
                description = description,
                status = status
            )
            updateTaskUseCase(task)
            _taskUpdated.postValue(true)
        }
    }
    
    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            deleteTaskUseCase(task)
            _taskDeleted.postValue(true)
        }
    }
}
