package com.example.todoapp.presenter.list

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.domain.usecase.GetAllTasksUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

class TaskListViewModel @Inject constructor(
    private val getAllTasksUseCase: GetAllTasksUseCase
) : ViewModel() {
    
    private val _tasks = MutableLiveData<List<TaskEntity>>()
    val tasks: LiveData<List<TaskEntity>> = _tasks
    
    init {
        loadTasks()
    }
    
    private fun loadTasks() {
        viewModelScope.launch(Dispatchers.IO) {
            getAllTasksUseCase()
                .catch { e -> 
                    e.printStackTrace()
                }
                .collect { taskList ->
                    _tasks.postValue(taskList)
                }
        }
    }
}
