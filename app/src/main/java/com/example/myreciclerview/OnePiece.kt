package com.example.myreciclerview

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize // Aquesta anotació permet que Kotlin generi automàticament el codi per fer Parcelable.
// Defineixo la meva classe de dades (data class) per als personatges.
// Implemento 'Parcelable' perquè vull poder passar objectes d'aquesta classe entre Activities.
data class OnePiece(
    val nom:String,
    val banda:String,
    val akumaNomi:String,
    val photo:String
) : Parcelable