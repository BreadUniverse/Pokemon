package com.test.pokemon.presentation.screens.pokemon_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.test.pokemon.domain.usecase.GetPokemonsUseCase
import com.test.pokemon.domain.usecase.RefreshPokemonsUseCase
import com.test.pokemon.domain.usecase.SearchPokemonsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(
    private val getPokemonsUseCase: GetPokemonsUseCase,
    private val searchPokemonsUseCase: SearchPokemonsUseCase,
    private val refreshPokemonsUseCase: RefreshPokemonsUseCase
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val pokemonList = _searchQuery.flatMapLatest { query ->
        getPokemonsUseCase(query).cachedIn(viewModelScope)
    }

    fun onSearch(query: String) {
        _searchQuery.value = query
    }

    fun refresh() {
        viewModelScope.launch {
            refreshPokemonsUseCase()
        }
    }
}