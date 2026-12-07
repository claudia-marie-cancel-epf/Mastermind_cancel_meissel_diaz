package mastermind.console;

import mastermind.modele.*;
import java.util.Random;
import java.util.Scanner;
import mastermind.modele.*;

public class MainConsole {

    public static void afficherLigne(int numero, Essai essai) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%5d   ", numero));
        if (essai == null) {
            sb.append(". . . .   -    -");
        } else {
            for (int i = 0; i < 4; i++) {
                sb.append(essai.getProposition().couleurA(i)).append(' ');
            }
            sb.append(String.format("  %d    %d",
                    essai.getResultat().getBienPlaces(),
                    essai.getResultat().getMalPlaces()));
        }
        System.out.println(sb);
    }

    public static void afficherPlateau(Partie partie) {
        System.out.println();
        System.out.println("Essai  Proposition  BP   MP");
        for (int i = 0; i < Partie.MAX_ESSAIS; i++) {
            afficherLigne(i + 1, i < partie.getNombreEssais() ? partie.getEssai(i) : null);
        }
    }

    public static void main(String[] args) {
        boolean demo = false;
        for (String a : args) {
            if (a.equals("-demo") || a.equals("–demo")) {
                demo = true;
            }
        }
        Partie partie = new Partie(demo ? new Combinaison("RBRV")
                                        : Combinaison.tirer(new Random()));
        Scanner clavier = new Scanner(System.in);

        while (true) {
            afficherPlateau(partie);
            System.out.println("Essais utilisés : " + partie.getNombreEssais()
                    + " sur " + Partie.MAX_ESSAIS);
            if (partie.estTerminee()) {
                if (partie.getEtat().equals("gagnee")) {
                    System.out.println("Victoire en " + partie.getNombreEssais() + " essai(s) !");
                } else {
                    System.out.println("Perdu.");
                }
                System.out.println("Secret : " + partie.getSecretRevele());
                break;
            }
            System.out.println("Couleurs : R B V J O M");
            System.out.print("Votre proposition (4 couleurs) : ");
            if (!clavier.hasNextLine()) {
                System.out.println();
                break;
            }
            String saisie = clavier.nextLine();
            if (!partie.proposer(saisie)) {
                System.out.println("Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }
    }
}