package com.example.profil_developpeur_ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import com.example.profil_developpeur_ui.data.SampleData
import com.example.profil_developpeur_ui.ui.screen.ProfileScreen
import com.example.profil_developpeur_ui.ui.theme.ProfilDéveloppeurTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProfilDéveloppeurTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val direction = LocalLayoutDirection.current
                    ProfileScreen(
                        profile = SampleData.raphael,
                        onContactClick = {
                            // Pas de vraie action : on pourrait ouvrir l'application mail ici.
                        },
                        onPortfolioClick = {
                            // Pas de vraie action : on pourrait ouvrir le portfolio ici.
                        },
                        // Les marges système sont données à la liste pour qu'elle
                        // défile derrière les barres tout en gardant le contenu lisible.
                        contentPadding = PaddingValues(
                            start = innerPadding.calculateStartPadding(direction),
                            end = innerPadding.calculateEndPadding(direction),
                            top = innerPadding.calculateTopPadding() + 16.dp,
                            bottom = innerPadding.calculateBottomPadding() + 16.dp
                        )
                    )
                }
            }
        }
    }
}