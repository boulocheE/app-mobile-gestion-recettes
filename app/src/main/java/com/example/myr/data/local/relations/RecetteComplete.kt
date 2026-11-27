package com.example.myr.data.local.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.example.myr.data.local.entities.Categorie
import com.example.myr.data.local.entities.Recette

data class RecetteComplete(
    @Embedded val recette: Recette,        // la recette elle-même

    @Relation(
        parentColumn = "idRecette",        // dans Recette
        entityColumn = "idCategorie"       // dans Etape : le lien
    )
    val categories: List<Categorie>                // ses étapes
)