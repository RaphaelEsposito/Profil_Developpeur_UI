package com.example.profil_developpeur_ui.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profil_developpeur_ui.data.SampleData
import com.example.profil_developpeur_ui.data.Skill
import com.example.profil_developpeur_ui.ui.theme.ProfilDéveloppeurTheme

/** Carte d'une compétence, affichée dans la LazyRow. */
@Composable
fun SkillCard(
    skill: Skill,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.width(148.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    painter = painterResource(skill.iconRes),
                    contentDescription = null,
                    modifier = Modifier.padding(8.dp)
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = skill.name,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = skill.levelLabel,
                style = MaterialTheme.typography.labelMedium
            )

            Spacer(Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = { skill.level },
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.secondary,
                trackColor = MaterialTheme.colorScheme.surface
            )
        }
    }
}

@Preview(showBackground = true, name = "SkillCard")
@Composable
private fun SkillCardPreview() {
    ProfilDéveloppeurTheme {
        SkillCard(
            skill = SampleData.raphael.skills.first(),
            modifier = Modifier.padding(16.dp)
        )
    }
}
