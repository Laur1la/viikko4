package com.example.viikko1.viewmodel

import androidx.lifecycle.ViewModel
import com.example.viikko1.model.MockData
import com.example.viikko1.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class TaskViewModel : ViewModel() {

    // Single source of truth
    private val allTasks = MutableStateFlow(MockData.taskList)

    // UI state
    private val _tasks = MutableStateFlow(MockData.taskList)
    val tasks: StateFlow<List<Task>> = _tasks

    fun addTask(task: Task) {
        allTasks.update { it + task }
        _tasks.update { it + task }
    }

    fun toggleDone(id: Int) {
        allTasks.update {
            it.map { task ->
                if (task.id == id) task.copy(done = !task.done) else task
            }
        }
        _tasks.update {
            it.map { task ->
                if (task.id == id) task.copy(done = !task.done) else task
            }
        }
    }

    fun removeTask(id: Int) {
        allTasks.update { it.filterNot { task -> task.id == id } }
        _tasks.update { it.filterNot { task -> task.id == id } }
    }

    fun updateTask(updatedTask: Task) {
        allTasks.update {
            it.map { task ->
                if (task.id == updatedTask.id) updatedTask else task
            }
        }
        _tasks.update {
            it.map { task ->
                if (task.id == updatedTask.id) updatedTask else task
            }
        }
    }

    // 🔹 FILTERS

    fun showAll() {
        _tasks.value = allTasks.value
    }

    fun filterByDone(done: Boolean) {
        _tasks.value = allTasks.value.filter { it.done == done }
    }

    fun sortByDueDate() {
        _tasks.value = _tasks.value.sortedBy { it.dueDate }
    }
}
