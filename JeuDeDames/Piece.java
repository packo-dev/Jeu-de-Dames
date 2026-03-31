// Classe de base (abstraite) pour toutes les pièces du jeu
// C'est la classe "mère" dont héritent Pion et Dame
public abstract class Piece {

    // La couleur de la pièce : "blanc" ou "noir"
    protected String couleur;

    // Constructeur : on donne une couleur à la pièce
    public Piece(String couleur) {
        this.couleur = couleur;
    }

    // Getter pour récupérer la couleur
    public String getCouleur() {
        return couleur;
    }

    // Méthode abstraite : chaque sous-classe doit définir son symbole
    public abstract String getSymbole();
}
