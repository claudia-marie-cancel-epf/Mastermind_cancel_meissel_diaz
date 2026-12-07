package mastermind.ihm;

import java.awt.GridLayout;
import javax.swing.Box;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import mastermind.modele.Combinaison;
import mastermind.modele.Partie;

public class FenetreJeu extends JFrame {

    // --- composants normalement générés par NetBeans (initComponents) ---
    private JPanel zonePlateau;
    private JPanel zoneCouleurs;
    private JPanel zoneBrouillon;
    private JLabel lblEtat;
    private JLabel lblSecret;
    private JButton btnRetirer;
    private JButton btnValider;
    private JButton btnRejouer;

    // --- attributs écrits à la main ---
    private final boolean demonstration;
    private Partie partie;
    private final StringBuilder brouillon = new StringBuilder();
    private final LigneGraphique[] lignes = new LigneGraphique[Partie.MAX_ESSAIS];
    private final PionGraphique[] apercu = new PionGraphique[4];
    private final JButton[] boutonsCouleur = new JButton[Combinaison.COULEURS.length()];

    public FenetreJeu() {
        this(false);
    }

    public FenetreJeu(boolean demonstration) {
        this.demonstration = demonstration;
        initComponents();
        construireComposants();
        nouvellePartie();
        pack();
        setLocationRelativeTo(null);
    }

    // Remplace le code généré par le Design de NetBeans.
    private void initComponents() {
        setTitle("Mastermind");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        zonePlateau = new JPanel();
        zoneCouleurs = new JPanel();
        zoneBrouillon = new JPanel();
        lblEtat = new JLabel("Essai 1 sur 10");
        lblSecret = new JLabel("Secret : ? ? ? ?");
        btnRetirer = new JButton("Retirer le dernier");
        btnValider = new JButton("Valider");
        btnRejouer = new JButton("Rejouer");

        btnRetirer.addActionListener(e -> retirer());
        btnValider.addActionListener(e -> valider());
        btnRejouer.addActionListener(e -> nouvellePartie());

        zonePlateau.setPreferredSize(new java.awt.Dimension(470, 450));

        JPanel droite = new JPanel();
        droite.setLayout(new BoxLayout(droite, BoxLayout.Y_AXIS));
        droite.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        droite.add(lblEtat);
        droite.add(lblSecret);
        droite.add(Box.createVerticalStrut(10));
        droite.add(new JLabel("Couleurs"));
        zoneCouleurs.setPreferredSize(new java.awt.Dimension(280, 80));
        droite.add(zoneCouleurs);
        droite.add(Box.createVerticalStrut(10));
        droite.add(new JLabel("Proposition en préparation"));
        zoneBrouillon.setPreferredSize(new java.awt.Dimension(280, 40));
        droite.add(zoneBrouillon);
        droite.add(Box.createVerticalStrut(10));
        droite.add(btnRetirer);
        droite.add(btnValider);
        droite.add(btnRejouer);

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(zonePlateau, java.awt.BorderLayout.WEST);
        getContentPane().add(droite, java.awt.BorderLayout.CENTER);
    }

    private void construireComposants() {
        zonePlateau.setLayout(new GridLayout(lignes.length + 1, 1, 0, 3));
        JPanel entete = new JPanel(new GridLayout(1, 7, 4, 0));
        for (String titre : new String[]{"Essai", "P1", "P2", "P3", "P4", "BP", "MP"})
            entete.add(new JLabel(titre, SwingConstants.CENTER));
        zonePlateau.add(entete);
        for (int i = 0; i < lignes.length; i++) {
            lignes[i] = new LigneGraphique(i + 1);
            zonePlateau.add(lignes[i]);
        }

        zoneBrouillon.setLayout(new GridLayout(1, 4, 3, 0));
        for (int i = 0; i < apercu.length; i++) {
            apercu[i] = new PionGraphique();
            zoneBrouillon.add(apercu[i]);
        }

        zoneCouleurs.setLayout(new GridLayout(2, 3, 3, 3));
        for (int i = 0; i < boutonsCouleur.length; i++) {
            final String code = String.valueOf(Combinaison.COULEURS.charAt(i));
            JButton bouton = new JButton(code);
            bouton.setBackground(PionGraphique.fond(code));
            bouton.setForeground(PionGraphique.encre(code));
            bouton.setOpaque(true);
            bouton.addActionListener(e -> ajouter(code));
            boutonsCouleur[i] = bouton;
            zoneCouleurs.add(bouton);
        }
    }

    private void actualiser() {
        int n = partie.getNombreEssais();
        boolean fini = partie.estTerminee();
        for (int i = 0; i < lignes.length; i++) {
            lignes[i].afficher(i < n ? partie.getEssai(i) : null);
        }
        for (int i = 0; i < apercu.length; i++) {
            String code = i < brouillon.length()
                    ? brouillon.substring(i, i + 1) : "";
            apercu[i].afficher(code);
        }
        for (JButton bouton : boutonsCouleur)
            bouton.setEnabled(!fini && brouillon.length() < 4);
        btnRetirer.setEnabled(!fini && brouillon.length() > 0);
        btnValider.setEnabled(!fini && brouillon.length() == 4);
        btnRejouer.setEnabled(fini);
        lblSecret.setText("Secret : " + partie.getSecretRevele());
        if (!fini)
            lblEtat.setText("Essai " + (n + 1) + " sur " + Partie.MAX_ESSAIS);
        else if ("gagnee".equals(partie.getEtat()))
            lblEtat.setText("Victoire en " + n + " essai(s)");
        else
            lblEtat.setText("Perdu en " + n + " essais");
    }

    private void ajouter(String code) {
        if (partie.estTerminee() || brouillon.length() >= 4) return;
        brouillon.append(code);
        actualiser();
    }

    private void retirer() {
        if (partie.estTerminee() || brouillon.length() == 0) return;
        brouillon.deleteCharAt(brouillon.length() - 1);
        actualiser();
    }

    private void valider() {
        if (partie.proposer(brouillon.toString())) brouillon.setLength(0);
        actualiser();
    }

    private void nouvellePartie() {
        Combinaison secret = demonstration ? new Combinaison("RBRV")
                : Combinaison.tirer(new java.util.Random());
        partie = new Partie(secret);
        brouillon.setLength(0);
        actualiser();
    }
}