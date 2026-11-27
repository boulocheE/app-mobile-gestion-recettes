package com.example.myr.data.local.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "repertorier",
    primaryKeys = ["idRecette", "idDossier"],
    foreignKeys = [
        ForeignKey(
            entity = Recette::class,
            parentColumns = ["idRecette"],
            childColumns = ["idRecette"],
            onDelete = ForeignKey.SET_NULL
        ),
        ForeignKey(
            entity = Categorie::class,
            parentColumns = ["idDossier"],
            childColumns = ["idDossier"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("idDossier")]
)
data class Repertorier (
    val idRecette: Long,
    val idDossier: Long
)