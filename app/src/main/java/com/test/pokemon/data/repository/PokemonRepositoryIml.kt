package com.test.pokemon.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.test.pokemon.data.local.dao.PokemonDao
import com.test.pokemon.data.mapper.toPokemon
import com.test.pokemon.data.mapper.toPokemonEntity
import com.test.pokemon.data.remote.api.PokeApi
import com.test.pokemon.data.remote.sourse.PokemonPagingSource
import com.test.pokemon.domain.model.Pokemon
import com.test.pokemon.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PokemonRepositoryImpl @Inject constructor(
    private val api: PokeApi,
    private val dao: PokemonDao
) : PokemonRepository {

    override fun getPokemons(query: String): Flow<PagingData<Pokemon>> {
        return Pager(
            config = PagingConfig(
                pageSize = PAGE_SIZE,
                enablePlaceholders = false,
                initialLoadSize = PAGE_SIZE * 2
            ),
            pagingSourceFactory = {
                PokemonPagingSource(api, dao, query) // Используем наш PagingSource
            }
        ).flow.map { pagingData ->
            pagingData.map { it.toPokemon() }
        }
    }

    override suspend fun searchPokemons(query: String): List<Pokemon> {
        return dao.searchPokemons(query).map { it.toPokemon() }
    }

    override suspend fun refreshPokemons() {
        // Clear old cache (older than 1 day)
        dao.clearOldCache(System.currentTimeMillis() - 24 * 60 * 60 * 1000)

        // Load first page to trigger remote refresh
        val pokemonList = api.getPokemonList(offset = 0, limit = PAGE_SIZE)
        val pokemonEntities = pokemonList.results.map { it.toPokemonEntity() }
        //dao.insertPokemons(pokemonEntities)
    }

    companion object {
        private const val PAGE_SIZE = 20
    }
}