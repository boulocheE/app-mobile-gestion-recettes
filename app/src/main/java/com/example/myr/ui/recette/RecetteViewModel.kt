package com.example.myr.ui.recette

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myr.data.local.entities.Recette
import com.example.myr.data.repository.RecetteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class RecetteViewModel (private val repo: RecetteRepository) : ViewModel() {
    fun recette(id: Long): StateFlow<RecetteUiState> =
        repo.recetteById(id)
            .map { recette ->
                if (recette != null) RecetteUiState.Succes(recette)
                else RecetteUiState.Introuvable
            }
            .catch { emit(RecetteUiState.Erreur(it.message ?: "Erreur inconnue")) }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                RecetteUiState.Chargement      // valeur avant la première réponse de la base
            )
}