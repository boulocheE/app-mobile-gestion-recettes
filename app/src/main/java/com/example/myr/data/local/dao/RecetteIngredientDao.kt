package com.example.myr.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.myr.data.local.entities.RecetteIngredient
import kotlinx.coroutines.flow.Flow

@Dao
interface RecetteIngredientDao {
    @Query("SELECT * FROM recetteingredient ORDER BY idRecette, idIngredient")
    fun getAll(): Flow<List<RecetteIngredient>>

    @Insert
    suspend fun insertRecetteIngredient(plat: RecetteIngredient)

    @Update
    suspend fun updateRecetteIngredient(plat: RecetteIngredient)

    @Delete
    suspend fun deleteRecetteIngredient(plat: RecetteIngredient)
}