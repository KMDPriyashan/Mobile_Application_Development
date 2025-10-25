// CreateTaskScreen.kt

package com.example.fieldresearchchecklist // Use your actual package name

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateTaskScreen(
    onSaveTask: (String) -> Unit, // Saves the task and triggers back navigation
    onNavigateBack: () -> Unit // Handles the back arrow tap
) {
    // State to hold the user's input
    var taskDescription by remember { mutableStateOf("") }

    // Must be built using a Scaffold composable.
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create New Task") },
                navigationIcon = {
                    // Back arrow icon that navigates back to the previous screen
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // TextField that allows the user to type in a new task description
            OutlinedTextField(
                value = taskDescription,
                onValueChange = { taskDescription = it },
                label = { Text("Task Description") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = false
            )

            Spacer(modifier = Modifier.height(16.dp))

            // "Save Task" Button
            Button(
                onClick = {
                    // When the 'Save Task' button is clicked:
                    // 1. The task description is added to the shared list (via onSaveTask).
                    // 2. The app automatically navigates back (via popBackStack in MainActivity).
                    if (taskDescription.isNotBlank()) {
                        onSaveTask(taskDescription.trim())
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                // Button should be disabled if input is empty
                enabled = taskDescription.isNotBlank()
            ) {
                Text("Save Task")
            }
        }
    }
}