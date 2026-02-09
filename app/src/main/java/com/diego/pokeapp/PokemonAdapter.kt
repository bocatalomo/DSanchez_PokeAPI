package com.diego.pokeapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.diego.pokeapp.databinding.ItemPokemonBinding
import com.squareup.picasso.Picasso

/**
 * PokemonAdapter - Adapter para el RecyclerView que muestra la lista de Pokémon
 * Yo: Este adapter se encarga de tomar la lista de Pokémon y mostrarla en cada ítem del RecyclerView
 */
class PokemonAdapter(private var pokemonList: List<PokemonDetail>) :
    RecyclerView.Adapter<PokemonAdapter.PokemonViewHolder>() {

    /**
     * PokemonViewHolder - ViewHolder que contiene la referencia a las vistas de cada ítem
     * Yo: Este ViewHolder guarda el binding del item_pokemon.xml para poder acceder a sus vistas
     */
    // El ViewHolder que guarda la referencia a la vista del ítem
    class PokemonViewHolder(val binding: ItemPokemonBinding) : RecyclerView.ViewHolder(binding.root)

    /**
     * onCreateViewHolder - Se llama cuando se necesita crear un nuevo ViewHolder
     * Yo: Aquí inflo el layout XML del ítem y lo paso al ViewHolder
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PokemonViewHolder {
        // Inflamos el layout item_pokemon.xml
        // Yo: Uso el LayoutInflater para convertir el XML en vistas reales
        val binding = ItemPokemonBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        // Yo: Retorno un nuevo ViewHolder con el binding inflado
        return PokemonViewHolder(binding)
    }

    /**
     * onBindViewHolder - Se llama para mostrar los datos en una posición específica
     * Yo: Aquí configuro cada ítem del RecyclerView con los datos del Pokémon correspondiente
     */
    override fun onBindViewHolder(holder: PokemonViewHolder, position: Int) {
        // Yo: Obtengo el Pokémon en la posición actual de la lista
        val pokemon = pokemonList[position]

        // 1. Nombre
        // Yo: Asigno el nombre del Pokémon al TextView correspondiente
        holder.binding.tvPokemonName.text = pokemon.name

        // 2. ID
        // Yo: Asigno el ID del Pokémon al TextView, formateado como string
        holder.binding.tvPokemonId.text = "ID: ${pokemon.id}"

        // 3. LISTA DE TIPOS (El requisito del array)
        // Yo: Convierto la lista de tipos a un string separado por comas (ej: "fire, flying")
        val tipos = pokemon.typeList.joinToString(", ") { it.typeInfo.typeName }
        holder.binding.tvPokemonTypes.text = "Tipos: $tipos"

        // 4. IMAGEN con Picasso
        // Yo: Uso Picasso para cargar la imagen desde la URL y mostrarla en el ImageView
        Picasso.get().load(pokemon.images.photo).into(holder.binding.ivPokemonImage)
    }

    /**
     * getItemCount - Retorna el número de elementos en la lista
     * Yo: RecyclerView necesita saber cuántos ítems tiene que mostrar
     */
    override fun getItemCount(): Int = pokemonList.size

    /**
     * updateData - Método público para actualizar la lista de datos
     * Yo: Desde MainActivity llamo a este método para refreshar la lista cuando hay nuevos resultados
     */
    // Método para actualizar la lista desde el Activity
    fun updateData(newList: List<PokemonDetail>) {
        // Yo: Reemplazo la lista antigua por la nueva
        this.pokemonList = newList
        // Yo: Notifico al RecyclerView que los datos cambiaron para que se redibuje
        notifyDataSetChanged()
    }
}
