package com.example.myr.data.repository

import com.example.myr.data.local.dao.CategorieDao
import com.example.myr.data.local.entities.Categorie
import kotlinx.coroutines.flow.Flow

class CategorieRepository (
    private val categorieDao: CategorieDao
) {
    // Lecture
    val principales: Flow<List<Categorie>> = categorieDao.getPrincipales()

    suspend fun ajouter(categorie: Categorie): Long = categorieDao.insertCategorie(categorie)
    suspend fun modifier(categorie: Categorie) = categorieDao.updateCategorie(categorie)
    suspend fun supprimer(categorie: Categorie) = categorieDao.deleteCategorie(categorie)
}