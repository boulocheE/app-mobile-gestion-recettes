package com.example.myr.ui.recette

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myr.data.repository.RecetteRepository

class RecetteViewModelFactory(private val repo: RecetteRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        RecetteViewModel(repo) as T
}