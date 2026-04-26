package com.example.utp.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.utp.viewmodel.TaskViewModel

@Composable
fun HomeScreen(navController: NavController, viewModel: TaskViewModel) {

    var input by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("To-Do List", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            TextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Tambah tugas...") }
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = {
                if (input.isNotBlank()) {
                    viewModel.addTask(input)
                    input = ""
                }
            }) {
                Text("Tambah")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(viewModel.taskList) { task ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    onClick = {
                        navController.navigate("detail/${task.id}")
                    }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {

                        Column(modifier = Modifier.weight(1f)) {
                            Text(task.title)

                            Text(
                                text = if (task.isDone) "Selesai" else "Belum",
                                color = if (task.isDone) Color(0xFF4CAF50) else Color(0xFFF44336)
                            )
                        }

                        Button(
                            onClick = {
                                viewModel.deleteTask(task)
                            }
                        ) {
                            Text("Hapus")
                        }
                    }
                }
            }
        }
    }
}