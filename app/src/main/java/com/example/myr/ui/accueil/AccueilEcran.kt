package com.example.myr.ui.accueil

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myr.data.local.entities.Categorie
import com.example.myr.data.local.entities.TypeCategorie
import com.example.myr.ui.navigation.BottomBarSpacer
import com.example.myr.ui.theme.CouleurEtoile
import com.example.myr.ui.theme.Espace
import com.example.myr.ui.theme.MyrTheme
import com.example.myr.ui.theme.TailleIcone

// ---------------------------------------------------------------------------
// Constantes propres à cet écran
// ---------------------------------------------------------------------------

// Tailles de composants (elles décrivent un élément précis, pas un espacement du thème)
private val TailleControle = 52.dp          // champ de recherche et bouton filtre
private val TailleBoutonProfil = 44.dp
private val LargeurCarte = 200.dp
private val TailleImageCarte = 100.dp
private val HauteurBadgeSave = 32.dp
private val TailleBulleCategorie = 60.dp
private val TailleEmoji = 32.sp
private val EpaisseurBordure = 1.dp

// Les cartes ont un fond pastel fixe, identique en clair et en sombre.
// Le texte posé dessus reste donc fixe lui aussi (il ne suit pas le thème).
// Les pastels viendront plus tard de la table Couleur.
private val PastelBleu = Color(0xFFE0EFFF)
private val PastelJaune = Color(0xFFFFF2D0)
private val PastelOrange = Color(0xFFFFF0E6)
private val TexteSurPastel = Color(0xFF1C1B1F)
private val TexteDiscretSurPastel = Color(0xFF757575)
private val FondBlanc = Color.White
private val PastilleSurPastel = Color.Black.copy(alpha = 0.06f)

private const val ICONE_PAR_DEFAUT = "🍽️"

// ---------------------------------------------------------------------------
// Écran
// ---------------------------------------------------------------------------

/** Version "connectée" : lit l'état du ViewModel et le passe à l'écran d'affichage. */
@Composable
fun HomePage(vm: AccueilViewModel) {
    val categories by vm.categoriesPrincipales.collectAsState()

    VisuHomePage(categories = categories)
}

/**
 * Écran d'accueil principal de l'application de recettes (affichage uniquement).
 *
 * Il ne connaît pas le ViewModel : il reçoit des données simples, ce qui permet de
 * l'afficher dans un @Preview. Trois sections dans un défilement vertical :
 * 1. En-tête : profil, barre de recherche et bouton de filtrage.
 * 2. "Top Recipes" : cartes de recettes défilables horizontalement.
 * 3. Catégories principales, également défilables horizontalement.
 */
@Composable
fun VisuHomePage(categories: List<Categorie>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(top = Espace.xxl)
            .verticalScroll(rememberScrollState())
    ) {
        EnteteProfil()

        Spacer(modifier = Modifier.height(Espace.m))

        BarreRechercheFiltre()

        Spacer(modifier = Modifier.height(Espace.xl))

        SectionTopRecettes()

        Spacer(modifier = Modifier.height(Espace.xxl))

        SectionCategories(categories)

        BottomBarSpacer()
    }
}

@Composable
private fun EnteteProfil() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Espace.l),
        horizontalArrangement = Arrangement.End
    ) {
        Box(
            modifier = Modifier
                .size(TailleBoutonProfil)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .clickable { /* TODO ouvrir le profil */ },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Profil",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(TailleIcone.l)
            )
        }
    }
}

