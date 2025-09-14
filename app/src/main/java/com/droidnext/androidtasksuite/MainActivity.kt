package com.droidnext.androidtasksuite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.droidnext.androidtasksuite.coroutines.runparallelcoroutines.presentation.screen.RunParallelCrtnScreen
import com.droidnext.androidtasksuite.ui.theme.AndroidTaskSuiteTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidTaskSuiteTheme {
                RunParallelCrtnScreen()
            }
        }
    }
}