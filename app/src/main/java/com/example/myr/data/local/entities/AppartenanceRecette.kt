package com.example.myr.data.local.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "appartenancerecette",
    primaryKeys = ["idRecette", "idCategorie"],
    foreignKeys = [
        ForeignKey(
            entity = Recette::class,
            parentColumns = ["idRecette"],
            childColumns = ["idRecette"],
            onDelete = ForeignKey.SET_NULL
        ),
        ForeignKey(
            entity = Categorie::class,
            parentColumns = ["idCategorie"],
            childColumns = ["idCategorie"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("idCategorie")]
)
data class AppartenanceRecette (
    val idRecette: Long,
    val idCategorie: Long
)