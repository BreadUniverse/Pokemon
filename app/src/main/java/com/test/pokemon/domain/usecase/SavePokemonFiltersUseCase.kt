package com.test.pokemon.domain.usecase

import com.test.pokemon.domain.repository.PokemonTypeRepository
import javax.inject.Inject

class SavePokemonFiltersUseCase @Inject constructor(
    private val repository: PokemonTypeRepository
) {
    suspend operator fun invoke(types: Set<String>) {
        repository.saveSelectedTypes(types)
    }
}