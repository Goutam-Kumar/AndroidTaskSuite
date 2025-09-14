package com.droidnext.androidtasksuite.coroutines.runparallelcoroutines.presentation.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.droidnext.androidtasksuite.coroutines.runparallelcoroutines.data.Response
import com.droidnext.androidtasksuite.coroutines.runparallelcoroutines.presentation.viewmodel.RunParallelCrtnViewModel
import com.droidnext.androidtasksuite.coroutines.runparallelcoroutines.presentation.viewmodel.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RunParallelCrtnScreen() {
    val viewModel: RunParallelCrtnViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()
    var data by remember { mutableStateOf<Response?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        viewModel.runParallelAndCollectResult()
    }

    LaunchedEffect(uiState) {
        val currentState = uiState
        when(currentState) {
            is UiState.Loading -> {
                isLoading = true
                data = null
                errorMessage = null
            }
            is UiState.Success -> {
                isLoading = false
                data = currentState.response
                errorMessage = null
            }
            is UiState.Error -> {
                isLoading = false
                data = null
                errorMessage = currentState.message
            }
        }
    }

    return Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Run Coroutines Parallel") }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {

            if(data != null) {
                Text("Response: ${data.toString()}")
            }

            if(errorMessage != null) {
                Text("Error: $errorMessage")
            }

            if(isLoading) {
                CircularProgressIndicator()
            }
        }
    }
}