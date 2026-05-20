package com.example.mytasks_lab3.model

import java.util.UUID

enum class Priority(val title: String) {
    LOW("Низький"),
    MEDIUM("Середній"),
    HIGH("Високий")
}

data class Task(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String,
    val priority: Priority,
    val isCompleted: Boolean = false
)