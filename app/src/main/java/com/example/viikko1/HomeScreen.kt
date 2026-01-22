package com.example.viikko1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.viikko1.domain.Task
import com.example.viikko1.viewmodel.TaskViewModel
import java.time.LocalDate

@Composable
fun HomeScreen(taskViewModel: TaskViewModel = viewModel()) {

    // Observe tasks from ViewModel
    val tasks by remember { derivedStateOf { taskViewModel.tasks } }

    // State for new task input
    var newTaskTitle by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // -----------------------------
        // SCREEN TITLE
        // -----------------------------
        Text(
            text = "Task List",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        // -----------------------------
        // FILTER BUTTONS
        // -----------------------------
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = { taskViewModel.resetTasks() }) { Text("All") }
            Button(onClick = { taskViewModel.filterByDone(true) }) { Text("Done") }
            Button(onClick = { taskViewModel.filterByDone(false) }) { Text("Not Done") }
            Button(onClick = { taskViewModel.sortByDueDate() }) { Text("Sort by Age") }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // -----------------------------
        // TASK LIST
        // -----------------------------
        LazyColumn(
            modifier = Modifier.weight(1f) // Takes all space above Add row
        ) {
            items(tasks) { task ->
                TaskItem(
                    task = task,
                    onToggleDone = { taskViewModel.toggleDone(task.id) },
                    onDelete = { taskViewModel.removeTask(task.id) }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // -----------------------------
        // ADD NEW TASK ROW (BOTTOM)
        // -----------------------------
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = newTaskTitle,
                onValueChange = { newTaskTitle = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("New task title") }
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = {
                if (newTaskTitle.isNotBlank()) {
                    val nextId = (tasks.maxOfOrNull { it.id } ?: 0) + 1
                    taskViewModel.addTask(
                        Task(
                            id = nextId,
                            title = newTaskTitle,
                            description = "",
                            priority = 1,
                            dueDate = LocalDate.now().plusDays(1),
                            done = false
                        )
                    )
                    newTaskTitle = "" // clear input after adding
                }
            }) {
                Text("Add")
            }
        }
    }
}

@Composable
fun TaskItem(
    task: Task,
    onToggleDone: () -> Unit,
    onDelete: () -> Unit
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = task.done,
                onCheckedChange = { onToggleDone() }
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 8.dp)
            ) {
                Text(task.title, style = MaterialTheme.typography.titleMedium)
                if (task.description.isNotBlank()) {
                    Text(task.description)
                }
                Text("Due: ${task.dueDate}")
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Delete button
            Button(onClick = { onDelete() }) {
                Text("Delete")
            }
        }
        Divider()
    }
}
