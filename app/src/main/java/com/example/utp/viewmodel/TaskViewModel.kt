package com.example.utp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.utp.model.Task

class TaskViewModel : ViewModel() {

    private var currentId = 0

    var taskList = mutableStateListOf<Task>()
        private set

    fun addTask(title: String) {
        taskList.add(Task(currentId++, title))
    }

    fun deleteTask(task: Task) {
        taskList.remove(task)
    }

    fun toggleDone(task: Task) {
        val index = taskList.indexOf(task)
        taskList[index] = task.copy(isDone = !task.isDone)
    }

    fun getTaskById(id: Int): Task? {
        return taskList.find { it.id == id }
    }
}