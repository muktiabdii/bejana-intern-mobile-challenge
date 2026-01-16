package com.example.takehomechallenge.muktiabdisyukur

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.takehomechallenge.muktiabdisyukur.data.remote.api.RickMortyApiService
import com.example.takehomechallenge.muktiabdisyukur.data.remote.network.RetrofitClient
import com.example.takehomechallenge.muktiabdisyukur.data.repository.CharacterRepositoryImpl
import com.example.takehomechallenge.muktiabdisyukur.di.ViewModelFactory
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.GetCharactersUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.GetDetailCharacterUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.SearchCharactersUseCase
import com.example.takehomechallenge.muktiabdisyukur.presentation.detail.DetailCharacterScreen
import com.example.takehomechallenge.muktiabdisyukur.presentation.detail.DetailCharacterViewModel
import com.example.takehomechallenge.muktiabdisyukur.presentation.home.HomeScreen
import com.example.takehomechallenge.muktiabdisyukur.presentation.home.HomeScreenViewModel
import com.example.takehomechallenge.muktiabdisyukur.presentation.search.SearchScreen
import com.example.takehomechallenge.muktiabdisyukur.presentation.search.SearchViewModel
import com.example.takehomechallenge.muktiabdisyukur.ui.theme.TakeHomeChallengeTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val apiService = RetrofitClient.retrofit.create(RickMortyApiService::class.java)
        val characterRepo = CharacterRepositoryImpl(apiService)

        val getCharactersUseCase = GetCharactersUseCase(characterRepo)
        val getDetailCharacterUseCase = GetDetailCharacterUseCase(characterRepo)
        val searchCharactersUseCase = SearchCharactersUseCase(characterRepo)

        val viewModelFactory = ViewModelFactory(
            getCharactersUseCase,
            getDetailCharacterUseCase,
            searchCharactersUseCase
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
                            onFavoriteClick = {  },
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
                            onBackClick = { navController.popBackStack() },
                            onFavoriteClick = { }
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
                }
            }
        }
    }
}
