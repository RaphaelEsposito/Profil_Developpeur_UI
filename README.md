# Profil développeur – version Compose UI

## Description

Application Android (Jetpack Compose + Material Design 3) qui présente le profil d'un
développeur Android junior : avatar, nom, rôle, localisation, description, compétences,
projets, zone de contact et deux actions (« Contacter » et « Portfolio »).

Cette version améliore la première application « Profil développeur » : l'écran est
découpé en composables réutilisables, utilise des listes Lazy et un thème Material 3
personnalisé, en mode clair et en mode sombre.

Toutes les données sont **locales**, écrites directement en Kotlin dans
`data/ProfileData.kt` (pas d'API, pas de base de données, pas de ViewModel, pas de navigation).
Les boutons appellent des callbacks vides (commentés dans `MainActivity`).

## Organisation du code

```
app/src/main/java/com/raphael/profil_dveloppeur/
├── MainActivity.kt              -> Scaffold + appel de ProfileScreen
├── data/ProfileData.kt          -> modèles Skill, Project, DeveloperProfile + données locales
├── ui/screen/ProfileScreen.kt   -> écran principal (LazyColumn) + previews clair / sombre
├── ui/components/
│   ├── ProfileHeader.kt         -> en-tête, AvatarWithBadge
│   ├── SkillCard.kt             -> carte d'une compétence
│   ├── ProjectCard.kt           -> carte d'un projet, TechnologyChip
│   ├── ContactCard.kt           -> zone de contact, ReadOnlyInfoField, boutons
│   └── SectionTitle.kt          -> titre de section avec icône
└── ui/theme/                    -> Color.kt, Type.kt, Shape.kt, Theme.kt
```

## Composants Compose utilisés

| Composant | Utilisation |
|---|---|
| `Text` | nom, rôle, description, titres de section, textes des cartes |
| `Button` | action principale « Contacter » |
| `OutlinedButton` | action secondaire « Portfolio » |
| `Icon` | icônes des sections, des compétences, des projets, des champs et des boutons |
| `Image` | avatar placeholder (vector drawable `avatar_placeholder.xml`) |
| `Card` / `ElevatedCard` | `SkillCard`, `ProjectCard`, `ContactCard` |
| `OutlinedTextField` (`readOnly = true`) | email, localisation et disponibilité |
| `LinearProgressIndicator` | niveau de chaque compétence |
| `Scaffold` | structure de l'écran et marges système (`innerPadding`) |

Les icônes sont des vector drawables (tracés des icônes Material) placés dans `res/drawable`
et affichées avec `painterResource`, sans dépendance supplémentaire.

## Layouts utilisés

- **`Column`** : structure verticale de l'en-tête et du contenu de chaque carte.
- **`Row`** : icône + texte de la localisation, icône + titre des sections, en-tête d'un projet,
  rangée de `TechnologyChip`, rangée des deux boutons (`Modifier.weight(1f)`).
- **`Box`** : `AvatarWithBadge` superpose un badge de disponibilité (vert ou rouge)
  en bas à droite de l'avatar avec `Modifier.align(Alignment.BottomEnd)`.
- **`Spacer`** : espacements entre l'avatar, le nom, les textes, les icônes des boutons…
- **`Surface`** : fond coloré `primaryContainer` de l'en-tête, badge, pastilles d'icônes et chips.
- **`Arrangement.spacedBy`** : espacement régulier des items des listes et des boutons.

## Listes : LazyColumn et LazyRow

- L'écran entier est une **`LazyColumn`** (`ProfileScreen`). L'en-tête, les titres de section et la
  zone de contact sont des `item { }`, et la liste des projets est affichée avec
  `items(profile.projects, key = { it.title }) { ProjectCard(it) }`. L'écran défile donc
  verticalement et n'affiche que ce qui est visible.
- Les compétences sont affichées dans une **`LazyRow`** horizontale :
  `items(profile.skills, key = { it.name }) { SkillCard(it) }`, avec un
  `contentPadding` horizontal pour que la première et la dernière carte soient alignées
  avec le reste de l'écran.
- Chaque élément est un composable réutilisable qui reçoit ses données en paramètre
  (`SkillCard(skill)`, `ProjectCard(project)`, `TechnologyChip(name)`).
- Une `key` stable est donnée à chaque item pour aider Compose à suivre les éléments.

## Choix du thème

- **Couleurs (`MaterialTheme.colorScheme`)** : palette bleue (primary) pour l'identité
  « développeur », teal (secondary) pour les compétences et orange (tertiary) pour les
  chips de technologies. Deux schémas complets sont définis : `LightColorScheme` et
  `DarkColorScheme` (couleurs plus claires et fonds sombres pour garder un bon contraste).
  Le thème suit automatiquement le système (`isSystemInDarkTheme()`).
- Les **couleurs dynamiques** d'Android 12 sont désactivées par défaut (`dynamicColor = false`)
  pour garder la même identité visuelle sur tous les téléphones.
- **Typographie (`MaterialTheme.typography`)** : `headlineMedium` en gras pour le nom,
  `titleLarge` pour les sections, `titleMedium` pour les titres de cartes, `bodyLarge`/`bodyMedium`
  pour les textes et `labelMedium` en police monospace pour les niveaux, dates et technologies
  (clin d'œil au code).
- **Formes (`MaterialTheme.shapes`)** : `small` (8 dp) pour les chips et les champs,
  `medium` (16 dp) pour les cartes, `large` (24 dp) pour l'en-tête.
- Aucune couleur n'est écrite en dur dans les composants (sauf le vert du badge
  « disponible ») : tout passe par `MaterialTheme`, ce qui rend le mode sombre automatique.

## Previews

- `ProfileScreenLightPreview` : écran complet, thème clair (profil de Raphael).
- `ProfileScreenDarkPreview` : écran complet, thème sombre (profil fictif de Léa).
- `ProfileHeaderPreview`, `SkillCardPreview`, `ProjectCardPreview`, `ContactCardPreview` :
  composants seuls.

## Captures d'écran

| Thème clair | Thème sombre |
|---|---|
| ![Thème clair](screenshots/profil_clair.png) | ![Thème sombre](screenshots/profil_sombre.png) |

## Quelles notions du chapitre Compose UI avez-vous réutilisées dans cette application ?

J'ai réutilisé les **composants fondamentaux** (`Text`, `Button`, `Icon`, `Image`, `Card`,
`OutlinedTextField` en lecture seule), les **layouts** (`Column`, `Row`, `Box` pour superposer le
badge sur l'avatar, `Spacer`, `Surface`), les **listes modernes** (`LazyColumn` pour l'écran et les
projets, `LazyRow` pour les compétences) avec des **cartes réutilisables** (`SkillCard`,
`ProjectCard`, `TechnologyChip`), et **Material Design 3** avec un `colorScheme`, une `typography`
et des `shapes` personnalisés, en **thème clair et sombre**. J'ai aussi gardé les bonnes pratiques
du premier devoir : données passées en paramètres, `modifier: Modifier = Modifier`, callbacks
`onClick: () -> Unit` remontés au parent et plusieurs `@Preview`.