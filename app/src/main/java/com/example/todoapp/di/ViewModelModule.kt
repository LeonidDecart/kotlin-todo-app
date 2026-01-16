package com.example.todoapp.di

import androidx.lifecycle.ViewModel
import com.example.todoapp.presenter.create.CreateTaskViewModel
import com.example.todoapp.presenter.edit.EditTaskViewModel
import com.example.todoapp.presenter.list.TaskListViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
abstract class ViewModelModule {
    
    @Binds
    @IntoMap
    @ViewModelKey(TaskListViewModel::class)
    abstract fun bindTaskListViewModel(viewModel: TaskListViewModel): ViewModel
    
    @Binds
    @IntoMap
    @ViewModelKey(CreateTaskViewModel::class)
    abstract fun bindCreateTaskViewModel(viewModel: CreateTaskViewModel): ViewModel
    
    @Binds
    @IntoMap
    @ViewModelKey(EditTaskViewModel::class)
    abstract fun bindEditTaskViewModel(viewModel: EditTaskViewModel): ViewModel
}
