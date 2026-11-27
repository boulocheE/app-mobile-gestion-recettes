package com.example.myr.data.local.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(
    "photorecette",
    foreignKeys = [
        ForeignKey(
            entity = Recette::class,
            parentColumns = ["idRecette"],
            childColumns = ["idRecette"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("idRecette")]
)
data class PhotoRecette (
    @PrimaryKey(autoGenerate = true)
    val idPhoto: Long = 0,
    val photo: String,
    val idRecette : Long
)