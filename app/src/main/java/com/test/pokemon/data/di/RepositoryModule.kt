package com.test.pokemon.data.di

import com.test.pokemon.data.repository.PokemonRepositoryImpl
import com.test.pokemon.data.repository.PokemonTypeRepositoryImpl
import com.test.pokemon.domain.repository.PokemonRepository
import com.test.pokemon.domain.repository.PokemonTypeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindPokemonRepository(
        repositoryImpl: PokemonRepositoryImpl
    ): PokemonRepository

    @Binds
    @Singleton
    abstract fun bindPokemonTypeRepository(
        repositoryImpl: PokemonTypeRepositoryImpl
    ): PokemonTypeRepository
}