package com.example.takehomechallenge.muktiabdisyukur.presentation.favorite

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteScreen(
    viewModel: FavoriteViewModel,
    onBackClick: () -> Unit,
    onCharacterClick: (Character) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Load favorites saat screen pertama kali dibuka
    LaunchedEffect(Unit) {
        viewModel.loadFavorites()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Favorites",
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
                // Loading State
                uiState.isLoading -> {
                    LoadingState(useShimmer = true)
                }

                // Error State
                uiState.error != null -> {
                    ErrorState(
                        message = uiState.error ?: "Something went wrong",
                        onRetry = { viewModel.loadFavorites() }
                    )
                }

                // Empty State (no favorites yet)
                uiState.favorites.isEmpty() -> {
                    EmptyState(
                        message = "No favorites yet",
                        description = "Add characters to your favorites to see them here"
                    )
                }

                // Success State with Favorites
                else -> {
                    FavoriteContent(
                        favorites = uiState.favorites,
                        onCharacterClick = onCharacterClick
                    )
                }
            }
        }
    }
}

// ============= Favorite Content Component =============
@Composable
private fun FavoriteContent(
    favorites: List<Character>,
    onCharacterClick: (Character) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header with count
        item {
            FavoriteHeader(count = favorites.size)
        }

        // Favorite Character Cards
        items(
            items = favorites,
            key = { it.id }
        ) { character ->
            CharacterCard(
                imageUrl = character.image,
                name = character.name,
                species = character.species,
                gender = character.gender,
                status = character.status,
                onClick = { onCharacterClick(character) }
            )
        }
    }
}

// ============= Favorite Header Component =============
@Composable
private fun FavoriteHeader(count: Int) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = "My Favorites",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF111827)
        )
        Text(
            text = "$count ${if (count == 1) "character" else "characters"} saved",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF6B7280)
        )
    }
}