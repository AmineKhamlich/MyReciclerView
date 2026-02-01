package com.example.myreciclerview

// Classe que utilitzo com a font de dades (com si fos una base de dades falsa).
// Defineixo una llista estàtica de personatges per poder mostrar-los a l'app.
class OnePieceProvider {
    companion object{
        val onePieceList = listOf<OnePiece>(
            OnePiece("Monkey D. Luffy",
                "Piratas del sombrero de paja",
                "Gomu Gomu no Mi",
                "https://cdn.myanimelist.net/images/characters/9/310307.jpg"
            ),
            OnePiece(
                "Edward Newgate",
                "Piratas de Barbablanca",
                "Gura Gura no Mi",
                "https://cdn.myanimelist.net/images/characters/3/100236.jpg"
            ),
            OnePiece(
                "Roronoa Zoro",
                "Piratas del sombrero de paja",
                "Espadachín",
                "https://cdn.myanimelist.net/images/characters/3/100534.jpg"
            ),
            OnePiece(
                "Silvers Rayleigh",
                "Piratas del sol",
                "Haki poderoso",
                "https://cdn.myanimelist.net/images/characters/16/141861.jpg"
            )
        )
    }
}