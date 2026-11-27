package com.example.myr.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val Formes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),    // badges (note, niveau)
    small = RoundedCornerShape(18.dp),        // bouton filtre
    medium = RoundedCornerShape(20.dp),       // cartes d'étape
    large = RoundedCornerShape(32.dp)         // cartes de recette
)