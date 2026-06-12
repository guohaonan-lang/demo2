package com.example.taskclock.viewmodel

import androidx.lifecycle.ViewModel
import com.example.taskclock.db.TaskDao
import com.example.taskclock.model.Task
import kotlinx.coroutines.flow.Flow

class Fragment1_ViewModel(private val taskDao: TaskDao) : ViewModel() {

    val task: Flow<List<Task>> = taskDao.getAllTask()

    suspend fun addTask(task: Task){
        taskDao.insertTask(task)
    }
    suspend fun deleteTask(task: Task){
        taskDao.deleteTask(task)
    }
    suspend fun updateTask(task: Task){
        taskDao.updateTask(task)
    }

}