@Composable
private fun BarreRechercheFiltre() {
    var query by remember { mutableStateOf("") }
    val fondChamp = MaterialTheme.colorScheme.surfaceVariant
    val texteDiscret = MaterialTheme.colorScheme.onSurfaceVariant

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Espace.l),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Espace.sm)
    ) {
        TextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier
                .weight(1f)
                .height(TailleControle),
            placeholder = {
                Text(
                    text = "Search recipes",
                    style = MaterialTheme.typography.bodyMedium,
                    color = texteDiscret
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Rechercher",
                    tint = texteDiscret
                )
            },
            singleLine = true,
            shape = CircleShape,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = fondChamp,
                unfocusedContainerColor = fondChamp,
                focusedIndicatorColor = Color.Transparent,    // supprime le trait du bas
                unfocusedIndicatorColor = Color.Transparent
            )
        )

        Box(
            modifier = Modifier
                .size(TailleControle)
                .clip(MaterialTheme.shapes.small)
                .background(MaterialTheme.colorScheme.secondary)
                .clickable { /* ouvrir les filtres */ },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.FilterList,
                contentDescription = "Filtres",
                tint = MaterialTheme.colorScheme.onSecondary,
                modifier = Modifier.size(TailleIcone.l)
            )
        }
    }
}

@Composable
private fun SectionTopRecettes() {
    Text(
        text = "Top Recipes",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.padding(horizontal = Espace.l)
    )

    Spacer(modifier = Modifier.height(Espace.m))

    // Données d'exemple : à remplacer par la liste venant du ViewModel
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = Espace.l),
        horizontalArrangement = Arrangement.spacedBy(Espace.m)
    ) {
        RecipeCardExactStyle(
            title = "Mexican Egg Mix",
            rating = "4.5",
            time = "15 min",
            description = "A gentle combination of healthy chicken veggies with a Mexican taste.",
            backgroundColor = PastelBleu
        )
        RecipeCardExactStyle(
            title = "Italian Baked",
            rating = "4.8",
            time = "20 min",
            description = "Italian baked spicy chicken green beans based together with cheese.",
            backgroundColor = PastelJaune
        )
    }
}

@Composable
private fun SectionCategories(categories: List<Categorie>) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = Espace.l),
        horizontalArrangement = Arrangement.spacedBy(Espace.m)
    ) {
        items(categories, key = { it.idCategorie }) { categorie ->
            CategoryExactItemStyle(
                icon = ICONE_PAR_DEFAUT,
                name = categorie.nom,
                bgColor = PastelOrange
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Composants réutilisables
// ---------------------------------------------------------------------------

/**
 * Carte de recette standard avec un design superposé (overlapping).
 *
 * Utilise un [Box] pour positionner l'image de la recette de manière à ce qu'elle dépasse
 * de la carte de fond, créant un effet de profondeur. Intègre un badge "Save" en bas à droite.
 *
 * @param title Le nom principal de la recette.
 * @param rating La note de la recette sur 5 (ex: "4.5").
 * @param time La durée de préparation estimée (ex: "15 min").
 * @param description Une brève description, tronquée au-delà de 3 lignes.
 * @param backgroundColor La couleur d'arrière-plan de la carte.
 */
@Composable
fun RecipeCardExactStyle(
    title: String,
    rating: String,
    time: String,
    description: String,
    backgroundColor: Color
) {
    Box(
        modifier = Modifier.width(LargeurCarte),
        contentAlignment = Alignment.TopCenter
    ) {
        // Carte de fond, décalée vers le bas de la moitié de l'image
        Column(
            modifier = Modifier
                .padding(top = TailleImageCarte / 2, bottom = HauteurBadgeSave / 2)
                .fillMaxWidth()
                .background(backgroundColor, MaterialTheme.shapes.large)
                .padding(
                    start = Espace.m,
                    end = Espace.m,
                    top = TailleImageCarte / 2 + Espace.m,
                    bottom = HauteurBadgeSave / 2 + Espace.sm
                )
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = TexteSurPastel
            )

            Spacer(modifier = Modifier.height(Espace.s))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Espace.s)
            ) {
                Pastille {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Rating",
                        tint = CouleurEtoile,
                        modifier = Modifier.size(TailleIcone.s)
                    )
                    Spacer(modifier = Modifier.width(Espace.xs))
                    Text(
                        text = rating,
                        style = MaterialTheme.typography.labelSmall,
                        color = TexteSurPastel
                    )
                }

                Pastille {
                    Text(
                        text = "Niveau",
                        style = MaterialTheme.typography.bodySmall,
                        color = TexteDiscretSurPastel
                    )
                }
            }

            Spacer(modifier = Modifier.height(Espace.s))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Timer,
                    contentDescription = "Time",
                    tint = TexteDiscretSurPastel,
                    modifier = Modifier.size(TailleIcone.s)
                )
                Spacer(modifier = Modifier.width(Espace.xs))
                Text(
                    text = time,
                    style = MaterialTheme.typography.bodySmall,
                    color = TexteDiscretSurPastel
                )
            }

            Spacer(modifier = Modifier.height(Espace.sm))

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = TexteDiscretSurPastel,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(Espace.m))
        }

        Image(
            painter = painterResource(id = android.R.drawable.ic_menu_gallery),
            contentDescription = title,
            modifier = Modifier
                .size(TailleImageCarte)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        BadgeSave(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = Espace.m)
        )
    }
}

