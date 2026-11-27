package com.example.myr.ui.recette

import com.example.myr.data.local.entities.Recette

sealed interface RecetteUiState {
    data object Chargement : RecetteUiState
    data class Succes(val recette: Recette) : RecetteUiState
    data object Introuvable : RecetteUiState
    data class Erreur(val message: String) : RecetteUiState
}