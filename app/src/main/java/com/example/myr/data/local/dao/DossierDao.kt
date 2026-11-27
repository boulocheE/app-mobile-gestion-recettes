package com.example.myr.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.myr.data.local.entities.Dossier
import kotlinx.coroutines.flow.Flow

@Dao
interface DossierDao {
    @Query("SELECT * FROM dossier ORDER BY nom")
    fun getAll(): Flow<List<Dossier>>

    @Insert
    suspend fun insertDossier(plat: Dossier)

    @Update
    suspend fun updateDossier(plat: Dossier)

    @Delete
    suspend fun deleteDossier(plat: Dossier)
}