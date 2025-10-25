// TaskListScreen.kt

package com.example.fieldresearchchecklist // Use your actual package name

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(
    tasks: List<String>,
    onNavigateToCreateTask: () -> Unit // Used by the FAB to navigate
) {
    // Must be built using a Scaffold composable.
    Scaffold(
        topBar = {
            // TopAppBar with title "Field Research Checklist"
            TopAppBar(title = { Text("Field Research Checklist") })
        },
        floatingActionButton = {
            // FAB must navigate to CreateTaskScreen when tapped
            FloatingActionButton(onClick = onNavigateToCreateTask) {
                Icon(Icons.Filled.Add, contentDescription = "Add Task")
            }
        }
    ) { paddingValues ->
        // Main content is a LazyColumn
        if (tasks.isEmpty()) {
            // Display a blank message if the list is empty.
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("No tasks yet. Tap the '+' to add one.")
            }
        } else {
            // Display the current list of tasks
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(tasks) { task ->
                    TaskItem(task)
                }
            }
        }
    }
}

@Composable
fun TaskItem(taskDescription: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = taskDescription,
            modifier = Modifier.padding(16.dp)
        )
    }
}