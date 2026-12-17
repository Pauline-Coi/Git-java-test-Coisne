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
public class JeuMystere {

    public static void main(String[] args) {

        Scanner clavier = new Scanner(System.in);
        Random hasard = new Random();

        int mystere = hasard.nextInt(100) + 1;
        int nombre = 0;
        int essais = 0;

        System.out.println("Bienvenue dans le jeu !");
        System.out.println("Devine le nombre entre 1 et 100.");
        System.out.println("Tu as 10 essais.");
    }}}