/** Petite pastille grise (note, niveau) : même forme et mêmes marges partout. */
@Composable
private fun Pastille(content: @Composable RowScope.() -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .background(PastilleSurPastel, MaterialTheme.shapes.extraSmall)
            .padding(horizontal = Espace.s, vertical = Espace.xs),
        content = content
    )
}

/** Badge "Save" blanc à bordure corail, posé en bas à droite de la carte. */
@Composable
private fun BadgeSave(modifier: Modifier = Modifier) {
    val corail = MaterialTheme.colorScheme.secondary

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .height(HauteurBadgeSave)
            .background(FondBlanc, CircleShape)
            .border(EpaisseurBordure, corail, CircleShape)
            .padding(horizontal = Espace.sm)
    ) {
        Icon(
            imageVector = Icons.Default.Favorite,
            contentDescription = "Save",
            tint = corail,
            modifier = Modifier.size(TailleIcone.m)
        )
        Spacer(modifier = Modifier.width(Espace.xs))
        Text(
            text = "Save",
            style = MaterialTheme.typography.labelSmall,
            color = corail
        )
    }
}

/**
 * Élément visuel représentant une catégorie de repas.
 *
 * Pilule verticale arrondie avec une bulle blanche contenant l'icône,
 * suivie du nom de la catégorie.
 *
 * @param icon L'icône représentative (emoji pour l'instant).
 * @param name Le libellé de la catégorie.
 * @param bgColor La couleur de fond de la pilule.
 */
@Composable
fun CategoryExactItemStyle(icon: String, name: String, bgColor: Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .background(bgColor, CircleShape)
            .padding(start = Espace.s, top = Espace.s, end = Espace.s, bottom = Espace.l)
    ) {
        Box(
            modifier = Modifier
                .size(TailleBulleCategorie)
                .background(FondBlanc, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(text = icon, fontSize = TailleEmoji)
        }

        Spacer(modifier = Modifier.height(Espace.sm))

        Text(
            text = name,
            style = MaterialTheme.typography.labelLarge,
            color = TexteDiscretSurPastel
        )
    }
}

// ---------------------------------------------------------------------------
// Aperçus
// ---------------------------------------------------------------------------

@Preview(showBackground = true, name = "Clair")
@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Sombre"
)
@Composable
private fun VisuHomePagePreview() {
    MyrTheme {
        VisuHomePage(
            categories = listOf(
                Categorie(
                    idCategorie = 1,
                    nom = "Soupes",
                    eCatPrincipale = true,
                    typeCategorie = TypeCategorie.RECETTE
                ),
                Categorie(
                    idCategorie = 2,
                    nom = "Desserts",
                    eCatPrincipale = true,
                    typeCategorie = TypeCategorie.RECETTE
                )
            )
        )
    }
}