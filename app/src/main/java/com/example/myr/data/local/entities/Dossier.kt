package com.example.myr.data.local.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "dossier",
        foreignKeys = [
        ForeignKey(
            entity = Couleur::class,
            parentColumns = ["idCouleur"],
            childColumns = ["idCouleur"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("idCouleur")])
data class Dossier (
    @PrimaryKey(autoGenerate = true)
    val idDossier: Long = 0,
    val nom: String,
    val photo: String,
    val eCatPrincipale: Boolean,
    val idCouleur: Long?
)