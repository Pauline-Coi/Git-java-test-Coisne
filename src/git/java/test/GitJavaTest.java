/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package git.java.test;

import java.util.Scanner;

/**
 *
 * @author pauli
 */
public class GitJavaTest {

 
/**
 *
 * @author emili
 */

 
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
 
        //Initialisation des variables
        String pseudo1;                                //Pseudo du joueur
        String pseudo2;
 
        Scanner sc = new Scanner(System.in);
        
        // Choix du mode de jeu
        System.out.println("Voulez-vous jouer contre l'ordinateur ? 1 = oui, 2 = non (deux joueurs humains)");
        String mode = sc.nextLine().trim();
        while (!mode.equals("1") && !mode.equals("2")) {
            System.out.println("Erreur, tapez 1 ou 2 : ");
            mode = sc.nextLine().trim();
        }
        boolean contreIA = mode.equals("1");
    }
    
}
