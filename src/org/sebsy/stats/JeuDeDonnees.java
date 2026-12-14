package org.sebsy.stats;

public class JeuDeDonnees {
    public static void main(String[] args) {
        int[] donnees = {1, 15, -3, 0, 8, 7, 4, -2, 28, 7, -1, 17, 2, 3, 0, 14, -4};
        int[] negatifs = {-3, -8, -1, -12};

        // Moyenne
        int somme = 0;
        for (int i = 0; i < donnees.length; i++) {
            somme = somme + donnees[i];
        }
        int moyenneInt = somme / donnees.length;
        double moyenneDouble = (double) somme / donnees.length;
        System.out.println("Moyenne en int : " + moyenneInt);
        System.out.println("Moyenne en double : " + moyenneDouble);

        // Maximum des négatifs
        int maxDepart0 = 0;
        int maxPremiere = negatifs[0];
        for (int i = 0; i < negatifs.length; i++) {
            if (negatifs[i] > maxDepart0) {
                maxDepart0 = negatifs[i];
            }
            if (negatifs[i] > maxPremiere) {
                maxPremiere = negatifs[i];
            }
        }
        System.out.println("Max qui démarre à 0 : " + maxDepart0);
        System.out.println("Max qui démarre à la première case : " + maxPremiere);

        // Première position du 7
        int position = -1;
        for (int i = 0; i < donnees.length; i++) {
            if (donnees[i] == 7) {
                position = i;
                break;
            }
        }
        System.out.println("Position du 7 : " + position);
    }
}
