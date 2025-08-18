package com.test.pokemon.data.remote.sourse

import android.content.Context
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.test.pokemon.data.local.dao.PokemonDao
import com.test.pokemon.data.local.entity.PokemonEntity
import com.test.pokemon.data.mapper.toPokemonEntity
import com.test.pokemon.data.remote.api.PokeApi
import com.test.pokemon.data.remote.utils.NetworkUtils

class PokemonPagingSource(
    private val api: PokeApi,
    private val dao: PokemonDao,
    private val query: String,
    private val context: Context
) : PagingSource<Int, PokemonEntity>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, PokemonEntity> {
        return try {

            if (NetworkUtils.isNetworkAvailable(context)) {
                val page = params.key ?: 0
                val response = api.getPokemonList(offset = page * PAGE_SIZE, limit = PAGE_SIZE)
                val pokemonEntities = response.results.map { it.toPokemonEntity() }

                dao.insertPokemons(pokemonEntities)

                LoadResult.Page(
                    data = filterEntities(pokemonEntities),
                    prevKey = if (page == 0) null else page - 1,
                    nextKey = if (response.next == null) null else page + 1
                )
            } else {
                loadFromDatabase(params)
            }
        } catch (e: Exception) {
            try {
                loadFromDatabase(params)
            } catch (dbException: Exception) {
                LoadResult.Error(dbException)
            }
        }
    }

    private suspend fun loadFromDatabase(params: LoadParams<Int>): LoadResult<Int, PokemonEntity> {
        return if (query.isBlank()) {
            dao.getPokemons(query).load(params)
        } else {
            val filtered = dao.searchPokemons(query)
            LoadResult.Page(
                data = filtered,
                prevKey = null,
                nextKey = null
            )
        }
    }

    private fun filterEntities(entities: List<PokemonEntity>): List<PokemonEntity> {
        return if (query.isBlank()) entities
        else entities.filter { it.name.contains(query, ignoreCase = true) }
    }

    override fun getRefreshKey(state: PagingState<Int, PokemonEntity>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    companion object {
        private const val PAGE_SIZE = 20
    }
}
