package com.test.pokemon.presentation.screens.filter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.pokemon.domain.usecase.GetPokemonTypesUseCase
import com.test.pokemon.domain.usecase.SavePokemonFiltersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FilterViewModel @Inject constructor(
    private val getPokemonTypesUseCase: GetPokemonTypesUseCase,
    private val savePokemonFiltersUseCase: SavePokemonFiltersUseCase
) : ViewModel() {

    private val _pokemonTypes = MutableStateFlow<List<String>>(emptyList())
    val pokemonTypes = _pokemonTypes.asStateFlow()

    private val _selectedTypes = MutableStateFlow<Set<String>>(emptySet())
    val selectedTypes = _selectedTypes.asStateFlow()

    init {
        loadPokemonTypes()
    }

    private fun loadPokemonTypes() {
        viewModelScope.launch {
            _pokemonTypes.value = getPokemonTypesUseCase()
        }
    }

    fun onTypeSelected(type: String, selected: Boolean) {
        _selectedTypes.value = if (selected) {
            selectedTypes.value + type
        } else {
            selectedTypes.value - type
        }
    }

    fun applyFilters() {
        viewModelScope.launch {
            savePokemonFiltersUseCase(selectedTypes.value)
        }
    }
}