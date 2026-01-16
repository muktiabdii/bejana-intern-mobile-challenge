package com.example.takehomechallenge.muktiabdisyukur.presentation.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.presentation.detail.comps.DetailContent
import com.example.takehomechallenge.muktiabdisyukur.presentation.common.ErrorState
import com.example.takehomechallenge.muktiabdisyukur.presentation.common.LoadingState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailCharacterScreen(
    characterId: Int,
    viewModel: DetailCharacterViewModel,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val character = uiState.character

    // Load character when screen opens
    LaunchedEffect(characterId) {
        viewModel.loadCharacter(characterId)
        viewModel.checkIsFavorite(characterId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (character != null) "Character Detail" else "",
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
        when {
            uiState.isLoading -> {
                LoadingState(useShimmer = false)
            }

            uiState.error != null -> {
                ErrorState(
                    message = uiState.error ?: "Something went wrong",
                    onRetry = { viewModel.loadCharacter(characterId) }
                )
            }

            character != null -> {
                DetailContent(
                    character = character,
                    isFavorite = uiState.isFavorite,
                    onFavoriteClick = {
                        if (uiState.isFavorite) {
                            viewModel.removeFavorite(character.id)
                        } else {
                            viewModel.addFavorite(character)
                        }
                    },
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
    }
}