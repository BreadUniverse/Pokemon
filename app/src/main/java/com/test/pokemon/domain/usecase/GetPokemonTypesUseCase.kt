package com.test.pokemon.domain.usecase

import com.test.pokemon.domain.repository.PokemonTypeRepository
import javax.inject.Inject

class GetPokemonTypesUseCase @Inject constructor(
    private val repository: PokemonTypeRepository
) {
    suspend operator fun invoke(): List<String> {
        return repository.getPokemonTypes()
    }
}