
package org.sebsy.calc;

public class BoucleInfinie {
    public static void main(String[] args) {
        //l'erreur vient du faite que le compteur ne se décrémente jamais,
        //il aurait fallaut décrémenter le compteur pour qu'un jour il soit égal à nombres[0]
        int[] nombres = {10, 20, 30, 40};
        int compteur = 41;

        do {
            for (int i = 0; i < nombres.length; i++) {
                compteur += 1;
                System.out.println(compteur);
            }
        } while (nombres[0] != compteur);
    }
}
