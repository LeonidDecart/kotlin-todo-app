package com.example.todoapp.di

import android.content.Context
import com.example.todoapp.App

val Context.appComponent: AppComponent
    get() = (applicationContext as App).appComponent
