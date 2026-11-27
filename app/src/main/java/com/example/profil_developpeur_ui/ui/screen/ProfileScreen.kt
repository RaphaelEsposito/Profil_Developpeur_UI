package com.example.profil_developpeur_ui.ui.screen

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profil_developpeur_ui.R
import com.example.profil_developpeur_ui.data.DeveloperProfile
import com.example.profil_developpeur_ui.data.SampleData
import com.example.profil_developpeur_ui.ui.components.ContactCard
import com.example.profil_developpeur_ui.ui.components.ProfileHeader
import com.example.profil_developpeur_ui.ui.components.ProjectCard
import com.example.profil_developpeur_ui.ui.components.SectionTitle
import com.example.profil_developpeur_ui.ui.components.SkillCard
import com.example.profil_developpeur_ui.ui.theme.ProfilDéveloppeurTheme

/**
 * Écran principal.
 *
 * Tout l'écran est une LazyColumn : l'en-tête, les sections et chaque projet
 * sont des items. Les compétences sont affichées dans une LazyRow horizontale.
 */
@Composable
fun ProfileScreen(
    profile: DeveloperProfile,
    onContactClick: () -> Unit,
    onPortfolioClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ProfileHeader(
                name = profile.name,
                role = profile.role,
                location = profile.location,
                description = profile.description,
                isAvailable = profile.isAvailable,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        item {
            Column {
                SectionTitle(
                    title = "Compétences",
                    iconRes = R.drawable.ic_star,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(12.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(profile.skills, key = { it.name }) { skill ->
                        SkillCard(skill = skill)
                    }
                }
            }
        }

        item {
            SectionTitle(
                title = "Projets",
                iconRes = R.drawable.ic_work,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        items(profile.projects, key = { it.title }) { project ->
            ProjectCard(
                project = project,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        item {
            SectionTitle(
                title = "Contact",
                iconRes = R.drawable.ic_email,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        item {
            ContactCard(
                email = profile.email,
                location = profile.location,
                availability = profile.availability,
                onContactClick = onContactClick,
                onPortfolioClick = onPortfolioClick,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}

@Preview(name = "Profil – clair", showBackground = true, heightDp = 1400)
@Composable
private fun ProfileScreenLightPreview() {
    ProfilDéveloppeurTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            ProfileScreen(
                profile = SampleData.raphael,
                onContactClick = {},
                onPortfolioClick = {},
                contentPadding = PaddingValues(vertical = 16.dp)
            )
        }
    }
}

@Preview(
    name = "Profil – sombre",
    showBackground = true,
    heightDp = 1400,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun ProfileScreenDarkPreview() {
    ProfilDéveloppeurTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            ProfileScreen(
                profile = SampleData.lea,
                onContactClick = {},
                onPortfolioClick = {},
                contentPadding = PaddingValues(vertical = 16.dp)
            )
        }
    }
}
