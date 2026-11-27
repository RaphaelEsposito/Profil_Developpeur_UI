package com.example.profil_developpeur_ui.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profil_developpeur_ui.R
import com.example.profil_developpeur_ui.data.SampleData
import com.example.profil_developpeur_ui.ui.theme.AvailableGreen
import com.example.profil_developpeur_ui.ui.theme.ProfilDéveloppeurTheme

/**
 * En-tête du profil : zone colorée (Surface) avec l'avatar,
 * le nom, le rôle, la localisation et la description.
 */
@Composable
fun ProfileHeader(
    name: String,
    role: String,
    location: String,
    description: String,
    isAvailable: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AvatarWithBadge(isAvailable = isAvailable)

            Spacer(Modifier.height(16.dp))

            Text(
                text = name,
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )
            Text(
                text = role,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(R.drawable.ic_location),
                    contentDescription = "Localisation",
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(text = location, style = MaterialTheme.typography.bodyMedium)
            }

            Spacer(Modifier.height(16.dp))

            Text(
                text = description,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center
            )
        }
    }
}

/**
 * Avatar circulaire avec un badge de disponibilité superposé
 * en bas à droite grâce à un Box.
 */
@Composable
fun AvatarWithBadge(
    isAvailable: Boolean,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        Image(
            painter = painterResource(R.drawable.avatar_placeholder),
            contentDescription = "Photo de profil",
            modifier = Modifier
                .size(112.dp)
                .clip(CircleShape)
        )
        Surface(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(4.dp)
                .size(24.dp)
                .semantics {
                    contentDescription = if (isAvailable) "Disponible" else "Indisponible"
                },
            shape = CircleShape,
            color = if (isAvailable) AvailableGreen else MaterialTheme.colorScheme.error,
            border = BorderStroke(3.dp, MaterialTheme.colorScheme.primaryContainer)
        ) {}
    }
}

@Preview(showBackground = true, name = "En-tête")
@Composable
private fun ProfileHeaderPreview() {
    ProfilDéveloppeurTheme {
        val p = SampleData.raphael
        ProfileHeader(
            name = p.name,
            role = p.role,
            location = p.location,
            description = p.description,
            isAvailable = p.isAvailable,
            modifier = Modifier.padding(16.dp)
        )
    }
}
