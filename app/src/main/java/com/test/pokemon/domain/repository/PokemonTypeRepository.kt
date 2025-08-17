package com.test.pokemon.domain.repository

interface PokemonTypeRepository {
    suspend fun getPokemonTypes(): List<String>
    suspend fun saveSelectedTypes(types: Set<String>)
    suspend fun getSelectedTypes(): Set<String>
}