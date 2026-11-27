package com.example.myr.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.myr.data.local.entities.PhotoRecette
import kotlinx.coroutines.flow.Flow

@Dao
interface PhotoRecetteDao {
    @Query("SELECT * FROM photorecette ORDER BY idRecette")
    fun getAll(): Flow<List<PhotoRecette>>

    @Insert
    suspend fun insertPhotoRecette(plat: PhotoRecette)

    @Update
    suspend fun updatePhotoRecette(plat: PhotoRecette)

    @Delete
    suspend fun deletePhotoRecette(plat: PhotoRecette)
}