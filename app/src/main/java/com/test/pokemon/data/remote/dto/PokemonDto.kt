package com.test.pokemon.data.remote.dto

data class PokemonDto(
    val name: String,
    val url: String
) {
    fun getId(): Int {
        val parts = url.split("/")
        return parts[parts.size - 2].toInt()
    }
}

data class PokemonListResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<PokemonDto>
)