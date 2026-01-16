package com.example.takehomechallenge.muktiabdisyukur

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.takehomechallenge.muktiabdisyukur.data.local.room.database.AppDatabase
import com.example.takehomechallenge.muktiabdisyukur.data.local.source.FavoriteLocalDataSource
import com.example.takehomechallenge.muktiabdisyukur.data.remote.api.RickMortyApiService
import com.example.takehomechallenge.muktiabdisyukur.data.remote.network.RetrofitClient
import com.example.takehomechallenge.muktiabdisyukur.data.repository.CharacterRepositoryImpl
import com.example.takehomechallenge.muktiabdisyukur.data.repository.FavoriteRepositoryImpl
import com.example.takehomechallenge.muktiabdisyukur.di.ViewModelFactory
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character.GetCharactersUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character.GetDetailCharacterUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character.SearchCharactersUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite.AddFavoriteUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite.GetFavoriteCharactersUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite.IsFavoriteUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite.RemoveFavoriteUseCase
import com.example.takehomechallenge.muktiabdisyukur.presentation.detail.DetailCharacterScreen
import com.example.takehomechallenge.muktiabdisyukur.presentation.detail.DetailCharacterViewModel
import com.example.takehomechallenge.muktiabdisyukur.presentation.favorite.FavoriteScreen
import com.example.takehomechallenge.muktiabdisyukur.presentation.favorite.FavoriteViewModel
import com.example.takehomechallenge.muktiabdisyukur.presentation.home.HomeScreen
import com.example.takehomechallenge.muktiabdisyukur.presentation.home.HomeScreenViewModel
import com.example.takehomechallenge.muktiabdisyukur.presentation.search.SearchScreen
import com.example.takehomechallenge.muktiabdisyukur.presentation.search.SearchViewModel
import com.example.takehomechallenge.muktiabdisyukur.ui.theme.TakeHomeChallengeTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ApiService declaration
        val apiService = RetrofitClient.retrofit.create(RickMortyApiService::class.java)

        // LocalDataSource declaration
        val db = AppDatabase.getDatabase(applicationContext)
        val favoriteDao = db.favoriteCharacterDao()
        val favoriteLocalDataSource = FavoriteLocalDataSource(favoriteDao)

        // Repository declaration
        val characterRepo = CharacterRepositoryImpl(apiService)
        val favoriteRepo = FavoriteRepositoryImpl(favoriteLocalDataSource)

        // UseCase declaration
        val getCharactersUseCase = GetCharactersUseCase(characterRepo)
        val getDetailCharacterUseCase = GetDetailCharacterUseCase(characterRepo)
        val searchCharactersUseCase = SearchCharactersUseCase(characterRepo)
        val getFavoriteCharactersUseCase = GetFavoriteCharactersUseCase(favoriteRepo)
        val addFavoriteUseCase = AddFavoriteUseCase(favoriteRepo)
        val removeFavoriteUseCase = RemoveFavoriteUseCase(favoriteRepo)
        val isFavoriteUseCase = IsFavoriteUseCase(favoriteRepo)

        // ViewModelFactory declaration
        val viewModelFactory = ViewModelFactory(
            getCharactersUseCase,
            getDetailCharacterUseCase,
            searchCharactersUseCase,
            getFavoriteCharactersUseCase,
            addFavoriteUseCase,
            removeFavoriteUseCase,
            isFavoriteUseCase
        )

        setContent {
            TakeHomeChallengeTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = NavDestination.HOME
                ) {

                    composable(NavDestination.HOME) {
                        val viewModel: HomeScreenViewModel = viewModel(factory = viewModelFactory)

                        HomeScreen(
                            viewModel = viewModel,
                            onFavoriteClick = { navController.navigate(NavDestination.FAVORITE) },
                            onCharacterClick = { character ->
                                navController.navigate(
                                    "${NavDestination.CHARACTER_DETAIL_ROUTE}/${character.id}"
                                )
                            },
                            onNavigateToSearch = { query ->
                                navController.navigate(
                                    "${NavDestination.SEARCH_ROUTE}/$query"
                                )
                            }
                        )
                    }

                    composable(
                        route = NavDestination.CHARACTER_DETAIL,
                        arguments = listOf(
                            navArgument(NavDestination.CHARACTER_ID_ARG) {
                                type = NavType.IntType
                            }
                        )
                    ) { backStackEntry ->

                        val viewModel: DetailCharacterViewModel = viewModel(factory = viewModelFactory)
                        val characterId =
                            backStackEntry.arguments?.getInt(NavDestination.CHARACTER_ID_ARG)
                                ?: return@composable

                        DetailCharacterScreen(
                            viewModel = viewModel,
                            characterId = characterId,
                            onBackClick = { navController.popBackStack() }
                        )
                    }

                    composable(
                        route = NavDestination.SEARCH,
                        arguments = listOf(
                            navArgument(NavDestination.SEARCH_QUERY_ARG) {
                                type = NavType.StringType
                            }
                        )
                    ) { backStackEntry ->

                        val viewModel : SearchViewModel = viewModel(factory = viewModelFactory)
                        val searchQuery =
                            backStackEntry.arguments?.getString(NavDestination.SEARCH_QUERY_ARG)
                                ?: return@composable

                        SearchScreen(
                            query = searchQuery,
                            viewModel = viewModel,
                            onBackClick = { navController.popBackStack() },
                            onCharacterClick = { character ->
                                navController.navigate(
                                    "${NavDestination.CHARACTER_DETAIL_ROUTE}/${character.id}"
                                )
                            }
                        )
                    }

                    composable(NavDestination.FAVORITE) {
                        val viewModel: FavoriteViewModel = viewModel(factory = viewModelFactory)

                        FavoriteScreen(
                            viewModel = viewModel,
                            onBackClick = { navController.popBackStack() },
                            onCharacterClick = { character ->
                                navController.navigate(
                                    "${NavDestination.CHARACTER_DETAIL_ROUTE}/${character.id}"
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
