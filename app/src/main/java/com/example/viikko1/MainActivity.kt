package com.example.viikko1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.viikko1.domain.*
import java.time.LocalDate

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent käynnistää Jetpack Compose UI:n
        setContent {
            MaterialTheme {
                // TaskApp on pää-UI-komponentti
                TaskApp()
            }
        }
    }
}

@Composable
fun TaskApp() {

    // allTasks sisältää koko tehtävälistan
    var allTasks by remember { mutableStateOf(MockData.taskList) }

    // visibleTasks sisältää tällä hetkellä näytettävät tehtävät
    // (käytetään suodattamiseen ja lajitteluun)
    var visibleTasks by remember { mutableStateOf(allTasks) }

    // Pää-sarakkeen layout
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Sovelluksen otsikko
        Text(
            text = "Task List",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        // -----------------------------
        // SUODATUS & LAJITTELU NAPIT
        // -----------------------------
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            // Näytä kaikki tehtävät
            Button(onClick = {
                visibleTasks = allTasks
            }) {
                Text("All")
            }

            // Näytä vain suoritetut tehtävät
            Button(onClick = {
                visibleTasks = filterByDone(allTasks, true)
            }) {
                Text("Done")
            }

            // Näytä vain tekemättömät tehtävät
            Button(onClick = {
                visibleTasks = filterByDone(allTasks, false)
            }) {
                Text("Not Done")
            }

            // Lajittele tehtävät erääntymispäivän mukaan (vanhin ensin)
            Button(onClick = {
                visibleTasks = sortByDueDate(visibleTasks)
            }) {
                Text("Sort by Age")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // -----------------------------
        // TEHTÄVÄLISTA
        // -----------------------------
        visibleTasks.forEach { task ->

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Checkbox näyttää tehtävän "done"-tilan
                Checkbox(
                    checked = task.done,
                    onCheckedChange = {
                        // Vaihdetaan tehtävän tila molemmissa listoissa
                        allTasks = toggleDone(allTasks, task.id)
                        visibleTasks = toggleDone(visibleTasks, task.id)
                    }
                )

                // Tehtävän tiedot checkboxin vieressä
                Column(modifier = Modifier.padding(start = 8.dp)) {
                    Text(task.title, style = MaterialTheme.typography.titleMedium)
                    Text(task.description)
                    Text("Due: ${task.dueDate}")
                }
            }

            Divider()
        }

        // Työntää "Add Task" -napin näytön alaosaan
        Spacer(modifier = Modifier.weight(1f))

        // -----------------------------
        // LISÄÄ UUSI TEHTÄVÄ -NAPPULA
        // -----------------------------
        Button(
            onClick = {
                // Luodaan uusi tehtävä oletusarvoilla
                val newTask = Task(
                    id = allTasks.size + 1,
                    title = "New Task",
                    description = "Added from button",
                    priority = 1,
                    dueDate = LocalDate.now().plusDays(1),
                    done = false
                )

                // Lisätään tehtävä koko listaan
                allTasks = addTask(allTasks, newTask)

                // Päivitetään näkyvä lista
                visibleTasks = allTasks
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add New Task")
        }
    }
}
