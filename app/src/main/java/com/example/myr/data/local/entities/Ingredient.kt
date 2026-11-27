package com.example.myr.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ingredient")
data class Ingredient (
    @PrimaryKey(autoGenerate = true)
    val idIngredient: Long = 0,
    val nom: String,
    val typeMesure: String
)