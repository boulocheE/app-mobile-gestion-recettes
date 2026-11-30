package com.example.myr.data.local.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "recette",
    foreignKeys = [
        ForeignKey(
            entity = Categorie::class,
            parentColumns = ["idCategorie"],
            childColumns = ["idCategorie"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("idCategorie")]
)
data class Recette(
    @PrimaryKey(autoGenerate = true)
    val idRecette: Long = 0,
    val nom: String,
    val description: String? = null,
    val niveau: Int,              // 1 = facile, 2 = moyen, 3 = difficile
    val dureePrepa: Int,          // en minutes
    val dureeCuisson: Int,        // en minutes
    val note: Int? = null,        // null tant que pas notée
    val nbrPrs: Int,
    val idCategorie: Long? = null // null autorisé à cause du SET_NULL
)