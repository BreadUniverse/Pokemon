package com.test.pokemon.presentation.screens.pokemon_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.test.pokemon.domain.usecase.GetPokemonsUseCase
import com.test.pokemon.domain.usecase.RefreshPokemonsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(
    private val getPokemonsUseCase: GetPokemonsUseCase,
    private val refreshPokemonsUseCase: RefreshPokemonsUseCase
) : ViewModel() {

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage = _errorMessage.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()

    val pokemonList = _searchQuery.flatMapLatest { query ->
        getPokemonsUseCase(query).cachedIn(viewModelScope)
    }

    fun onBackFromSearch() {
        _searchQuery.value = ""
    }

    fun onSearch(query: String) {
        _searchQuery.value = query
    }

    fun clearErrorMessage() {
        _errorMessage.value = null
    }

    fun refresh() {
        viewModelScope.launch {
            _isRefreshing.value = true
            try {
                refreshPokemonsUseCase()
                val currentQuery = _searchQuery.value
                _searchQuery.value = ""
                _searchQuery.value = currentQuery
            } catch (e: Exception) {
                if (_searchQuery.value.isEmpty()) {
                    _errorMessage.value = e.message ?: "Unknown error"
                }
            } finally {
                _isRefreshing.value = false
            }
        }
    }
}