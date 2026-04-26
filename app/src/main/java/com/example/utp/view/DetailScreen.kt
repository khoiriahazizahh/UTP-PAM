package com.example.utp.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.utp.viewmodel.TaskViewModel

@Composable
fun DetailScreen(
    navController: NavController,
    viewModel: TaskViewModel,
    taskId: Int
) {
    val task = viewModel.getTaskById(taskId)

    if (task == null) {
        Text("Task tidak ditemukan")
        return
    }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Detail Tugas", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        Text("Judul: ${task.title}")
        Text("Status: ${if (task.isDone) "Selesai" else "Belum"}")

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            viewModel.toggleDone(task)
        }) {
            Text("Tandai Selesai")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            navController.popBackStack()
        }) {
            Text("Kembali")
        }
    }
}