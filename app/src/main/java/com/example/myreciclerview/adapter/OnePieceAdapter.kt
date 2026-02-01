package com.example.myreciclerview.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myreciclerview.OnePiece
import  com.example.myreciclerview.R

// La classe Adapter és el pont entre les meves dades (la llista de OnePiece) i el RecyclerView.
// S'encarrega de crear les vistes per cada element i d'omplir-les amb informació.
// Rebo la llista de personatges i una funció 'onClickListener' que executaré quan algú cliqui un personatge.
class OnePieceAdapter(private val onePieceList:List<OnePiece>, private val onClickListener:(OnePiece)->Unit):RecyclerView.Adapter<OnePieceViewHolder>() {

    // Aquest mètode es crida quan el RecyclerView necessita crear un nou element visual (ViewHolder).
    // Això passa només unes quantes vegades (les suficients per omplir la pantalla i una mica més).
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnePieceViewHolder {
        // Creo un "inflador" de layouts a partir del context.
        val layoutInflater = LayoutInflater.from(parent.context)
        // Inflo el layout 'item_onepiece.xml' i el passo al meu OnePieceViewHolder.
        return OnePieceViewHolder(layoutInflater.inflate(R.layout.item_onepiece,parent,false))
    }

    // Aquest mètode es crida per cada posició de la llista que es mostra en pantalla.
    // Aquí és on connecto les dades d'una posició concreta amb el ViewHolder que les ha de mostrar.
    override fun onBindViewHolder(holder: OnePieceViewHolder, position: Int) {
        // Agafo l'element de la llista que correspon a aquesta posició.
        val item = onePieceList[position]

        // Crido el mètode 'render' del ViewHolder per pintar les dades del personatge.
        // També li passo el listener perquè sàpiga què fer quan el cliquin.
        holder.render(item,onClickListener)
    }

    // Aquest mètode simplement diu al RecyclerView quants elements totals tinc a la meva llista.
    override fun getItemCount(): Int = onePieceList.size

}