package com.example.myr.data.local.dao

import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.myr.data.local.entities.Ingredient
import kotlinx.coroutines.flow.Flow

interface IngredientDao {
    @Query("SELECT * FROM ingredient ORDER BY nom")
    fun getAll(): Flow<List<Ingredient>>

    @Insert
    suspend fun insertIngredient(ingredient: Ingredient)

    @Update
    suspend fun updateIngredient(ingredient: Ingredient)

    @Delete
    suspend fun deleteIngredient(ingredient: Ingredient)
}