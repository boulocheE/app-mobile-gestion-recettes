package com.example.myr.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.myr.data.local.dao.AppartenanceRecetteDao
import com.example.myr.data.local.dao.CategorieDao
import com.example.myr.data.local.dao.CouleurDao
import com.example.myr.data.local.dao.DossierDao
import com.example.myr.data.local.dao.IngredientDao
import com.example.myr.data.local.dao.PhotoRecetteDao
import com.example.myr.data.local.dao.RecetteDao
import com.example.myr.data.local.dao.RecetteIngredientDao
import com.example.myr.data.local.dao.RepertorierDao
import com.example.myr.data.local.entities.AppartenanceRecette
import com.example.myr.data.local.entities.Categorie
import com.example.myr.data.local.entities.Couleur
import com.example.myr.data.local.entities.Dossier
import com.example.myr.data.local.entities.Ingredient
import com.example.myr.data.local.entities.PhotoRecette
import com.example.myr.data.local.entities.Recette
import com.example.myr.data.local.entities.RecetteIngredient
import com.example.myr.data.local.entities.Repertorier

@Database(entities = [
    AppartenanceRecette::class,
    Categorie::class,
    Couleur::class,
    Dossier::class,
    Ingredient::class,
    PhotoRecette::class,
    Recette::class,
    RecetteIngredient::class,
    Repertorier::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    // On relie le DAO à la base de données
    abstract fun appartenanceRecetteDao(): AppartenanceRecetteDao
    abstract fun categorieDao(): CategorieDao
    abstract fun couleurDao(): CouleurDao
    abstract fun dossierDao(): DossierDao
    abstract fun ingredientDao(): IngredientDao
    abstract fun photoRecette(): PhotoRecetteDao
    abstract fun recetteDao(): RecetteDao
    abstract fun recetteIngredientDao(): RecetteIngredientDao
    abstract fun repertorierDao(): RepertorierDao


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