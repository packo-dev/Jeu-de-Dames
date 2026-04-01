// Une dame - hérite de Piece
// C'est un pion qui a été promu en arrivant au bout du plateau
// Elle peut se déplacer en diagonale dans toutes les directions
public class Dame extends Piece {

    // Constructeur : appelle le constructeur de la classe mère
    public Dame(String couleur) {
        super(couleur);
    }

    // Retourne le symbole de la dame selon sa couleur
    @Override
    public String getSymbole() {
        if (couleur.equals("blanc")) {
            return "DB"; // Dame blanche
        } else {
            return "DN"; // Dame noire
        }
    }
}
