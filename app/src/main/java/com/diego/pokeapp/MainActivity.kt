package com.diego.pokeapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import com.diego.pokeapp.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 *Aquí controlo toda la lógica de la app, desde mostrar la lista de Pokémon hasta buscar por nombre o tipo
 */
class MainActivity : AppCompatActivity() {

    // Yo: Declaro estas variables como lateinit porque las inicializaré después en onCreate
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: PokemonAdapter

    // Yo: Uso mutableListOf porque esta lista irá cambiando según las búsquedas del usuario
    private val pokemonList = mutableListOf<PokemonDetail>()

    /**
     * onCreate - Método que se ejecuta cuando la activity se crea
     * Yo: Aquí inflo el layout, configuro el RecyclerView y la barra de búsqueda
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 1. Inflamos el viewBinding (Página 15 del PDF)
        // Yo: Uso viewBinding para acceder a las vistas del XML de forma segura y tipada
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Yo: Llamo a los métodos de inicialización que creé más abajo
        initRecyclerView()
        initSearchBar()
    }

    /**
     * initRecyclerView - Configuro el RecyclerView para mostrar la lista de Pokémon
     * Yo: Esto crea el adapter y lo conecta con el RecyclerView del layout
     */
    private fun initRecyclerView() {
        // Yo: Creo una instancia del adapter pasándole la lista vacía inicialmente
        adapter = PokemonAdapter(pokemonList)
        // Yo: Configuro el layout manager para que muestre los ítems en una lista vertical
        binding.rvPokemonList.layoutManager = LinearLayoutManager(this)
        // Yo: Asigno el adapter al RecyclerView para que pueda mostrar los datos
        binding.rvPokemonList.adapter = adapter
    }

    // Configuración de la barra de búsqueda (Página 55 del PDF)
    // Yo: Aquí configuro qué pasa cuando el usuario escribe y envía una búsqueda
    private fun initSearchBar() {
        // Yo: Uso un listener匿名 (anonymous class) para manejar los eventos de la SearchView
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            // Yo: Este método se llama cuando el usuario pulsa el botón de buscar/enviar
            override fun onQueryTextSubmit(query: String?): Boolean {
                // Yo: Verifico que la query no esté vacía antes de buscar
                if (!query.isNullOrEmpty()) {
                    buscarPokemon(query.lowercase()) // PokeAPI requiere minúsculas
                }
                // Yo: Retorno true para indicar que ya procesé el evento
                return true
            }
            // Yo: Este método se llama mientras el usuario escribe, pero no lo uso (retorno false)
            override fun onQueryTextChange(newText: String?): Boolean = false
        })
    }

    // Configuración de Retrofit (Páginas 24-27 del PDF)
    // Yo: Este método crea y configura la instancia de Retrofit para hacer llamadas a la API
    private fun getRetrofit(): Retrofit {
        return Retrofit.Builder()
            // Yo: Defino la URL base de la PokeAPI
            .baseUrl("https://pokeapi.co/api/v2/")
            // Yo: Añado el converter de Gson para convertir JSON a objetos Kotlin automáticamente
            .addConverterFactory(GsonConverterFactory.create())
            // Yo: Construyo y retorno la instancia de Retrofit lista para usar
            .build()
    }

    // Lógica de la API con Corrutinas (Páginas 48-50 del PDF)
    // Yo: Este método busca Pokémon, primero por tipo y si no encuentra, por nombre individual
    private fun buscarPokemon(query: String) {
        // Yo: Preparo el texto de búsqueda: lo paso a minúsculas yquito espacios al inicio/final
        val textoBusqueda = query.lowercase().trim()

        // Yo: Uso CoroutineScope con Dispatchers.IO para hacer la llamada en un hilo separado (no bloquea la UI)
        CoroutineScope(Dispatchers.IO).launch {
            // Yo: Creo el servicio de Retrofit para hacer las llamadas a la API
            val service = getRetrofit().create(PokeApiService::class.java)
            // Yo: Inicializo una lista temporal para guardar los resultados que encuentre
            val resultados = mutableListOf<PokemonDetail>() // Lista temporal para guardar lo que hallemos

            // 1. Intentamos buscar como TIPO (ej: fire)
            // Yo: Primero intento buscar si el texto es un tipo de Pokémon (fire, water, grass, etc.)
            val respuestaTipo = service.getPokemonByType(textoBusqueda)

            // Yo: Si la respuesta fue exitosa y tiene datos, proceso la lista de Pokémon de ese tipo
            if (respuestaTipo.isSuccessful && respuestaTipo.body() != null) {
                // Si funciona, pedimos los detalles de los primeros 10 para tener sus fotos
                // Yo: De la lista de Pokémon del tipo, tomo los primeros 10 y por cada uno busco sus detalles
                respuestaTipo.body()!!.pokemonList.take(10).forEach { item ->
                    // Yo: Llamo a la API para obtener los detalles completos (incluida la foto) de cada Pokémon
                    val detalle = service.getPokemon(item.pokemonSummary.name).body()
                    // Yo: Si el detalle no es nulo, lo añado a la lista de resultados
                    if (detalle != null) resultados.add(detalle)
                }
            } else {
                // 2. Si no era un tipo, intentamos buscarlo como NOMBRE individual
                // Yo: Si no encontró el tipo, intento buscar un Pokémon por su nombre exacto
                val respuestaNombre = service.getPokemon(textoBusqueda)
                if (respuestaNombre.isSuccessful && respuestaNombre.body() != null) {
                    // Yo: Si lo encuentro, lo añado directamente a los resultados
                    resultados.add(respuestaNombre.body()!!)
                }
            }

            // 3. Una sola actualización de la pantalla al final
            // Yo: Como las corrutinas corren en otro hilo, necesito volver al hilo principal (UI) para actualizar la vista
            runOnUiThread {
                // Yo: Verifico si encontramos algo para mostrar
                if (resultados.isNotEmpty()) {
                    // Yo: Actualizo el adapter con los nuevos datos encontrados
                    adapter.updateData(resultados)
                } else {
                    // Yo: Si no encontré nada, muestro un toast informando al usuario
                    Toast.makeText(this@MainActivity, "No se encontró nada", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
