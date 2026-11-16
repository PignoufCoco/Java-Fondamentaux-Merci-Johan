
package org.sebsy.calc;

import java.util.Scanner;

public class Calculatrice {
    public static void main(String[] args) {

        // Scanner permet de lire les saisies au clavier.
        Scanner scanner = new Scanner(System.in);

        System.out.print("Premier nombre : ");
        // int permet de stocker un entier signé sur 32 bits, sans décimales.
        int nombre1 = scanner.nextInt();

        System.out.print("Second nombre : ");
        // int permet de stocker un entier sans partie décimale.
        int nombre2 = scanner.nextInt();
        // Consomme le retour à la ligne laissé par nextInt().
        scanner.nextLine();

        System.out.print("Opérateur : ");
        // char permet de stocker un seul caractère représentant l'opérateur.

        char operateur = scanner.nextLine().charAt(0);

        System.out.println("Opérateur demandé : " + operateur);

        System.out.println(nombre1 + " + " + nombre2 + " = " + (nombre1 + nombre2));
        System.out.println(nombre1 + " - " + nombre2 + " = " + (nombre1 - nombre2));
        System.out.println(nombre1 + " x " + nombre2 + " = " + (nombre1 * nombre2));

        System.out.println(nombre1 + " / " + nombre2 + " = " + (nombre2 != 0 ? nombre1 / nombre2 : 0));

        System.out.println(nombre1 + " % " + nombre2 + " = " + (nombre2 != 0 ? nombre1 % nombre2 : 0));

        System.out.println("Division réelle = " + ((double) nombre1 / nombre2));  System.out.println("Division impossible par zéro");


        scanner.close();
    }
}
