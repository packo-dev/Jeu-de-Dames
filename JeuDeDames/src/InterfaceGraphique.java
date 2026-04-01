import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Interface graphique du jeu de dames - réalisée avec Swing
// Cette classe gère l'affichage et les interactions avec le joueur
public class InterfaceGraphique extends JFrame {

    private Jeu jeu;                        // La logique du jeu
    private JButton[][] boutons;            // Les 64 boutons du plateau (8x8)
    private JTextArea zoneHistorique;       // Zone de texte pour l'historique
    private JLabel labelTour;               // Indique à qui c'est le tour
    private JLabel labelScore;             // Affiche le nombre de pièces restantes

    // Position de la pièce actuellement sélectionnée (-1 si aucune)
    private int ligneSelectionnee = -1;
    private int colonneSelectionnee = -1;

    // Constructeur : crée la fenêtre et tous ses composants
    public InterfaceGraphique() {
        jeu = new Jeu();
        boutons = new JButton[8][8];

        // --- Configuration de la fenêtre principale ---
        setTitle("Jeu de Dames");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        // --- Création du plateau (grille 8x8) ---
        JPanel panelPlateau = new JPanel(new GridLayout(8, 8));
        panelPlateau.setPreferredSize(new Dimension(560, 560));

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                boutons[i][j] = new JButton();
                boutons[i][j].setFont(new Font("Arial", Font.BOLD, 18));
                boutons[i][j].setOpaque(true);
                boutons[i][j].setBorderPainted(true);
                boutons[i][j].setFocusPainted(false);

                // Utiliser des variables finales pour le listener
                final int ligne = i;
                final int colonne = j;
                boutons[i][j].addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        cliquerCase(ligne, colonne);
                    }
                });

                panelPlateau.add(boutons[i][j]);
            }
        }

        // --- Création du panel droit (infos + historique) ---
        JPanel panelDroit = new JPanel(new BorderLayout());
        panelDroit.setPreferredSize(new Dimension(220, 560));
        panelDroit.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Label indiquant le tour du joueur
        labelTour = new JLabel("Tour : " + jeu.getJoueurActuel().getNom(), SwingConstants.CENTER);
        labelTour.setFont(new Font("Arial", Font.BOLD, 13));
        labelTour.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));

        // Label affichant le score (nombre de pièces)
        labelScore = new JLabel(getTexteScore(), SwingConstants.CENTER);
        labelScore.setFont(new Font("Arial", Font.PLAIN, 12));
        labelScore.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        // Zone de texte pour l'historique des coups
        zoneHistorique = new JTextArea();
        zoneHistorique.setEditable(false);
        zoneHistorique.setFont(new Font("Monospaced", Font.PLAIN, 11));
        JScrollPane scrollPane = new JScrollPane(zoneHistorique);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Historique des coups"));

        // Bouton pour recommencer une nouvelle partie
        JButton boutonNouvellePartie = new JButton("Nouvelle Partie");
        boutonNouvellePartie.setFont(new Font("Arial", Font.BOLD, 12));
        boutonNouvellePartie.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nouvellePartie();
            }
        });

        // Légende des pièces
        JPanel panelLegende = new JPanel(new GridLayout(4, 1));
        panelLegende.setBorder(BorderFactory.createTitledBorder("Legende"));
        panelLegende.add(new JLabel("  N  = Pion Noir"));
        panelLegende.add(new JLabel("  B  = Pion Blanc"));
        panelLegende.add(new JLabel("  DN = Dame Noire"));
        panelLegende.add(new JLabel("  DB = Dame Blanche"));

        // Panel pour les labels en haut
        JPanel panelHaut = new JPanel(new BorderLayout());
        panelHaut.add(labelTour, BorderLayout.NORTH);
        panelHaut.add(labelScore, BorderLayout.CENTER);
        panelHaut.add(panelLegende, BorderLayout.SOUTH);

        // Assembler le panel droit
        panelDroit.add(panelHaut, BorderLayout.NORTH);
        panelDroit.add(scrollPane, BorderLayout.CENTER);
        panelDroit.add(boutonNouvellePartie, BorderLayout.SOUTH);

        // --- Ajouter les panels à la fenêtre ---
        add(panelPlateau, BorderLayout.CENTER);
        add(panelDroit, BorderLayout.EAST);

        // --- Afficher le plateau de départ ---
        afficherPlateau();

        pack();
        setLocationRelativeTo(null); // Centrer la fenêtre à l'écran
        setVisible(true);
    }

    // Gère le clic sur une case du plateau
    private void cliquerCase(int ligne, int colonne) {
        Case caseCliquee = jeu.getPlateau().getCase(ligne, colonne);

        if (ligneSelectionnee == -1) {
            // Etape 1 : aucune pièce n'est sélectionnée
            // On vérifie si le joueur clique sur une de ses propres pièces
            if (!caseCliquee.estVide() &&
                caseCliquee.getPiece().getCouleur().equals(jeu.getJoueurActuel().getCouleur())) {

                ligneSelectionnee = ligne;
                colonneSelectionnee = colonne;

                // Mettre en jaune la case sélectionnée
                afficherPlateau();
                boutons[ligne][colonne].setBackground(Color.YELLOW);
            }

        } else {
            // Etape 2 : une pièce est déjà sélectionnée

            // Si le joueur clique sur une autre de ses pièces : re-sélectionner
            if (!caseCliquee.estVide() &&
                caseCliquee.getPiece().getCouleur().equals(jeu.getJoueurActuel().getCouleur())) {

                ligneSelectionnee = ligne;
                colonneSelectionnee = colonne;
                afficherPlateau();
                boutons[ligne][colonne].setBackground(Color.YELLOW);
                return;
            }

            // Sinon, tenter le déplacement vers la case cliquée
            boolean deplacementOk = jeu.deplacer(ligneSelectionnee, colonneSelectionnee, ligne, colonne);

            // Réinitialiser la sélection dans tous les cas
            ligneSelectionnee = -1;
            colonneSelectionnee = -1;

            if (deplacementOk) {
                // Mettre à jour l'interface après un déplacement réussi
                afficherPlateau();
                labelTour.setText("Tour : " + jeu.getJoueurActuel().getNom());
                labelScore.setText(getTexteScore());
                zoneHistorique.append(jeu.getDernierCoup() + "\n");

                // Vérifier si la partie est terminée
                if (jeu.estTermine()) {
                    String message = "Bravo ! " + jeu.getGagnant().getNom() + " a gagne la partie !";
                    JOptionPane.showMessageDialog(this, message, "Fin de la partie", JOptionPane.INFORMATION_MESSAGE);
                }

            } else {
                // Mouvement invalide : on remet l'affichage normal
                afficherPlateau();
                JOptionPane.showMessageDialog(this,
                    "Ce mouvement est invalide !\nVeuillez reessayer.",
                    "Mouvement invalide",
                    JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    // Met à jour l'affichage de toutes les cases du plateau
    private void afficherPlateau() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Case caseActuelle = jeu.getPlateau().getCase(i, j);

                // Couleur de fond de la case (comme un échiquier)
                if ((i + j) % 2 == 0) {
                    // Case claire (beige)
                    boutons[i][j].setBackground(new Color(240, 217, 181));
                } else {
                    // Case sombre (marron)
                    boutons[i][j].setBackground(new Color(101, 67, 33));
                }

                // Afficher la pièce sur la case (ou rien si vide)
                if (!caseActuelle.estVide()) {
                    Piece piece = caseActuelle.getPiece();
                    boutons[i][j].setText(piece.getSymbole());

                    // Couleur du texte selon la couleur de la pièce
                    if (piece.getCouleur().equals("blanc")) {
                        boutons[i][j].setForeground(Color.WHITE);
                    } else {
                        boutons[i][j].setForeground(Color.BLACK);
                    }
                } else {
                    boutons[i][j].setText(""); // Case vide
                }
            }
        }
    }

    // Retourne un texte affichant le nombre de pièces de chaque joueur
    private String getTexteScore() {
        int noir = jeu.getPlateau().compterPieces("noir");
        int blanc = jeu.getPlateau().compterPieces("blanc");
        return "<html>Noir : " + noir + " pieces &nbsp;&nbsp; Blanc : " + blanc + " pieces</html>";
    }

    // Recommence une nouvelle partie
    private void nouvellePartie() {
        jeu = new Jeu();
        ligneSelectionnee = -1;
        colonneSelectionnee = -1;
        zoneHistorique.setText(""); // Vider l'historique
        labelTour.setText("Tour : " + jeu.getJoueurActuel().getNom());
        labelScore.setText(getTexteScore());
        afficherPlateau();
    }

    // Point d'entrée du programme
    public static void main(String[] args) {
        // Lancer l'interface graphique dans le thread dédié à Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new InterfaceGraphique();
            }
        });
    }
}
