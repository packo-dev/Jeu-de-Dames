// Un pion classique - hérite de Piece
// Il se déplace uniquement vers l'avant en diagonale
public class Pion extends Piece {

    // Constructeur : appelle le constructeur de la classe mère
    public Pion(String couleur) {
        super(couleur);
    }

    // Retourne le symbole du pion selon sa couleur
    @Override
    public String getSymbole() {
        if (couleur.equals("blanc")) {
            return "B"; // Pion blanc
        } else {
            return "N"; // Pion noir
        }
    }
}
