package com.test.pokemon.domain.usecase

import com.test.pokemon.domain.model.Pokemon
import com.test.pokemon.domain.repository.PokemonRepository
import javax.inject.Inject

class SearchPokemonsUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    suspend operator fun invoke(query: String): List<Pokemon> {
        return repository.searchPokemons(query)
    }
}