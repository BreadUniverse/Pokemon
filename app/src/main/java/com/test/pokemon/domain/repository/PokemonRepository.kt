package com.test.pokemon.domain.repository

import androidx.paging.PagingData
import com.test.pokemon.domain.model.Pokemon
import kotlinx.coroutines.flow.Flow

interface PokemonRepository {
    fun getPokemons(query: String = ""): Flow<PagingData<Pokemon>>
    suspend fun searchPokemons(query: String): List<Pokemon>
    suspend fun refreshPokemons()
}