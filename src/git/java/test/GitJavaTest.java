/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package git.java.test;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author pauli
 */
public class GitJavaTest {



 
 
    /**
     * @param args the command line arguments
     */


    public static void main(String[] args) {

        Scanner clavier = new Scanner(System.in);
        Random hasard = new Random();

        int mystere = hasard.nextInt(100) + 1;
        int nombre = 0;
        int essais = 0;

        System.out.println("Bienvenue dans le jeu !");
        System.out.println("Devine le nombre entre 1 et 100.");
        System.out.println("Tu as 10 essais.");
    
        while (nombre != mystere && essais < 10) {

            System.out.print("Entre un nombre : ");
            nombre = clavier.nextInt();
            essais++;

            if (nombre < mystere) {
                System.out.println("C'est plus grand !");
                } else if (nombre > mystere) {
                    System.out.println("C'est plus petit !");
                } else {
                    System.out.println("Bravo, tu as gagne !");
                    System.out.println("Nombre d'essais : " + essais);
                }}


 System.out.println("Essais restants : " + (10 - essais));
        

        if (nombre != mystere) {
            System.out.println("Perdu !");
            System.out.println("Le nombre etait : " + mystere);
        }

        clavier.close();
    }}