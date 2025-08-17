package com.test.pokemon.domain.usecase

import androidx.paging.PagingData
import com.test.pokemon.domain.model.Pokemon
import com.test.pokemon.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPokemonsUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    operator fun invoke(query: String = ""): Flow<PagingData<Pokemon>> {
        return repository.getPokemons(query)
    }
}