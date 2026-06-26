package com.example.home.ui.state

import com.example.home.domain.model.Match

sealed interface MatchUiState {
    data object Loading : MatchUiState
    data class Success(val matches: Result<List<Match>>) : MatchUiState
    data class Error(val message: String) : MatchUiState
}