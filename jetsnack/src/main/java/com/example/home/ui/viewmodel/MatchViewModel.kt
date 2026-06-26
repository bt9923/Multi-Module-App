package com.example.home.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.home.domain.usecase.GetMatchUseCase
import com.example.home.ui.state.MatchUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MatchViewModel @Inject constructor(
    private val getMatchUseCase: GetMatchUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow<MatchUiState>(MatchUiState.Loading)
    val uiState: StateFlow<MatchUiState> = _uiState.asStateFlow()

    fun loadMatches() {
        viewModelScope.launch {
            _uiState.value = MatchUiState.Loading

            try {
                // Execute the UseCase directly
                val user = getMatchUseCase()
                _uiState.value = MatchUiState.Success(user)
            } catch (e: Exception) {
                _uiState.value = MatchUiState.Error(e.localizedMessage ?: "Unknown Error")
            }
        }
    }

}