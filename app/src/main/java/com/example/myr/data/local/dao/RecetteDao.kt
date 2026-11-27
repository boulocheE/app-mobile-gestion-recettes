package com.example.myr.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.myr.data.local.entities.Recette
import com.example.myr.data.local.relations.RecetteComplete
import kotlinx.coroutines.flow.Flow

@Dao
interface RecetteDao {
    @Query("SELECT * FROM recette ORDER BY nom")
    fun getAll(): Flow<List<Recette>>

    @Query("SELECT * FROM recette ORDER BY nom")
    fun getAllComplete(): Flow<List<RecetteComplete>>

    @Query("SELECT * FROM recette WHERE idRecette = :id")
    fun getById(id: Long): Flow<Recette?>

    @Transaction
    @Query("SELECT * FROM recette WHERE idRecette = :id")
    fun getComplete(id: Long): Flow<RecetteComplete?>

    @Insert()
    suspend fun insertRecette(recette: Recette): Long

    @Update
    suspend fun updateRecette(recette: Recette)

    @Delete
    suspend fun deleteRecette(recette: Recette)
}