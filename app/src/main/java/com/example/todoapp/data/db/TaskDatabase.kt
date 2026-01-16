package com.example.todoapp.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.model.TaskStatusConverter

@Database(entities = [TaskEntity::class], version = 1, exportSchema = false)
@TypeConverters(TaskStatusConverter::class)
abstract class TaskDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
}
