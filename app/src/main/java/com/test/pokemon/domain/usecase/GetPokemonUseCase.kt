package com.test.pokemon.domain.usecase

import androidx.paging.PagingData
import androidx.paging.filter
import com.test.pokemon.domain.model.Pokemon
import com.test.pokemon.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetPokemonsUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    operator fun invoke(
        query: String = "",
        types: Set<String> = emptySet()
    ): Flow<PagingData<Pokemon>> {
        return repository.getPokemons(query)
            .map { pagingData ->
                if (types.isEmpty()) {
                    pagingData
                } else {
                    pagingData.filter { pokemon ->
                        // Логика фильтрации по типам
                        true
                    }
                }
            }
    }
}