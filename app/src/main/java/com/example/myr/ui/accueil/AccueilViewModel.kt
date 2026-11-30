package com.example.myr.ui.accueil

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myr.data.local.entities.Categorie
import com.example.myr.data.repository.CategorieRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class AccueilViewModel (private val repoCat: CategorieRepository) : ViewModel() {
    val categoriesPrincipales: StateFlow<List<Categorie>> = repoCat.principales
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}