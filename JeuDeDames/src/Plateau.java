// Le plateau de jeu : une grille de 8x8 cases
public class Plateau {

    private Case[][] cases; // Le tableau de cases

    // Constructeur : crée et initialise le plateau
    public Plateau() {
        cases = new Case[8][8];
        initialiser();
    }

    // Place les cases et les pièces en position de départ
    private void initialiser() {

        // Créer toutes les cases du plateau
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                cases[i][j] = new Case(i, j);
            }
        }

        // Placer les pions NOIRS en haut du plateau (lignes 0, 1, 2)
        // Les pièces se placent uniquement sur les cases sombres : (i + j) % 2 != 0
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 8; j++) {
                if ((i + j) % 2 != 0) {
                    cases[i][j].setPiece(new Pion("noir"));
                }
            }
        }

        // Placer les pions BLANCS en bas du plateau (lignes 5, 6, 7)
        for (int i = 5; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if ((i + j) % 2 != 0) {
                    cases[i][j].setPiece(new Pion("blanc"));
                }
            }
        }
    }

    // Retourne une case à la position donnée
    public Case getCase(int ligne, int colonne) {
        return cases[ligne][colonne];
    }

    // Compte le nombre de pièces restantes d'une couleur
    public int compterPieces(String couleur) {
        int compteur = 0;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Piece p = cases[i][j].getPiece();
                if (p != null && p.getCouleur().equals(couleur)) {
                    compteur++;
                }
            }
        }
        return compteur;
    }
}
