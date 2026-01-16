package com.example.takehomechallenge.muktiabdisyukur.presentation.search

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.presentation.common.CharacterCard
import com.example.takehomechallenge.muktiabdisyukur.presentation.common.EmptyState
import com.example.takehomechallenge.muktiabdisyukur.presentation.common.ErrorState
import com.example.takehomechallenge.muktiabdisyukur.presentation.common.LoadingState
import com.example.takehomechallenge.muktiabdisyukur.presentation.search.comps.SearchResultContent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    query: String,
    viewModel: SearchViewModel,
    onBackClick: () -> Unit,
    onCharacterClick: (Character) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()

    // Trigger search saat pertama kali screen dibuka
    LaunchedEffect(query) {
        viewModel.onSearch(query)
    }

    // Detect pagination - scroll ke bottom
    LaunchedEffect(listState) {
        snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
            .collect { lastVisibleIndex ->
                if (lastVisibleIndex != null &&
                    lastVisibleIndex >= uiState.characters.size - 3 &&
                    !uiState.isLoading &&
                    !uiState.isEndReached
                ) {
                    viewModel.loadNextPage()
                }
            }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Search Results",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF6366F1),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        containerColor = Color(0xFFF8FAFC),
        modifier = modifier
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                // Initial loading (first load)
                uiState.isLoading && uiState.characters.isEmpty() -> {
                    LoadingState(useShimmer = true)
                }

                // Error & no data at all
                uiState.error != null && uiState.characters.isEmpty() -> {
                    ErrorState(
                        message = uiState.error ?: "Something went wrong",
                        onRetry = { viewModel.onSearch(query) }
                    )
                }

                // Empty state (success but no result)
                uiState.characters.isEmpty() -> {
                    EmptyState(
                        message = "No characters found",
                        description = "Try adjusting your search query"
                    )
                }

                // Success State with Results
                else -> {
                    SearchResultContent(
                        query = uiState.query,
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
