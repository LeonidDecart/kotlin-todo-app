package com.example.todoapp.presenter.create

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.model.TaskStatus
import com.example.todoapp.domain.usecase.CreateTaskUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

class CreateTaskViewModel @Inject constructor(
    private val createTaskUseCase: CreateTaskUseCase
) : ViewModel() {
    
    private val _taskCreated = MutableLiveData<Boolean>()
    val taskCreated: LiveData<Boolean> = _taskCreated
    
    fun createTask(title: String, description: String) {
        if (title.isBlank()) {
            return
        }
        
        viewModelScope.launch(Dispatchers.IO) {
            val task = TaskEntity(
                title = title,
                description = description,
                status = TaskStatus.TODO
            )
            createTaskUseCase(task)
            _taskCreated.postValue(true)
        }
    }
}
