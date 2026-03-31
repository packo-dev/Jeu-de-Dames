# Jeu de Dames en Java

Projet de programmation Java - Jeu de dames pour 2 joueurs.

## Equipe

- Ethan Brossier

## Installation et lancement

### Prérequis
- Java JDK 17 ou supérieur installé

### Compilation

Ouvrez un terminal dans le dossier `JeuDeDames/` et exécutez :

```bash
cd JeuDeDames
javac *.java
```

### Lancement

```bash
java InterfaceGraphique
```

## Règles du jeu

- Le **Joueur 1** joue avec les pièces **Noires** (en haut du plateau).
- Le **Joueur 2** joue avec les pièces **Blanches** (en bas du plateau).
- Les pions se déplacent en **diagonale vers l'avant** d'une case.
- Pour **capturer** une pièce adverse, on saute par-dessus elle (2 cases en diagonale).
- Un pion qui atteint le bord opposé est **promu en dame**.
- La **dame** peut se déplacer en diagonale dans **toutes les directions** sur plusieurs cases.
- Le joueur qui n'a plus de pièces a **perdu**.

## Comment jouer

1. Cliquez sur une de vos pièces pour la sélectionner (elle devient jaune).
2. Cliquez sur la case de destination pour effectuer le déplacement.
3. L'historique des coups est affiché sur la droite.

## Architecture du projet (MVC)

```
JeuDeDames/
├── Piece.java              # Classe abstraite de base (modèle)
├── Pion.java               # Hérite de Piece - pion classique (modèle)
├── Dame.java               # Hérite de Piece - dame promue (modèle)
├── Case.java               # Une case du plateau (modèle)
├── Plateau.java            # Le plateau 8x8 (modèle)
├── Joueur.java             # Un joueur humain (modèle)
├── Jeu.java                # Logique du jeu, historique ArrayList (modèle + contrôleur)
└── InterfaceGraphique.java # Interface Swing, affichage et événements (vue + contrôleur)
```

## Justification du choix de l'interface graphique : Swing

Après comparaison des frameworks graphiques Java disponibles, nous avons choisi **Swing** pour les raisons suivantes :

| Framework | Avantages | Inconvénients |
|-----------|-----------|---------------|
| **Swing** | Intégré au JDK (aucune dépendance), documentation abondante, simple à apprendre | Visuellement vieillissant |
| JavaFX | Plus moderne, CSS, animations | Installation séparée depuis Java 11, courbe d'apprentissage plus élevée |
| Compose for Desktop | Très moderne (Kotlin) | Nécessite Kotlin, complexe pour débutants |

**Swing** est le choix idéal pour un projet de 1ère année car :
- Il est **inclus dans le JDK** : aucune installation ou dépendance supplémentaire.
- La **documentation officielle Oracle** est très complète.
- Les composants (`JFrame`, `JButton`, `JPanel`) sont **faciles à comprendre**.
- De nombreux **exemples et tutoriels** sont disponibles en ligne.

## Aperçu

Le plateau est affiché en 8x8 avec les cases claires (beige) et sombres (marron).
Les pièces sont représentées par leur symbole : `N` (pion noir), `B` (pion blanc), `DN` (dame noire), `DB` (dame blanche).
L'historique des coups est visible sur le côté droit de la fenêtre.
