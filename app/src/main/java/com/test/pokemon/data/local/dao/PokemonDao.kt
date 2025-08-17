package com.test.pokemon.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.test.pokemon.data.local.entity.PokemonEntity


@Dao
interface PokemonDao {
    @Query("SELECT * FROM pokemons WHERE :query = '' OR name LIKE '%' || :query || '%'")
    fun getPokemons(query: String = ""): PagingSource<Int, PokemonEntity>

    @Query("SELECT * FROM pokemons WHERE name LIKE '%' || :query || '%'")
    suspend fun searchPokemons(query: String): List<PokemonEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPokemons(pokemons: List<PokemonEntity>)

    @Query("DELETE FROM pokemons WHERE timestamp < :timestamp")
    suspend fun clearOldCache(timestamp: Long)
}