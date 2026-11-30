package com.example.myr.data.local.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey


enum class TypeCategorie {
    RECETTE,
    INGREDIENT
}


@Entity(
    tableName = "categorie",
    foreignKeys = [
        ForeignKey(
            entity = Couleur::class,
            parentColumns = ["idCouleur"],
            childColumns = ["idCouleur"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("idCouleur")]
)
data class Categorie(
    @PrimaryKey(autoGenerate = true)
    val idCategorie: Long = 0,
    val nom: String,
    val photo: String? = null,
    val eCatPrincipale: Boolean,
    val typeCategorie: TypeCategorie,
    val idCouleur: Long? = null
)