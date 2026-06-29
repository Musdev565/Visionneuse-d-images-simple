# Visionneuse d'Images

## Description
Visionneuse d'Images est une application Java simple permettant d'ouvrir et de visualiser des images sur votre ordinateur. Elle offre une interface utilisateur graphique épurée développée avec la bibliothèque Swing.

## Fonctionnalités
- Interface graphique intuitive.
- Ouverture d'images locales via un explorateur de fichiers standard.
- Affichage centré de l'image sélectionnée dans la fenêtre.
- Gestion des erreurs (par exemple, si le fichier sélectionné n'est pas une image valide).

## Prérequis
- Java Development Kit (JDK) 8 ou supérieur.

## Comment exécuter le projet
1. Clonez ce dépôt ou téléchargez le code source.
2. Ouvrez le projet dans votre environnement de développement (par exemple, NetBeans).
3. Compilez et exécutez le fichier `Main.java` situé dans le dossier `src/visionneuse`.
4. Une fenêtre s'ouvrira. Cliquez sur "Ouvrir une image" pour parcourir vos fichiers et choisir une image à afficher.

## Structure du projet
- `src/visionneuse/Main.java` : Le point d'entrée de l'application qui lance l'interface graphique.
- `src/visionneuse/FenetreVisionneuse.java` : Contient la logique de l'interface utilisateur, la configuration de la fenêtre, et la gestion des événements liés au choix de l'image.
