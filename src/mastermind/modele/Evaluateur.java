/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.Arrays;

/**
 *
 * @author claudia
 */
public class Evaluateur {
    
    public static Resultat evaluer(Combinaison secret, Combinaison proposition) {
        int[] resteSecret = new int[Combinaison.COULEURS.length()];
        int[] resteProposition = new int[Combinaison.COULEURS.length()];
        int bienPlaces = evaluerPremierPassage(secret, proposition, resteSecret, resteProposition);

        int malPlaces = 0;
        for (int c = 0; c < Combinaison.COULEURS.length(); c++) {
            malPlaces += Math.min(resteSecret[c], resteProposition[c]);
        }
        return new Resultat(bienPlaces, malPlaces);
    }

    static int evaluerPremierPassage(Combinaison secret, Combinaison proposition,
                                     int[] resteSecret, int[] resteProposition) {
        int bienPlaces = 0;
        for (int i = 0; i < 4; i++) {
            String s = secret.couleurA(i);
            String p = proposition.couleurA(i);
            if (s.equals(p)) {
                bienPlaces++;
            } else {
                resteSecret[Combinaison.COULEURS.indexOf(s)]++;
                resteProposition[Combinaison.COULEURS.indexOf(p)]++;
            }
        }
        return bienPlaces;
    }

    public static String diagnostic(Combinaison secret, Combinaison proposition) {
        int[] rs = new int[6];
        int[] rp = new int[6];
        int bp = evaluerPremierPassage(secret, proposition, rs, rp);
        return "BP=" + bp + " secret=" + Arrays.toString(rs) + " prop=" + Arrays.toString(rp);
    }
}