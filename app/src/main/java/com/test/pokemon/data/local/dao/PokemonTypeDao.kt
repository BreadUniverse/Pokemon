package com.test.pokemon.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.test.pokemon.data.local.entity.PokemonTypeEntity


@Dao
interface PokemonTypeDao {
    @Query("SELECT * FROM pokemon_types WHERE isSelected = 1")
    suspend fun getSelectedTypeEntities(): List<PokemonTypeEntity>

    @Query("SELECT * FROM pokemon_types")
    suspend fun getAllTypeEntities(): List<PokemonTypeEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTypes(types: List<PokemonTypeEntity>)

    @Query("DELETE FROM pokemon_types")
    suspend fun clearTypes()
}