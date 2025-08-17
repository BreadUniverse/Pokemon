package com.test.pokemon.data.repository

import com.test.pokemon.data.local.dao.PokemonTypeDao
import com.test.pokemon.data.local.entity.PokemonTypeEntity
import com.test.pokemon.domain.repository.PokemonTypeRepository
import javax.inject.Inject

class PokemonTypeRepositoryImpl @Inject constructor(
    private val dao: PokemonTypeDao
) : PokemonTypeRepository {
    override suspend fun getPokemonTypes(): List<String> {
        return listOf(
            "normal", "fire", "water", "electric", "grass", "ice",
            "fighting", "poison", "ground", "flying", "psychic",
            "bug", "rock", "ghost", "dragon", "dark", "steel", "fairy"
        )
    }

    override suspend fun saveSelectedTypes(types: Set<String>) {
        val allTypes = getPokemonTypes().map { type ->
            PokemonTypeEntity(type, type in types)
        }
        dao.clearTypes()
        dao.insertTypes(allTypes)
    }

    override suspend fun getSelectedTypes(): Set<String> {
        return dao.getSelectedTypeEntities().map { it.type }.toSet()
    }
}