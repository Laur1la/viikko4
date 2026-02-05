package com.example.viikko1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.viikko1.navigation.Routes
import com.example.viikko1.view.CalendarScreen
import com.example.viikko1.view.HomeScreen
import com.example.viikko1.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val taskViewModel: TaskViewModel = viewModel()
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Routes.ROUTE_HOME
                ) {
                    composable(Routes.ROUTE_HOME) {
                        HomeScreen(
                            taskViewModel = taskViewModel,
                            onNavigateCalendar = { navController.navigate(Routes.ROUTE_CALENDAR) }
                        )
                    }
                    composable(Routes.ROUTE_CALENDAR) {
                        CalendarScreen(
                            taskViewModel = taskViewModel,
                            onNavigateHome = { navController.navigate(Routes.ROUTE_HOME) }
                        )
                    }
                }
            }
        }
    }
}
