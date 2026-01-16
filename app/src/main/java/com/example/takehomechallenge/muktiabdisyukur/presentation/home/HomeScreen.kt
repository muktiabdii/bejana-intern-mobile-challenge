package com.example.takehomechallenge.muktiabdisyukur.presentation.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.presentation.common.AppTheme
import com.example.takehomechallenge.muktiabdisyukur.presentation.common.EmptyState
import com.example.takehomechallenge.muktiabdisyukur.presentation.common.ErrorState
import com.example.takehomechallenge.muktiabdisyukur.presentation.common.LoadingState
import com.example.takehomechallenge.muktiabdisyukur.presentation.home.comps.CharacterList
import com.example.takehomechallenge.muktiabdisyukur.presentation.home.comps.SearchSection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeScreenViewModel,
    onFavoriteClick: () -> Unit,
    onCharacterClick: (Character) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var searchQuery by remember { mutableStateOf("") }

    val listState = rememberLazyListState()

    // Detect when user scrolls to bottom for pagination
    LaunchedEffect(listState) {
        snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
            .collect { lastVisibleIndex ->
                if (lastVisibleIndex != null &&
                    lastVisibleIndex >= uiState.characters.size - 3
                ) {
                    viewModel.loadCharacters()
                }
            }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Characters",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        },
        containerColor = AppTheme.backgroundColor,
        modifier = modifier
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Search Bar Section
            SearchSection(
                searchQuery = searchQuery,
                onSearchQueryChange = { searchQuery = it },
                onFavoriteClick = onFavoriteClick
            )

            // Content Section
            when {
                // Initial loading (first load)
                uiState.isLoading && uiState.characters.isEmpty() -> {
                    LoadingState()
                }

                // Error & no data at all
                uiState.error != null && uiState.characters.isEmpty() -> {
                    ErrorState(
                        message = uiState.error ?: "Something went wrong",
                        onRetry = { viewModel.loadCharacters() }
                    )
                }

                // Empty state (success but no result)
                uiState.characters.isEmpty() -> {
                    EmptyState(
                        message = "No characters found",
                        description = "Try adjusting your search query"
                    )
                }

                // Success (with or without loading more)
                else -> {
                    CharacterList(
                        characters = uiState.characters,
                        isLoadingMore = uiState.isLoading,
                        listState = listState,
                        onCharacterClick = onCharacterClick
                    )
                }
            }
        }
    }
}
