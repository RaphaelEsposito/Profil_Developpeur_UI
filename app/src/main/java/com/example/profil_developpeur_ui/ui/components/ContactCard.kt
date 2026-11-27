package com.example.profil_developpeur_ui.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profil_developpeur_ui.R
import com.example.profil_developpeur_ui.data.SampleData
import com.example.profil_developpeur_ui.ui.theme.ProfilDéveloppeurTheme

/**
 * Zone de contact : informations structurées dans des champs
 * en lecture seule, puis les deux actions utilisateur.
 */
@Composable
fun ContactCard(
    email: String,
    location: String,
    availability: String,
    onContactClick: () -> Unit,
    onPortfolioClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ReadOnlyInfoField(label = "Email", value = email, iconRes = R.drawable.ic_email)
            ReadOnlyInfoField(label = "Localisation", value = location, iconRes = R.drawable.ic_location)
            ReadOnlyInfoField(
                label = "Disponibilité",
                value = availability,
                iconRes = R.drawable.ic_event_available
            )

            Spacer(Modifier.height(4.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = onContactClick,
                    modifier = Modifier.weight(1f),
                    contentPadding = ButtonDefaults.ButtonWithIconContentPadding
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_send),
                        contentDescription = null,
                        modifier = Modifier.size(ButtonDefaults.IconSize)
                    )
                    Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                    Text("Contacter")
                }
                OutlinedButton(
                    onClick = onPortfolioClick,
                    modifier = Modifier.weight(1f),
                    contentPadding = ButtonDefaults.ButtonWithIconContentPadding
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_open_in_new),
                        contentDescription = null,
                        modifier = Modifier.size(ButtonDefaults.IconSize)
                    )
                    Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                    Text("Portfolio")
                }
            }
        }
    }
}

/** Champ texte en lecture seule utilisé pour afficher une information. */
@Composable
fun ReadOnlyInfoField(
    label: String,
    value: String,
    iconRes: Int,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = {},
        readOnly = true,
        singleLine = true,
        label = { Text(label) },
        leadingIcon = {
            Icon(painter = painterResource(iconRes), contentDescription = null)
        },
        shape = MaterialTheme.shapes.small,
        modifier = modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true, name = "ContactCard")
@Composable
private fun ContactCardPreview() {
    ProfilDéveloppeurTheme {
        val p = SampleData.raphael
        ContactCard(
            email = p.email,
            location = p.location,
            availability = p.availability,
            onContactClick = {},
            onPortfolioClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
