package com.example.dbapp

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                val owner = LocalViewModelStoreOwner.current
                owner?.let {
                    val vm: WorkoutViewModel = viewModel(
                        it,
                        "WorkoutViewModel",
                        WorkoutViewModelFactory(LocalContext.current.applicationContext as Application)
                    )
                    WorkoutScreen(vm)
                }
            }
        }
    }
}