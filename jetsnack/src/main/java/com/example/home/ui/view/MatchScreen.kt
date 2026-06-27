package com.example.home.ui.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.home.R
import com.example.home.domain.model.Match
import com.example.home.domain.model.Team
import com.example.home.ui.state.MatchUiState
import com.example.home.ui.theme.MultiModuleApplicationTheme
import com.example.home.ui.viewmodel.MatchViewModel

@OptIn(ExperimentalMaterial3Api::class)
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
            Column (
                modifier = modifier.fillMaxSize(),
            ) {
                repeat(10) {
                    Skeleton(Modifier.padding(16.dp))
                }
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
                        item {
                            Carousel(matches, Modifier)
                        }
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
private fun Carousel(matches: List<Match>, modifier: Modifier = Modifier) {
    // 1. Initialize the Carousel state with the total items
    val carouselState = rememberPagerState { matches.size }

    // 2. Create the Carousel layout
    HorizontalPager(
        state = carouselState,
        modifier = modifier
            .fillMaxWidth(),
        pageSpacing = 10.dp,
        contentPadding = PaddingValues(horizontal = 30.dp)
    ) { index ->
        // 3. Render each item inside the CarouselScope
        ResultCard(
            matches[index],
            modifier = Modifier.padding(
                vertical = dimensionResource(R.dimen.padding_8)
            )
        )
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

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun MatchScreenPreview() {
    MultiModuleApplicationTheme {
        Carousel(listOf(
            Match(
                "", "", "",
            "", "",
            Team("Espartanos asosiacion de futbol", ""),
            Team("Bt FC", ""),
            0,1),
            Match("", "", "",
            "", "",
            Team("Espartanos asosiacion de futbol", ""),
            Team("Bt FC", ""),
            0,1)
            ,Match("", "", "",
            "", "",
            Team("Espartanos asosiacion de futbol", ""),
            Team("Bt FC", ""),
            0,1),
        ), Modifier)
    }
}
