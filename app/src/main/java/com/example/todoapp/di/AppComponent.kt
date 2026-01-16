package com.example.todoapp.di

import android.app.Application
import com.example.todoapp.presenter.create.CreateTaskFragment
import com.example.todoapp.presenter.edit.EditTaskFragment
import com.example.todoapp.presenter.list.TaskListFragment
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [AppBindsModule::class, ViewModelModule::class])
interface AppComponent {
    
    fun inject(fragment: TaskListFragment)
    fun inject(fragment: CreateTaskFragment)
    fun inject(fragment: EditTaskFragment)
    
    @Component.Factory
    interface Factory {
        fun create(@BindsInstance app: Application): AppComponent
    }
}
