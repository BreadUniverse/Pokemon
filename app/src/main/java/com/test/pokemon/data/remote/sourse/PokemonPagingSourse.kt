package com.test.pokemon.data.remote.sourse

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.test.pokemon.data.local.dao.PokemonDao
import com.test.pokemon.data.local.entity.PokemonEntity
import com.test.pokemon.data.mapper.toPokemonEntity
import com.test.pokemon.data.remote.api.PokeApi
import java.io.IOException

class PokemonPagingSource(
    private val api: PokeApi,
    private val dao: PokemonDao,
    private val query: String
) : PagingSource<Int, PokemonEntity>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, PokemonEntity> {
        return try {
            val page = params.key ?: 0
            val response = api.getPokemonList(offset = page * PAGE_SIZE, limit = PAGE_SIZE)
            val pokemonEntities = response.results.map { it.toPokemonEntity() }
            //dao.insertPokemons(pokemonEntities)

            val filteredEntities = if (query.isBlank()) {
                pokemonEntities
            } else {
                pokemonEntities.filter { it.name.contains(query, ignoreCase = true) }
            }

            LoadResult.Page(
                data = filteredEntities,
                prevKey = if (page == 0) null else page - 1,
                nextKey = if (response.next == null) null else page + 1
            )
        } catch (e: IOException) {
            try {
                val localData = if (query.isBlank()) {
                    dao.getPokemons(query).load(params)
                } else {
                    LoadResult.Page(
                        data = dao.searchPokemons(query),
                        prevKey = null,
                        nextKey = null
                    )
                }
                localData as? LoadResult.Page<Int, PokemonEntity> ?: LoadResult.Error(e)
            } catch (dbException: Exception) {
                LoadResult.Error(dbException)
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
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
