package com.test.pokemon.data.mapper

import com.test.pokemon.data.local.entity.PokemonEntity
import com.test.pokemon.data.remote.dto.PokemonDto
import com.test.pokemon.domain.model.Pokemon

fun PokemonDto.toPokemonEntity(): PokemonEntity {
    return PokemonEntity(
        id = getId(),
        name = name,
        imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/${getId()}.png"
    )
}

fun PokemonEntity.toPokemon(): Pokemon {
    return Pokemon(
        id = id,
        name = name,
        imageUrl = imageUrl
    )
}