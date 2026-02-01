package com.example.myreciclerview

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myreciclerview.adapter.OnePieceAdapter
import com.example.myreciclerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Declaració de la variable binding per accedir als elements de la vista (layout).
    // Utilitzo lateinit perquè no la puc inicialitzar aquí mateix, sinó a l'onCreate.
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflar el layout utilitzant ViewBinding. Això converteix l'XML en objectes Kotlin que puc utilitzar.
        binding = ActivityMainBinding.inflate(layoutInflater)

        // Estableixo el contingut de la vista amb l'arrel del binding.
        setContentView(binding.root)

        // Crido a la meva funció per configurar el RecyclerView.
        initRecyclerView()
    }

    // Mètode encarregat d'inflar el RecyclerView amb els elements de la llista i el layout de cada ítem.
    // L'he creat jo per tenir el codi més organitzat.
    fun initRecyclerView()
    {
        // Defineixo com es disposaran els elements: en llista vertical (LinearLayoutManager).
        val managerLayout = LinearLayoutManager(this)
        
        // Aquestes línies de "decoration" les tinc comentades a propòsit.
        // Les guardo de recordatori per si en el futur vull afegir línies divisòries entre elements.
        // --------val decoration = DividerItemDecoration(this, managerLayout.orientation)
        
        // Assigno el LayoutManager al meu RecyclerView.
        binding.recyclerOnePiece.layoutManager = managerLayout
        
        // Configuro l'adaptador. Li passo la llista de personatges i una funció lambda
        // que s'executarà quan cliqui en un element (onItemSelected).
        binding.recyclerOnePiece.adapter =
            OnePieceAdapter(OnePieceProvider.onePieceList) { onePiece: OnePiece ->
                onItemSelected(
                    onePiece
                )
            }
        
        // Aquesta línia també forma part del recordatori per afegir la decoració si la necessito.
        // ---------------- binding.recyclerOnePiece.addItemDecoration(decoration)
    }

    // Creem la funció que s'executarà quan cliqui un element.
    // Rep l'objecte OnePiece seleccionat com a paràmetre.
    fun onItemSelected(onePiece: OnePiece) {

        // Creo un Intent per obrir la DetailActivity.
        // L'Intent és com un missatge al sistema dient "vull anar aquí".
        val intent = Intent(this, DetailActivity::class.java)
        
        // Afegeixo l'objecte OnePiece a l'Intent perquè la nova activitat sàpiga quin personatge mostrar.
        // Puc passar l'objecte sencer perquè he fet que la classe OnePiece sigui Parcelable.
        intent.putExtra("ONE_PIECE", onePiece)
        
        // Inicio la nova activitat.
        startActivity(intent)
    }
}