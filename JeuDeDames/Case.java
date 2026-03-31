// Représente une case du plateau de jeu
// Une case peut être vide ou contenir une pièce
public class Case {

    private int ligne;    // Numéro de ligne (0 à 7)
    private int colonne;  // Numéro de colonne (0 à 7)
    private Piece piece;  // La pièce sur cette case (null si vide)

    // Constructeur : crée une case vide à la position donnée
    public Case(int ligne, int colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
        this.piece = null; // Vide au départ
    }

    // Vérifie si la case est vide
    public boolean estVide() {
        return piece == null;
    }

    // --- Getters ---
    public int getLigne() {
        return ligne;
    }

    public int getColonne() {
        return colonne;
    }

    public Piece getPiece() {
        return piece;
    }

    // --- Setter ---
    public void setPiece(Piece piece) {
        this.piece = piece;
    }
}
