
package org.sebsy.calc;

import java.util.Scanner;

public class Calculatrice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;

        do {
            System.out.print("Premier nombre ou quitter : ");

            if (scanner.hasNextDouble()) {
                double nombre1 = scanner.nextDouble();

                System.out.print("Opérateur : ");
                char operateur = scanner.next().charAt(0);

                System.out.print("Second nombre : ");
                double nombre2 = scanner.nextDouble();

                double resultat = switch (operateur) {
                    case '+' -> nombre1 + nombre2;
                    case '-' -> nombre1 - nombre2;
                    case '*' -> nombre1 * nombre2;
                    case '/' -> nombre2 != 0 ? nombre1 / nombre2 : 0;
                    default -> 0;
                };

                if (operateur == '/' && nombre2 == 0) {
                    System.out.println("Division impossible");
                } else {
                    System.out.println("Résultat = " + resultat);
                }

            } else {
                String saisie = scanner.next();

                if (saisie.equals("quitter")) {
                    continuer = false;
                }
            }

        } while (continuer);

        System.out.println("Au revoir.");
        scanner.close();
    }
}
