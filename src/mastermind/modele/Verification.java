/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.Random;
        
/**
 *
 * @author claudia
 */

public class Verification {
    public static void main(String[] args) {
        // Jalon 1 
        System.out.println(Combinaison.COULEURS.charAt(0));
        System.out.println(Combinaison.COULEURS.charAt(5));
        System.out.println(Combinaison.COULEURS.indexOf("B"));
        System.out.println(Combinaison.COULEURS.indexOf("M"));
        System.out.println(Combinaison.COULEURS.indexOf("X"));
        
        System.out.println(Combinaison.estValide("r b r v"));    
        System.out.println(Combinaison.estValide("RRRR"));       
        System.out.println(Combinaison.estValide("RBR"));        
        System.out.println(Combinaison.estValide("RBRVX"));      
        System.out.println(Combinaison.estValide("R ?RV"));   
        System.out.println(Combinaison.estValide(""));
        
        Combinaison c = new Combinaison(Combinaison.normaliser("r b r v"));
        for (int i = 0; i < 4; i++) {
            System.out.print(c.couleurA(i) + " ");
        }
        System.out.println(); 
        
        Combinaison t1 = Combinaison.tirer(new Random(12));
        Combinaison t2 = Combinaison.tirer(new Random(12));
        System.out.println(t1.getCode().equals(t2.getCode()));   
        System.out.println(Combinaison.estValide(t1.getCode()));
    }
}
