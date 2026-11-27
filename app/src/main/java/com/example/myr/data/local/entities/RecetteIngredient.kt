package com.example.myr.data.local.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "recetteingredient",
    primaryKeys = ["idRecette", "idIngredient"],
    foreignKeys = [
        ForeignKey(
            entity = Recette::class,
            parentColumns = ["idRecette"],
            childColumns = ["idRecette"],
            onDelete = ForeignKey.SET_NULL
        ),
        ForeignKey(
            entity = Ingredient::class,
            parentColumns = ["idIngredient"],
            childColumns = ["idIngredient"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("idIngredient")]
)
data class RecetteIngredient (
    val idRecette: Long,
    val idIngredient: Long,
    val quantite: Double,
    val mesure: String
)