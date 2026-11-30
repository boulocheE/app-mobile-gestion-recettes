package com.example.myr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.myr.data.local.AppDatabase
import com.example.myr.data.local.entities.Categorie
import com.example.myr.data.local.entities.Recette
import com.example.myr.data.local.entities.TypeCategorie
import com.example.myr.data.repository.CategorieRepository
import com.example.myr.data.repository.RecetteRepository
import com.example.myr.ui.accueil.AccueilViewModel
import com.example.myr.ui.accueil.AccueilViewModelFactory
import com.example.myr.ui.navigation.MainScreen
import com.example.myr.ui.recette.RecetteViewModel
import com.example.myr.ui.recette.RecetteViewModelFactory
import com.example.myr.ui.theme.MyrTheme
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    private val db by lazy { AppDatabase.get(this) }

    // Les repo
    private val recetteRepo by lazy { RecetteRepository(db.recetteDao()) }
    private val categorieRepo by lazy { CategorieRepository(db.categorieDao()) }

    // Les ViewModel
    private val recetteVM: RecetteViewModel by viewModels { RecetteViewModelFactory(recetteRepo) }
    private val accueilVM: AccueilViewModel by viewModels { AccueilViewModelFactory(categorieRepo) }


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
            // API : testerServeur()
            /*AppDatabase.get(this@MainActivity).recetteDao().insertRecette(
                Recette(
                    nom = "Soupe de carottes", niveau = 1, dureePrepa = 15,
                    dureeCuisson = 30, nbrPrs = 4
                )
            )
            AppDatabase.get(this@MainActivity).categorieDao().insertCategorie(
                Categorie(
                    nom = "Viande", eCatPrincipale = true, typeCategorie = TypeCategorie.INGREDIENT
                )
            )
            AppDatabase.get(this@MainActivity).categorieDao().insertCategorie(
                Categorie(
                    nom = "Poisson", eCatPrincipale = true, typeCategorie = TypeCategorie.INGREDIENT
                )
            )
            AppDatabase.get(this@MainActivity).categorieDao().insertCategorie(
                Categorie(
                    nom = "Légume", eCatPrincipale = true, typeCategorie = TypeCategorie.INGREDIENT
                )
            )
            AppDatabase.get(this@MainActivity).categorieDao().insertCategorie(
                Categorie(
                    nom = "Pâtes", eCatPrincipale = true, typeCategorie = TypeCategorie.INGREDIENT
                )
            )
            AppDatabase.get(this@MainActivity).categorieDao().insertCategorie(
                Categorie(
                    nom = "Riz", eCatPrincipale = true, typeCategorie = TypeCategorie.INGREDIENT
                )
            )
            AppDatabase.get(this@MainActivity).categorieDao().insertCategorie(
                Categorie(
                    nom = "Oeuf", eCatPrincipale = true, typeCategorie = TypeCategorie.INGREDIENT
                )
            )
            AppDatabase.get(this@MainActivity).categorieDao().insertCategorie(
                Categorie(
                    nom = "Fromage", eCatPrincipale = true, typeCategorie = TypeCategorie.INGREDIENT
                )
            )
            AppDatabase.get(this@MainActivity).categorieDao().insertCategorie(
                Categorie(
                    nom = "Fruit ", eCatPrincipale = true, typeCategorie = TypeCategorie.INGREDIENT
                )
            )*/
        }

        setContent {
            MyrTheme {
                MainScreen(recetteVM, accueilVM)
            }
        }
    }
}