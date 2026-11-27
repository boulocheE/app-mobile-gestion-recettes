package com.example.myr.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.myr.data.local.entities.Categorie
import kotlinx.coroutines.flow.Flow

@Dao
interface CategorieDao {
    @Query("SELECT * FROM categorie ORDER BY nom")
    fun getAll(): Flow<List<Categorie>>

    @Insert()
    suspend fun insertCategorie(plat: Categorie)

    @Update
    suspend fun updateCategorie(plat: Categorie)

    @Delete
    suspend fun deleteCategorie(plat: Categorie)
}