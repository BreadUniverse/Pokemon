package com.test.pokemon.domain.usecase

import com.test.pokemon.domain.repository.PokemonRepository
import javax.inject.Inject

class RefreshPokemonsUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    suspend operator fun invoke() {
        repository.refreshPokemons()
    }
}