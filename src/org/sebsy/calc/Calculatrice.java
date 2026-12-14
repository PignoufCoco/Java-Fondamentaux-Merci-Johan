package org.sebsy.calc;

import java.util.Scanner;

public class Calculatrice {
    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);
        while (menu(clavier)) {
        }
        System.out.println("Au revoir.");
        clavier.close();
    }

    // Affiche, lit, et renvoie true tant qu'on continue
    static boolean menu(Scanner clavier) {
        System.out.print("Premier nombre ou quitter : ");

        if (!clavier.hasNextDouble()) {
            String saisie = clavier.next();
            return !saisie.equals("quitter");
        }

        double nombre1 = clavier.nextDouble();

        System.out.print("Opérateur : ");
        char operateur = clavier.next().charAt(0);

        System.out.print("Second nombre : ");
        double nombre2 = clavier.nextDouble();

        if (operateur == '/' && nombre2 == 0) {
            System.out.println("Division impossible");
        } else {
            afficher(calculer(nombre1, operateur, nombre2));
        }
        return true;
    }

    // Ne fait que calculer : pas de Scanner, pas d'affichage
    static double calculer(double a, char op, double b) {
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> b != 0 ? a / b : 0;
            default -> 0;
        };
    }

    static void afficher(double resultat) {
        System.out.println("Résultat = " + resultat);
    }
}
