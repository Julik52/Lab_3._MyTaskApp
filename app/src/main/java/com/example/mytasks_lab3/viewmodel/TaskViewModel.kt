package com.example.mytasks_lab3.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mytasks_lab3.model.Priority
import com.example.mytasks_lab3.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskViewModel : ViewModel() {
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    fun getTask(id: String): Task? {
        return _tasks.value.find { it.id == id }
    }

    fun addTask(title: String, description: String, priority: Priority) {
        val newTask = Task(title = title, description = description, priority = priority)
        _tasks.value = _tasks.value + newTask
    }

    fun updateTask(id: String, title: String, description: String, priority: Priority) {
        _tasks.value = _tasks.value.map {
            if (it.id == id) it.copy(title = title, description = description, priority = priority) else it
        }
    }

    fun deleteTask(id: String) {
        _tasks.value = _tasks.value.filter { it.id != id }
    }

    // Зміна статусу (виконано/не виконано)
    fun toggleTaskCompletion(id: String, isCompleted: Boolean) {
        _tasks.value = _tasks.value.map {
            if (it.id == id) it.copy(isCompleted = isCompleted) else it
        }
    }
}