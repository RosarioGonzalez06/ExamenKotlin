package com.turingalan.examen.di


import com.turingalan.examen.data.repository.BookInMemoryRepository
import com.turingalan.examen.data.repository.BookRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {
    // TODO Inyectar dependecias necesarias en la aplicación
    @Binds
    @Singleton
    abstract fun bindPokemonRepository(repository: BookInMemoryRepository): BookRepository

}