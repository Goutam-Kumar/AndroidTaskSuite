package com.droidnext.androidtasksuite.coroutines.runparallelcoroutines.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droidnext.androidtasksuite.coroutines.runparallelcoroutines.data.Response
import com.droidnext.androidtasksuite.coroutines.runparallelcoroutines.data.Response1
import com.droidnext.androidtasksuite.coroutines.runparallelcoroutines.data.Response2
import com.droidnext.androidtasksuite.coroutines.runparallelcoroutines.data.Response3
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class RunParallelCrtnViewModel @Inject constructor()  : ViewModel() {

    private val TAG = "RunParallelCrtn"
    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    // Background task 1
    private suspend fun taskToCaptureResponse1() : Response1 {
        Log.d(TAG, "Task 1 started at: ${getCurrentTime()}")

        repeat(10) { second ->
            Log.d(TAG, "Task 1 running... ${second + 1}/10 seconds")
            delay(1_000)
        }

        Log.d(TAG, "Task 1 completed: Time ${getCurrentTime()}")
        return Response1(data1 = "This is response type 1")
    }

    // Background task 2
    private suspend fun taskToCaptureResponse2(): Response2 {
        Log.d(TAG, "Task 2 started at: ${getCurrentTime()}")

        for( i in 1 .. 6) {
            Log.d(TAG, "Task 2 running... ${i}/6 seconds")
            delay(1_000)
        }

        Log.d(TAG, "Task 2 completed: Time ${getCurrentTime()}")
        return Response2(data2 = "This is response type 2")
    }

    // Background task 3
    private suspend fun taskToCaptureResponse3(): Response3 {
        Log.d(TAG, "Task 3 started at: ${getCurrentTime()}")

        coroutineScope {
            // Logging coroutines
            launch {
                repeat(15) { second ->
                    Log.d(TAG, "Task 3 running... ${second + 1}/15 seconds")
                    delay(1_000)
                }
            }

            // Another coroutine runs is parallel
            launch {
                delay(15_000)
            }
        }
        Log.d(TAG, "Task 3 completed: Time ${getCurrentTime()}")
        return Response3(data3 = "This is response type 3")
    }

    private  fun getCurrentTime(): String {
        val currentTimeMillis = System.currentTimeMillis()
        val formatter = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault())
        return formatter.format(Date(currentTimeMillis))
    }

    fun runParallelAndCollectResult() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val defferedResult1 = async { taskToCaptureResponse1() }
                val defferedResult2 = async { taskToCaptureResponse2() }
                val defferedResult3 = async { taskToCaptureResponse3() }

                val result1 = defferedResult1.await()
                val result2 = defferedResult2.await()
                val result3 = defferedResult3.await()

                val result = Response(
                    data1 = result1,
                    data2 = result2,
                    data3 = result3
                )
                _uiState.value = UiState.Success(response = result)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}

sealed class UiState {
    object Loading: UiState()
    data class Success(val response: Response): UiState()
    data class Error(val message: String): UiState()
}