package org.sebsy.stats;

public class Stats {
    static int somme(int[] tab) {
        int somme = 0;
        for (int i = 0; i < tab.length; i++) {
            somme = somme + tab[i];
        }
        return somme;
    }

    // moyenne appelle somme, et on passe en double pour ne pas perdre les décimales
    static double moyenne(int[] tab) {
        return (double) somme(tab) / tab.length;
    }

    // Deux méthodes moyenne : une pour les int, une pour les double, car le calcul n'est pas le même.
    // Le compilateur choisit selon le type du tableau qu'on lui passe (int[] ou double[]).
    static double moyenne(double[] tab) {
        double somme = 0;
        for (int i = 0; i < tab.length; i++) {
            somme = somme + tab[i];
        }
        return somme / tab.length;
    }

    static int min(int[] tab) {
        int min = tab[0];
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] < min) {
                min = tab[i];
            }
        }
        return min;
    }

    static int max(int[] tab) {
        int max = tab[0];
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] > max) {
                max = tab[i];
            }
        }
        return max;
    }

    // Position de la première occurrence, -1 si la valeur n'est pas là
    static int indexOf(int[] tab, int valeur) {
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] == valeur) {
                return i;
            }
        }
        return -1;
    }
}
