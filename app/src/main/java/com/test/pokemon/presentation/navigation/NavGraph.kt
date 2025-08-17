package com.test.pokemon.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.test.pokemon.presentation.screens.filter.FilterScreen
import com.test.pokemon.presentation.screens.pokemon_list.PokemonListScreen
import androidx.compose.ui.Modifier

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.PokemonList.route,
        modifier = modifier
    ) {
        composable(route = Screen.PokemonList.route) {
            PokemonListScreen(navController)
        }
        composable(route = Screen.Filter.route) {
            FilterScreen(navController)
        }
    }
}

sealed class Screen(val route: String) {
    object PokemonList : Screen("pokemon_list")
    object Filter : Screen("filter")
}