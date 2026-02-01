package com.example.myreciclerview

import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import com.example.myreciclerview.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    // Variable pel ViewBinding, per accedir als elements del layout activity_detail.xml fàcilment.
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicialitzo el binding unflant el layout.
        binding = ActivityDetailBinding.inflate(layoutInflater)

        // Mostro la vista arrel del binding en pantalla.
        setContentView(binding.root)

        // Crido la meva funció per inicialitzar la vista i recuperar les dades.
        // (Nota: El nom és initRecyclerView perquè l'he copiat de MainActivity, però aquí realment inicialitza els Detalls)
        initRecyclerView()
    }

    fun initRecyclerView() {

        // Assigno una acció al botó "Tornar".
        // Quan el cliqui, tanco aquesta activitat per tornar a l'anterior.
        binding.btnBack.setOnClickListener {
            finish()
        }

        // Recupero l'objecte OnePiece que m'han passat des de l'activitat anterior.
        val onePiece = intent.getParcelableExtra<OnePiece>("ONE_PIECE")

        // Si he recuperat correctament l'objecte (no és null), omplo els camps de la pantalla.
        if (onePiece != null) {
            // Assigno el nom del personatge al TextView corresponent.
            binding.tvDetailName.text = onePiece.nom

            // Assigno la banda.
            binding.tvDetailBanda.text = onePiece.banda

             // Assigno la fruita del diable.
            binding.tvDetailAkuma.text = onePiece.akumaNomi

            // Utilitzo Glide per carregar la imatge des de la URL i posar-la a l'ImageView.
            Glide.with(this).load(onePiece.photo).into(binding.ivDetailPhoto)
        }
    }
}
