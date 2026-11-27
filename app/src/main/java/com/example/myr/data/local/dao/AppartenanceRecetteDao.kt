package com.example.myr.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.myr.data.local.entities.AppartenanceRecette
import kotlinx.coroutines.flow.Flow

@Dao
interface AppartenanceRecetteDao {
    @Query("SELECT * FROM appartenancerecette ORDER BY idRecette, idCategorie")
    fun getAll(): Flow<List<AppartenanceRecette>>

    @Insert
    suspend fun insertAppartenanceRecette(ar: AppartenanceRecette)

    @Update
    suspend fun updateAppartenanceRecette(ar: AppartenanceRecette)

    @Delete
    suspend fun deleteAppartenanceRecette(ar: AppartenanceRecette)
}