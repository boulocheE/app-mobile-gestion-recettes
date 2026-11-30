package com.example.myr.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.myr.data.local.entities.Categorie
import com.example.myr.data.local.relations.CategorieAvecCouleur
import kotlinx.coroutines.flow.Flow

@Dao
interface CategorieDao {
    @Query("SELECT * FROM categorie ORDER BY nom")
    fun getAll(): Flow<List<Categorie>>

    @Query("SELECT * FROM categorie WHERE eCatPrincipale")
    fun getPrincipales(): Flow<List<Categorie>>

    @Query("SELECT * FROM categorie WHERE eCatPrincipale")
    fun getPrincipaleAvecCouleurs(): Flow<List<CategorieAvecCouleur>>

    @Insert
    suspend fun insertCategorie(categorie: Categorie): Long

    @Update
    suspend fun updateCategorie(categorie: Categorie)

    @Delete
    suspend fun deleteCategorie(categorie: Categorie)
}