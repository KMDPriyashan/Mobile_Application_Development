// MainActivity.kt

package com.example.fieldresearchchecklist // Use your actual package name

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import com.example.fieldresearchchecklist.ui.theme.FieldresearchchecklistTheme
// Define screen routes (best practice for navigation)
object Destinations {
    const val TASK_LIST_ROUTE = "tasklist"
    const val CREATE_TASK_ROUTE = "createtask"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Replace 'YourAppTheme' with your actual theme name
            FieldresearchchecklistTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FieldResearchChecklistApp()
                }
            }
        }
    }
}

@Composable
fun FieldResearchChecklistApp() {
    // 1. ARCHITECTURE & STATE MANAGEMENT: Single source of truth
    // val tasks = remember { mutableStateListOf<String>() } is the core requirement.
    val tasks = remember { mutableStateListOf("Buy new research tools", "Schedule lab time", "Review safety protocols") }

    val navController = rememberNavController()

    // Function to add a task, passed down to CreateTaskScreen
    val addTask: (String) -> Unit = { newTask ->
        tasks.add(newTask)
    }

    // 2. NAVIGATION: Setting up the NavHost
    NavHost(
        navController = navController,
        startDestination = Destinations.TASK_LIST_ROUTE // TaskListScreen is the starting destination
    ) {
        // Main Screen: TaskListScreen
        composable(Destinations.TASK_LIST_ROUTE) {
            TaskListScreen(
                tasks = tasks,
                onNavigateToCreateTask = {
                    navController.navigate(Destinations.CREATE_TASK_ROUTE)
                }
            )
        }

        // Second Screen: CreateTaskScreen
        composable(Destinations.CREATE_TASK_ROUTE) {
            CreateTaskScreen(
                onSaveTask = { newTask ->
                    addTask(newTask) // Add the new task to the list
                    navController.popBackStack() // Navigate back after saving (navController.popBackStack())
                },
                onNavigateBack = {
                    // Handles the back arrow in the TopAppBar
                    navController.popBackStack()
                }
            )
        }
    }
}

// NOTE: You will need to import or define 'YourAppTheme' from your ui.theme package.