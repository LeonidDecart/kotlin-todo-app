package com.example.todoapp

import android.app.Application
import com.example.todoapp.di.AppComponent
import com.example.todoapp.di.DaggerAppComponent

class App : Application() {
    
    lateinit var appComponent: AppComponent
        private set
    
    override fun onCreate() {
        super.onCreate()
        
        appComponent = DaggerAppComponent.factory().create(this as Application)
    }
}
