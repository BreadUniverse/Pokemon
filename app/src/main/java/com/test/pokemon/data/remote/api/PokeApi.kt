package com.test.pokemon.data.remote.api

import com.test.pokemon.data.remote.dto.PokemonListResponse
import retrofit2.http.Query
import retrofit2.http.GET

interface PokeApi {
    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("offset") offset: Int,
        @Query("limit") limit: Int
    ): PokemonListResponse
}