import java.util.ArrayList;

// Classe principale qui gère toute la logique du jeu
// Elle gère les joueurs, les tours, les déplacements et les conditions de victoire
public class Jeu {

    private Plateau plateau;
    private Joueur joueur1;
    private Joueur joueur2;
    private Joueur joueurActuel;             // Le joueur dont c'est le tour
    private ArrayList<String> historique;    // Historique de tous les coups joués
    private String dernierCoup;              // Le dernier coup joué (pour l'affichage)

    // Constructeur : initialise une nouvelle partie
    public Jeu() {
        plateau = new Plateau();
        joueur1 = new Joueur("Joueur 1 (Noir)", "noir");
        joueur2 = new Joueur("Joueur 2 (Blanc)", "blanc");
        joueurActuel = joueur1; // Les noirs commencent toujours
        historique = new ArrayList<>();
        dernierCoup = "";
    }

    // Tente de déplacer une pièce d'une case vers une autre
    // Retourne true si le déplacement est valide, false sinon
    public boolean deplacer(int ligneDepart, int colonneDepart, int ligneArrivee, int colonneArrivee) {

        // Vérifier que les cases d'arrivée sont bien dans le plateau
        if (ligneArrivee < 0 || ligneArrivee >= 8 || colonneArrivee < 0 || colonneArrivee >= 8) {
            return false;
        }

        Case caseDepart = plateau.getCase(ligneDepart, colonneDepart);
        Case caseArrivee = plateau.getCase(ligneArrivee, colonneArrivee);

        // La case de départ doit contenir une pièce du joueur actuel
        if (caseDepart.estVide()) return false;
        if (!caseDepart.getPiece().getCouleur().equals(joueurActuel.getCouleur())) return false;

        // La case d'arrivée doit être vide
        if (!caseArrivee.estVide()) return false;

        Piece piece = caseDepart.getPiece();
        int dLigne = ligneArrivee - ligneDepart;      // Différence de lignes (signée)
        int dColonne = colonneArrivee - colonneDepart; // Différence de colonnes (signée)

        boolean mouvementValide = false;
        boolean capture = false;
        Case caseCapturer = null; // La case de la pièce à capturer

        // --- Logique pour la DAME ---
        if (piece instanceof Dame) {

            // La dame se déplace en diagonale : |dLigne| doit être égal à |dColonne|
            if (Math.abs(dLigne) != Math.abs(dColonne) || Math.abs(dLigne) == 0) {
                return false;
            }

            // Direction du déplacement (pas à pas)
            int stepL = dLigne > 0 ? 1 : -1;
            int stepC = dColonne > 0 ? 1 : -1;
            int nbAdverses = 0; // Nombre de pièces adverses rencontrées

            // Parcourir toutes les cases entre départ et arrivée
            for (int k = 1; k < Math.abs(dLigne); k++) {
                int l = ligneDepart + k * stepL;
                int c = colonneDepart + k * stepC;
                Case caseIntermediaire = plateau.getCase(l, c);

                if (!caseIntermediaire.estVide()) {
                    // Si c'est une pièce alliée, le chemin est bloqué
                    if (caseIntermediaire.getPiece().getCouleur().equals(joueurActuel.getCouleur())) {
                        return false;
                    }
                    // C'est une pièce adverse
                    nbAdverses++;
                    caseCapturer = caseIntermediaire;

                    // On ne peut pas sauter par-dessus plus d'une pièce
                    if (nbAdverses > 1) return false;
                }
            }

            mouvementValide = true;
            if (nbAdverses == 1) {
                capture = true; // Il y a une capture
            }

        // --- Logique pour le PION ---
        } else {

            // Le pion avance uniquement dans sa direction
            // Noir va vers le bas (direction +1), Blanc va vers le haut (direction -1)
            int direction = joueurActuel.getCouleur().equals("noir") ? 1 : -1;

            // Déplacement simple : 1 case en diagonale vers l'avant
            if (dLigne == direction && Math.abs(dColonne) == 1) {
                mouvementValide = true;
            }
            // Capture : 2 cases en diagonale (saut par-dessus une pièce adverse)
            else if (dLigne == 2 * direction && Math.abs(dColonne) == 2) {
                // La pièce capturée est entre le départ et l'arrivée
                int ligneCapture = ligneDepart + direction;
                int colonneCapture = colonneDepart + dColonne / 2;
                caseCapturer = plateau.getCase(ligneCapture, colonneCapture);

                // La case capturée doit avoir une pièce adverse
                if (!caseCapturer.estVide() &&
                    !caseCapturer.getPiece().getCouleur().equals(joueurActuel.getCouleur())) {
                    mouvementValide = true;
                    capture = true;
                }
            }
        }

        // Si le mouvement n'est pas valide, on arrête
        if (!mouvementValide) return false;

        // --- Effectuer le déplacement ---
        caseArrivee.setPiece(piece);   // Mettre la pièce sur la case d'arrivée
        caseDepart.setPiece(null);     // Vider la case de départ

        // Supprimer la pièce capturée
        if (capture && caseCapturer != null) {
            caseCapturer.setPiece(null);
        }

        // --- Promotion en dame ---
        // Un pion noir qui atteint la ligne 7 devient une dame
        if (piece instanceof Pion && joueurActuel.getCouleur().equals("noir") && ligneArrivee == 7) {
            caseArrivee.setPiece(new Dame("noir"));
        }
        // Un pion blanc qui atteint la ligne 0 devient une dame
        if (piece instanceof Pion && joueurActuel.getCouleur().equals("blanc") && ligneArrivee == 0) {
            caseArrivee.setPiece(new Dame("blanc"));
        }

        // --- Enregistrer le coup dans l'historique ---
        dernierCoup = joueurActuel.getNom()
                + " : (" + ligneDepart + "," + colonneDepart + ")"
                + " -> (" + ligneArrivee + "," + colonneArrivee + ")";
        if (capture) {
            dernierCoup += " [capture]";
        }
        historique.add(dernierCoup);

        // --- Passer au joueur suivant ---
        if (joueurActuel == joueur1) {
            joueurActuel = joueur2;
        } else {
            joueurActuel = joueur1;
        }

        return true;
    }

    // La partie est terminée quand un joueur n'a plus de pièces
    public boolean estTermine() {
        return plateau.compterPieces("blanc") == 0 || plateau.compterPieces("noir") == 0;
    }

    // Retourne le gagnant de la partie
    public Joueur getGagnant() {
        if (plateau.compterPieces("blanc") == 0) return joueur1; // Joueur 1 (Noir) a gagné
        if (plateau.compterPieces("noir") == 0) return joueur2;  // Joueur 2 (Blanc) a gagné
        return null;
    }

    // --- Getters ---
    public Plateau getPlateau() {
        return plateau;
    }

    public Joueur getJoueurActuel() {
        return joueurActuel;
    }

    public String getDernierCoup() {
        return dernierCoup;
    }

    public ArrayList<String> getHistorique() {
        return historique;
    }
}
