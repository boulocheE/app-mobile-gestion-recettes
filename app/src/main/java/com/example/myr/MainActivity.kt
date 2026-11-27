package com.example.myr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.myr.data.local.AppDatabase
import com.example.myr.data.local.entities.Recette
import com.example.myr.data.repository.RecetteRepository
import com.example.myr.ui.navigation.MainScreen
import com.example.myr.ui.recette.RecetteViewModel
import com.example.myr.ui.recette.RecetteViewModelFactory
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    private val repo by lazy {
        RecetteRepository(AppDatabase.get(this).recetteDao())
    }

    private val vm: RecetteViewModel by viewModels { RecetteViewModelFactory(repo) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )


        // TODO : A SUPPRIMER APRES
        lifecycleScope.launch {
            AppDatabase.get(this@MainActivity).recetteDao().insertRecette(
                Recette(
                    nom = "Soupe de carottes", niveau = 1, dureePrepa = 15,
                    dureeCuisson = 30, nbrPrs = 4
                )
            )
        }

        setContent {
            MainScreen(vm)
        }
    }
}