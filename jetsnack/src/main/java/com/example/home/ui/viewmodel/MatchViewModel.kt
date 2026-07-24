package com.example.home.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.home.domain.usecase.GetMatchUseCase
import com.example.home.ui.state.MatchUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.retry
import kotlinx.coroutines.launch
import java.util.concurrent.TimeoutException
import javax.inject.Inject

@HiltViewModel
class MatchViewModel @Inject constructor(
    private val getMatchUseCase: GetMatchUseCase
): ViewModel() {

    var currentDelay = 1000L
    val delayFactor = 2

    private val _uiState = MutableStateFlow<MatchUiState>(MatchUiState.Loading)
    val uiState: StateFlow<MatchUiState> = _uiState.asStateFlow()

    fun loadMatches() {
        viewModelScope.launch {
            _uiState.value = MatchUiState.Loading

            getMatchUseCase().flowOn(Dispatchers.IO)
                .retry(retries = 3) { cause ->
                    if (cause is TimeoutException) {
                        delay(currentDelay)
                        currentDelay = (currentDelay * delayFactor)
                        return@retry true
                    } else {
                        return@retry false
                    }
                }
                .catch {
                    println("<<<<<<<<>>>>>>>>>>>>> ${it.cause}")
                    _uiState.value = MatchUiState.Error(it.localizedMessage ?: "Unknown Error")
                }
                .collect {
                    _uiState.value = MatchUiState.Success(it)
                }
        }
    }
}