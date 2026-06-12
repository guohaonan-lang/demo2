package com.example.taskclock.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("task")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id : Long,
    val title: String,
    val time : Long,
    val isCompleted: Boolean = false
)
