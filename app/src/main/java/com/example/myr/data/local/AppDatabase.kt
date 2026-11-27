package com.example.myr.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.myr.data.local.dao.CategorieDao
import com.example.myr.data.local.dao.CouleurDao
import com.example.myr.data.local.dao.RecetteDao
import com.example.myr.data.local.entities.Categorie
import com.example.myr.data.local.entities.Couleur
import com.example.myr.data.local.entities.Recette

@Database(entities = [Recette::class, Categorie::class, Couleur::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    // On relie le DAO à la base de données
    abstract fun recetteDao(): RecetteDao
    abstract fun categorieDao(): CategorieDao
    abstract fun couleurDao(): CouleurDao


    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun get(context: Context): AppDatabase =
            instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "myr.db"
                )
                    .fallbackToDestructiveMigration(true) // dev uniquement
                    .build()
                    .also { instance = it }
            }
    }
}