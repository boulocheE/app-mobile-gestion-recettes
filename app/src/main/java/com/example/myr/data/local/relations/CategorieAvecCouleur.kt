package com.example.myr.data.local.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.example.myr.data.local.entities.Categorie
import com.example.myr.data.local.entities.Couleur

data class CategorieAvecCouleur (
    @Embedded val categorie: Categorie,

    @Relation(
        parentColumn = "idCategorie",
        entityColumn = "idCouleur"
    )
    val couleur: Couleur
)