# Frutiger Aero Biomes (Forge 1.20.1)

Dimension Aero : relief presque plat, villages Aero, bulles de verre dans le ciel, habitants translucides.
Aucune dépendance (TerraBlender n'est plus nécessaire).

## Construire le .jar (en ligne, sans rien installer)
Pousse ce dossier sur GitHub : l'onglet Actions fabrique le jar automatiquement
(fichier `.github/workflows/build.yml`) → télécharge l'artefact `frutigeraero-jar`.

## Construire en local (optionnel)
Java 17, puis `gradle build` (Gradle 8.1.1) → `build/libs/frutigeraero-1.6.0.jar`.

## Publier sur Modrinth
Projet de type Mod, loader Forge, jeu 1.20.1, côtés Client + Serveur « required », licence MIT.
Texte de présentation : `MODRINTH_DESCRIPTION.md`.
