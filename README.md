# 🐍 Snake — Java SE

Le classique revisité en Java SE pur : boucle de jeu, gestion des collisions, logique de score. Pas de framework, pas de moteur de jeu — juste Java et la logique brute.

## Aperçu

Un Snake fonctionnel avec grille, pomme aléatoire, score en temps réel et écran de game over avec relance rapide.

## Stack

- **Java SE** (Swing / AWT pour l'affichage et les événements clavier)
- Aucune dépendance externe

## Fonctionnalités

- Déplacement du serpent aux flèches directionnelles
- Génération aléatoire des pommes
- Détection des collisions (bords + corps du serpent)
- Score affiché en temps réel
- Écran "Game Over" avec relance via la touche `Espace`

## Structure du projet

```
Snake/
├── src/
│   ├── SnakeGame.java   # Point d'entrée
│   ├── GameFrame.java   # Fenêtre de jeu (JFrame)
│   └── GamePanel.java   # Logique du jeu + rendu (JPanel)
└── Snake.iml
```

## Lancer le jeu

Prérequis : un JDK installé (Java 8+).

```bash
cd src
javac *.java
java SnakeGame
```

## Contrôles

| Touche | Action |
|--------|--------|
| ↑ ↓ ← → | Déplacer le serpent |
| Espace | Recommencer après un game over |

## Pistes d'amélioration

- Ajout d'une pause (touche `P`)
- Sauvegarde du meilleur score
- Augmentation progressive de la vitesse selon le score
