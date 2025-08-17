package com.test.pokemon.domain.usecase

import com.test.pokemon.domain.repository.PokemonTypeRepository
import javax.inject.Inject

class GetSelectedPokemonTypesUseCase @Inject constructor(
    private val repository: PokemonTypeRepository
) {
    suspend operator fun invoke(): Set<String> {
        return repository.getSelectedTypes()
    }
}