package com.test.pokemon.data.di

import android.app.Application
import android.content.Context
import com.test.pokemon.data.local.dao.PokemonDao
import com.test.pokemon.data.local.PokemonDatabase
import com.test.pokemon.data.local.dao.PokemonTypeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import com.test.pokemon.data.remote.api.PokeApi


@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideContext(application: Application): Context {
        return application.applicationContext
    }

    @Provides
    @Singleton
    fun providePokeApi(): PokeApi {
        return Retrofit.Builder()
            .baseUrl("https://pokeapi.co/api/v2/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokeApi::class.java)
    }

    @Provides
    @Singleton
    fun provideDatabase(context: Context): PokemonDatabase {
        return PokemonDatabase.getDatabase(context)
    }

    @Provides
    @Singleton
    fun providePokemonDao(database: PokemonDatabase): PokemonDao {
        return database.pokemonDao()
    }

    @Provides
    @Singleton
    fun providePokemonTypeDao(database: PokemonDatabase): PokemonTypeDao {
        return database.pokemonTypeDao()
    }
}
