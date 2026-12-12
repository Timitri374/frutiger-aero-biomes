# Frutiger Aero Biomes (Forge 1.20.1)

Ajoute le biome **Aero Meadow** (prairie Frutiger Aero) : herbe vert vif, ciel azur,
eau turquoise, particules scintillantes, cristaux de **Verre Aero** et **Fleurs de rosée**.
Dépendance : [TerraBlender](https://modrinth.com/mod/terrablender) (Forge, 3.0.1.x).

## Construire le .jar (en ligne, sans rien installer)
Pousse ce dossier sur GitHub : l'onglet Actions fabrique le jar automatiquement (fichier `.github/workflows/build.yml`).

## Construire le .jar en local (optionnel)
1. Java 17 installé.
2. Copie dans ce dossier `gradlew`, `gradlew.bat` et le dossier `gradle/` depuis le MDK Forge 1.20.1
   (https://files.minecraftforge.net, "Mdk" de la 1.20.1-47.3.0), ou lance `gradle wrapper --gradle-version 8.1.1`.
3. `./gradlew build`  →  le jar est dans `build/libs/frutigeraero-1.0.0.jar`
4. Tester : `./gradlew runClient` (crée un monde, `/locate biome frutigeraero:aero_meadow`).

## Publier sur Modrinth
- Créer le projet (type **Mod**), côtés Client + Serveur : required des deux côtés.
- Version : loader **Forge**, jeu **1.20.1**, fichier `build/libs/frutigeraero-1.0.0.jar` (pas `-sources`).
- Dépendance : **TerraBlender** (required).
- Licence : MIT. Icône : `src/main/resources/logo.png`.

## Personnaliser
- Fréquence du biome : poids dans `FrutigerAero.java` (`new AeroRegion(..., 3)`).
- Biomes remplacés : `AeroRegion.java` (`replaceBiome(Biomes.PLAINS, ...)`).
- Couleurs / mobs / features : `data/frutigeraero/worldgen/biome/aero_meadow.json`.
