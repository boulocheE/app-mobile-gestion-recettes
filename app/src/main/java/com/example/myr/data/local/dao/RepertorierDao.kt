package com.example.myr.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.myr.data.local.entities.Repertorier
import kotlinx.coroutines.flow.Flow


@Dao
interface RepertorierDao {
    @Query("SELECT * FROM repertorier ORDER BY idRecette, idDossier")
    fun getAll(): Flow<List<Repertorier>>

    @Insert
    suspend fun insertRepertorier(plat: Repertorier)

    @Update
    suspend fun updateRepertorier(plat: Repertorier)

    @Delete
    suspend fun deleteRepertorier(plat: Repertorier)
}