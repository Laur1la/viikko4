package com.example.viikko1.viewmodel

import androidx.lifecycle.ViewModel
import com.example.viikko1.model.MockData
import com.example.viikko1.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class TaskViewModel : ViewModel() {

    private val allTasks = MutableStateFlow(MockData.taskList)
    private val _tasks = MutableStateFlow(MockData.taskList)
    val tasks: StateFlow<List<Task>> = _tasks
    val selectedTask = MutableStateFlow<Task?>(null)
    private var currentFilter: ((Task) -> Boolean)? = null

    fun addTask(task: Task) {
        allTasks.update { it + task }
        refreshTasks()
    }

    fun toggleDone(id: Int) {
        allTasks.update {
            it.map { task -> if (task.id == id) task.copy(done = !task.done) else task }
        }
        refreshTasks()
    }

    fun removeTask(id: Int) {
        allTasks.update { it.filterNot { task -> task.id == id } }
        refreshTasks()
    }

    fun updateTask(updatedTask: Task) {
        allTasks.update {
            it.map { task -> if (task.id == updatedTask.id) updatedTask else task }
        }
        refreshTasks()
    }

    fun showAll() {
        currentFilter = null
        refreshTasks()
    }

    fun filterByDone(done: Boolean) {
        currentFilter = { task -> task.done == done }
        refreshTasks()
    }

    fun sortByDueDate() {
        _tasks.value = _tasks.value.sortedBy { it.dueDate }
    }

    fun openTask(id: Int) {
        selectedTask.value = allTasks.value.find { it.id == id }
    }

    fun closeTaskDialog() {
        selectedTask.value = null
    }

    private fun refreshTasks() {
        _tasks.value = allTasks.value.filter { currentFilter?.invoke(it) ?: true }
    }
}
