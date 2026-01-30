package com.example.viikko1.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.viikko1.model.Task
import com.example.viikko1.viewmodel.TaskViewModel
import java.time.format.DateTimeFormatter
import java.time.LocalDate

@Composable
fun HomeScreen(taskViewModel: TaskViewModel = viewModel()) {

    val tasks by taskViewModel.tasks.collectAsState()
    var selectedTask by remember { mutableStateOf<Task?>(null) }
    var newTaskTitle by remember { mutableStateOf("") }

    val dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Task List", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(12.dp))

        // FILTER + SORT BUTTONS
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = { taskViewModel.showAll() }) { Text("All") }
            Button(onClick = { taskViewModel.filterByDone(true) }) { Text("Done") }
            Button(onClick = { taskViewModel.filterByDone(false) }) { Text("Not done") }
            Button(onClick = { taskViewModel.sortByDueDate() }) { Text("Sort by date") }
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(tasks) { task ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = task.done,
                            onCheckedChange = { taskViewModel.toggleDone(task.id) }
                        )

                        Column(modifier = Modifier.weight(1f)) {
                            Text(task.title, style = MaterialTheme.typography.titleMedium)
                            if (task.description.isNotBlank()) {
                                Text(task.description, style = MaterialTheme.typography.bodyMedium)
                            }
                            Text(
                                "Due: ${task.dueDate.format(dateFormatter)}",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }

                        Button(onClick = { selectedTask = task }) {
                            Text("Edit")
                        }
                    }
                    Divider()
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        // ADD TASK
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextField(
                value = newTaskTitle,
                onValueChange = { newTaskTitle = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("New task") }
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = {
                if (newTaskTitle.isNotBlank()) {
                    val id = (tasks.maxOfOrNull { it.id } ?: 0) + 1
                    taskViewModel.addTask(
                        Task(
                            id = id,
                            title = newTaskTitle,
                            description = "",
                            priority = 1,
                            dueDate = LocalDate.now().plusDays(1),
                            done = false
                        )
                    )
                    newTaskTitle = ""
                }
            }) {
                Text("Add")
            }
        }
    }

    // DETAIL DIALOG
    selectedTask?.let {
        DetailDialog(
            task = it,
            onDismiss = { selectedTask = null },
            onSave = { updated -> taskViewModel.updateTask(updated) },
            onDelete = {
                taskViewModel.removeTask(it.id)
                selectedTask = null
            }
        )
    }
}
