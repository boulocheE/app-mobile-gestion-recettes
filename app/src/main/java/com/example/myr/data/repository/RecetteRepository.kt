package com.example.myr.data.repository

import com.example.myr.data.local.dao.RecetteDao
import com.example.myr.data.local.entities.Recette
import com.example.myr.data.local.relations.RecetteComplete
import kotlinx.coroutines.flow.Flow

class RecetteRepository (
    private val recetteDao: RecetteDao
){
    // Lecture : on retransmet les Flow du DAO
    val recettes: Flow<List<RecetteComplete>> = recetteDao.getAllComplete()

    fun recetteComplete(id: Long): Flow<RecetteComplete?> =
        recetteDao.getComplete(id)

    fun recetteById(id: Long): Flow<Recette?> = recetteDao.getById(id)

    // Écriture : fonctions suspend, comme dans le DAO
    suspend fun ajouter(recette: Recette): Long = recetteDao.insertRecette(recette)

    suspend fun modifier(recette: Recette) = recetteDao.updateRecette(recette)

    suspend fun supprimer(recette: Recette) = recetteDao.deleteRecette(recette)
}