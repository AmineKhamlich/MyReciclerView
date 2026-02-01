package com.example.myreciclerview.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myreciclerview.OnePiece
import com.example.myreciclerview.databinding.ItemOnepieceBinding


// El ViewHolder s'encarrega de guardar les referències als elements de la vista d'un ítem individual (foto, textos, etc.)
// Això fa que el RecyclerView sigui eficient, ja que no ha de buscar els elements (findViewById) constantment.
class OnePieceViewHolder(view: View) :RecyclerView.ViewHolder(view){

    // Utilitzo ViewBinding per accedir als elements del layout 'item_onepiece.xml'.
    val binding = ItemOnepieceBinding.bind(view)

    // Aquesta funció 'render' la crido des de l'Adapter per pintar les dades d'un personatge concret.
    // També rep la funció lambda 'onClickListener' que executaré si l'usuari clica aquest ítem.
    fun render(onePieceModel: OnePiece, onClickListener:(OnePiece)->Unit)
    {
        // Assigno el nom del personatge al TextView.
        binding.tvNom.text = onePieceModel.nom
        // Assigno el nom de la banda.
        binding.tvBanda.text = onePieceModel.banda
        // Assigno la seva Akuma no Mi.
        binding.tvAkumaNoMi.text = onePieceModel.akumaNomi

        // Utilitzo la llibreria Glide per carregar la imatge des d'una URL d'internet.
        // Això es fa de manera asíncrona perquè l'app no es congeli mentre descarrega la foto.
        Glide.with(binding.ivOnePiece).load(onePieceModel.photo).into(binding.ivOnePiece)

        // Configuro el listener de clic a tot l'element (itemView fa referència a tota la fila).
        // Quan es cliqui, executo la funció 'onClickListener' passant-li el personatge actual.
        itemView.setOnClickListener{ onClickListener(onePieceModel) }
    }
}