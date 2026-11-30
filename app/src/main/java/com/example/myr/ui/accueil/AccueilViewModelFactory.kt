package com.example.myr.ui.accueil

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myr.data.repository.CategorieRepository

class AccueilViewModelFactory (private val repoCat: CategorieRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        AccueilViewModel(repoCat) as T
}