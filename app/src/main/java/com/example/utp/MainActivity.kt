package com.example.utp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.utp.navigation.NavGraph
import com.example.utp.ui.theme.UTPTheme
import com.example.utp.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {

    private val viewModel = TaskViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            UTPTheme {
                NavGraph(viewModel)
            }
        }
    }
}