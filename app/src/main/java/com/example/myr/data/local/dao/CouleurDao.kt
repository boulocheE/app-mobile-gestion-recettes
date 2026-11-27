package com.example.myr.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.myr.data.local.entities.Couleur
import kotlinx.coroutines.flow.Flow

@Dao
interface CouleurDao {
    @Query("SELECT * FROM couleur ORDER BY nom")
    fun getAll(): Flow<List<Couleur>>

    @Insert()
    suspend fun insertCouleur(plat: Couleur)

    @Update
    suspend fun updateCouleur(plat: Couleur)

    @Delete
    suspend fun deleteCouleur(plat: Couleur)
}