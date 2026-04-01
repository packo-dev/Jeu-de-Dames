// Représente un joueur humain
public class Joueur {

    private String nom;     // Nom du joueur (ex : "Joueur 1")
    private String couleur; // Couleur des pièces du joueur : "blanc" ou "noir"

    // Constructeur
    public Joueur(String nom, String couleur) {
        this.nom = nom;
        this.couleur = couleur;
    }

    // --- Getters ---
    public String getNom() {
        return nom;
    }

    public String getCouleur() {
        return couleur;
    }
}
