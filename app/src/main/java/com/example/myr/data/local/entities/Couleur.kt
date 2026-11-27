package com.example.myr.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "couleur")
data class Couleur (
    @PrimaryKey(autoGenerate = true)
    val idCouleur: Long = 0,
    val nom: String,
    val codeCouleur: String
)