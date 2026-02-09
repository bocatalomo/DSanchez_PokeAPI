package com.diego.pokeapp

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * PokeApiService - Interfaz que define los endpoints de la PokeAPI
 * Yo: Aquí declaro los métodos que Retrofit usará para hacer las llamadas HTTP a la API
 */
interface PokeApiService {
    /**
     * getPokemon - Obtiene los detalles de un Pokémon específico por su nombre
     * Yo: Este endpoint sirve para buscar un Pokémon individual por nombre (ej: pikachu, charmander)
     */
    @GET("pokemon/{name}")
    // Yo: Uso @Path para insertar el nombre del Pokémon en la URL
    // suspend indica que es una función suspendible para usar con corrutinas
    // Response<PokemonDetail> envuelve la respuesta y me permite verificar si fue exitosa
    suspend fun getPokemon(@Path("name") pokemonName: String): Response<PokemonDetail>

    // NUEVO: Buscar todos los pokemons de un tipo (ej: type/fire)
    // Yo: Este endpoint devuelve todos los Pokémon que pertenecen a un tipo específico
    @GET("type/{typeName}")
    // Recibe el nombre del tipo y devuelve una lista de Pokémon de ese tipo
    suspend fun getPokemonByType(@Path("typeName") typeName: String): Response<TypeResponse>
}

