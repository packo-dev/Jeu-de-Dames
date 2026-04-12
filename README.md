# Jeu de Dames - Java

Projet de programmation B1 - Jeu de dames pour 2 joueurs en Java avec interface graphique Swing.

---

## Equipe

| Nom | Prenom |
|-----|--------|
| Brossier | Ethan |
| yakut | elif|
antoine massouh

---

## Installation

### Prerequis

- Java JDK 17 ou superieur installe sur votre machine

Verifier que Java est bien installe :
```bash
java -version
```

### Compilation

**Sur Windows :**
```bash
cd JeuDeDames
compile.bat
```

**Sur Linux / Mac :**
```bash
cd JeuDeDames
chmod +x compile.sh
./compile.sh
```

### Lancement

**Sur Windows :**
```bash
run.bat
```

**Sur Linux / Mac :**
```bash
./run.sh
```

---

## Regles du jeu

- Le **Joueur 1** joue avec les pieces **Noires** (en haut du plateau)
- Le **Joueur 2** joue avec les pieces **Blanches** (en bas du plateau)
- Les pions se deplacent en **diagonale vers l'avant** d'une case a la fois
- Pour **capturer** une piece adverse, on saute par-dessus elle (2 cases en diagonale)
- Un pion qui atteint le bord oppose est **promu en dame**
- La **dame** peut se deplacer en diagonale dans **toutes les directions** sur plusieurs cases
- Le joueur qui **n'a plus de pieces** a perdu

## Comment jouer

1. Cliquez sur une de vos pieces pour la **selectionner** (elle devient jaune)
2. Cliquez sur la **case de destination** pour effectuer le deplacement
3. Si le deplacement est invalide, un message d'erreur s'affiche
4. L'**historique des coups** joues est affiche sur le cote droit
5. Cliquez sur **Nouvelle Partie** pour recommencer

---

## Architecture du projet (MVC)

```
JeuDeDames/
├── src/
│   ├── Piece.java               # Classe abstraite de base (modele)
│   ├── Pion.java                # Herite de Piece - pion classique (modele)
│   ├── Dame.java                # Herite de Piece - dame promue (modele)
│   ├── Case.java                # Une case du plateau (modele)
│   ├── Plateau.java             # Le plateau 8x8 avec les pieces (modele)
│   ├── Joueur.java              # Un joueur humain (modele)
│   ├── Jeu.java                 # Logique du jeu + historique ArrayList (controleur)
│   └── InterfaceGraphique.java  # Interface Swing, affichage et clics (vue)
├── out/                         # Fichiers compiles (.class)
├── compile.bat                  # Script de compilation Windows
├── compile.sh                   # Script de compilation Linux/Mac
├── run.bat                      # Script de lancement Windows
└── run.sh                       # Script de lancement Linux/Mac
```

### Concepts POO utilises

| Concept | Ou dans le code |
|---------|----------------|
| **Encapsulation** | Tous les attributs sont `private`, acces via getters/setters |
| **Heritage** | `Pion` et `Dame` heritent de `Piece` |
| **Polymorphisme** | `getSymbole()` est redefinie dans chaque sous-classe |
| **Abstraction** | `Piece` est une classe abstraite |
| **Collections** | `ArrayList<String>` pour l'historique des coups dans `Jeu.java` |

---

## Justification du choix de l'interface graphique : Swing

Apres avoir compare les frameworks graphiques disponibles en Java, nous avons choisi **Swing**.

| Framework | Avantages | Inconvenients |
|-----------|-----------|---------------|
| **Swing** | Integre au JDK, documentation abondante, simple a apprendre | Visuellement vieillissant |
| JavaFX | Plus moderne, supporte CSS et animations | Installation separee depuis Java 11, plus complexe |
| Compose for Desktop | Tres moderne (Kotlin Multiplatform) | Necessite Kotlin, courbe d'apprentissage elevee |

**Pourquoi Swing ?**
- **Aucune installation supplementaire** : Swing est inclus directement dans le JDK
- **Documentation officielle Oracle** tres complète et accessible
- Les composants (`JFrame`, `JButton`, `JPanel`, `JTextArea`) sont **faciles a comprendre** pour des debutants
- **Nombreux tutoriels** disponibles en ligne
- Parfaitement adapte a un projet scolaire de 1ere annee

---

## Apercu

Le plateau est compose de 64 cases (8x8) avec les cases claires (beige) et sombres (marron).

Symboles utilises :
- `N` = Pion Noir
- `B` = Pion Blanc
- `DN` = Dame Noire
- `DB` = Dame Blanche

La piece selectionnee s'affiche en **jaune**. L'historique des coups est visible en temps reel sur la droite de la fenetre.
