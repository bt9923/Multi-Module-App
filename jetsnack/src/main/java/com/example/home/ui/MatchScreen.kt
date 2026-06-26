package com.example.home.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.home.R
import com.example.home.ui.state.MatchUiState
import com.example.home.ui.theme.MultiModuleApplicationTheme
import com.example.home.ui.viewmodel.MatchViewModel

@Composable
fun MatchScreen(
    modifier: Modifier = Modifier,
    viewModel: MatchViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadMatches()
    }

    when (val state = uiState) {
        is MatchUiState.Loading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is MatchUiState.Success -> {
            state.matches.fold(
                onSuccess = { matches ->
                    LazyColumn (
                        modifier = modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        items(matches) { matchData ->
                            ResultCard(
                                matchData,
                                modifier = Modifier.padding(
                                    horizontal = dimensionResource(R.dimen.padding_16),
                                    vertical = dimensionResource(R.dimen.padding_8)
                                )
                            )
                        }
                    }
                },
                onFailure = { error ->
                    ErrorMessage(
                        message = error.localizedMessage ?: "Unknown Error",
                        modifier = modifier
                    )
                }
            )
        }

        is MatchUiState.Error -> {
            ErrorMessage(message = state.message, modifier = modifier)
        }
    }
}

@Composable
private fun ErrorMessage(message: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = message)
    }
}

@Preview(showBackground = true)
@Composable
fun ErrorPreview() {
    MultiModuleApplicationTheme {
        ErrorMessage("Error ")
    }
}

@Preview(showBackground = true)
@Composable
fun MatchScreenPreview() {
    MultiModuleApplicationTheme {
        MatchScreen(Modifier, hiltViewModel())
    }
}
