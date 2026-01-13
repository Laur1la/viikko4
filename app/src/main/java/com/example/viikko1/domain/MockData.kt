package com.example.viikko1.domain

import java.time.LocalDate

object MockData {

    val taskList = listOf(
        Task(1, "Buy groceries", "Milk, eggs, bread", 2, LocalDate.now().plusDays(1), false),
        Task(2, "Workout", "Gym session", 3, LocalDate.now().plusDays(2), false),
        Task(3, "Read book", "Notes From The Underground", 5, LocalDate.now().plusDays(3), false),
        Task(4, "Call mom", "Weekly call", 1, LocalDate.now(), false),
        Task(5, "Project deadline", "Finish Android project", 5, LocalDate.now().plusDays(4), false)
    )
}
