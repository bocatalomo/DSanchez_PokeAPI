package com.diego.pokeapp

import com.google.gson.annotations.SerializedName


/**
 * PokemonDetail - Data class que representa los datos completos de un Pokémon
 * Yo: Este es el modelo principal que uso para almacenar la información de cada Pokémon que viene de la API
 */
data class PokemonDetail(
    // Yo: El nombre del Pokémon, serializado desde JSON con la clave "name"
    @SerializedName("name") val name: String,
    // Yo: El ID del Pokémon en la Pokédex, serializado desde "id"
    @SerializedName("id") val id: Int,
    // Yo: Las imágenes del Pokémon, serializado desde "sprites"
    @SerializedName("sprites") val images: Sprites,
    // Yo: La lista de tipos del Pokémon (un Pokémon puede tener 1 o 2 tipos), viene de "types"
    @SerializedName("types") val typeList: List<TypeSlot> // ESTA ES LA LISTA REQUERIDA
)

/**
 * Sprites - Data class para las imágenes del Pokémon
 * Yo: Guardo aquí la URL de la imagen principal del Pokémon (front_default)
 */
data class Sprites(
    // Yo: La imagen frontal por defecto del Pokémon
    @SerializedName("front_default") val photo: String
)

/**
 * TypeSlot - Data class que representa un slot de tipo en la lista de tipos
 * Yo: La API devuelve los tipos anidados dentro de "type", por eso necesito esta clase intermedia
 */
data class TypeSlot(
    // Yo: Aquí guardo la información del tipo (nombre, url, etc.)
    @SerializedName("type") val typeInfo: TypeInfo
)

/**
 * TypeInfo - Data class con la información específica del tipo
 * Yo: Contiene el nombre del tipo (fire, water, grass, etc.)
 */
data class TypeInfo(
    // Yo: El nombre del tipo, serializado desde "name"
    @SerializedName("name") val typeName: String
)

/**
 * TypeResponse - Respuesta cuando buscamos un tipo (ej: fire)
 * Yo: Esta clase modela la respuesta de la API cuando solicitamos /type/{typeName}
 */
data class TypeResponse(
    // Yo: La lista de todos los Pokémon que pertenecen a ese tipo
    @SerializedName("pokemon") val pokemonList: List<TypePokemonEntry>
)

/**
 * TypePokemonEntry - Cada entrada de la lista de ese tipo
 * Yo: Cada elemento de la lista contiene información resumida del Pokémon
 */
data class TypePokemonEntry(
    // Yo: El resumen del Pokémon que incluye su nombre y otros datos básicos
    @SerializedName("pokemon") val pokemonSummary: PokemonSummary
)

/**
 * PokemonSummary - Contiene el nombre del Pokémon para luego buscar su foto
 * Yo: Uso esta clase resumida para mostrar los Pokémon en la lista de un tipo, sin necesidad de pedir todos los detalles de inmediato
 */
data class PokemonSummary(
    // Yo: Solo necesito el nombre para después hacer la llamada individual por cada Pokémon
    @SerializedName("name") val name: String
)
