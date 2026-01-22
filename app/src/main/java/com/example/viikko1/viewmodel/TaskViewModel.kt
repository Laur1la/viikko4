package com.example.viikko1.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.viikko1.domain.MockData
import com.example.viikko1.domain.Task

class TaskViewModel : ViewModel() {

    // Single source of truth for tasks
    var tasks by mutableStateOf(listOf<Task>())
        private set

    init {
        // Initialize with mock data
        tasks = MockData.taskList
    }

    fun addTask(task: Task) {
        tasks = tasks + task
    }

    fun toggleDone(id: Int) {
        tasks = tasks.map { if (it.id == id) it.copy(done = !it.done) else it }
    }

    fun removeTask(id: Int) {
        tasks = tasks.filterNot { it.id == id }
    }

    fun filterByDone(done: Boolean) {
        tasks = tasks.filter { it.done == done }
    }

    fun sortByDueDate() {
        tasks = tasks.sortedBy { it.dueDate }
    }
    fun resetTasks() {
        tasks = MockData.taskList
    }
}
