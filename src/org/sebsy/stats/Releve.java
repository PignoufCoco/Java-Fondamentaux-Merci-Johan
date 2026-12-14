package org.sebsy.stats;

import java.util.Scanner;

public class Releve {
    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);

        // On redemande tant qu'il y a moins d'une note
        int taille;
        do {
            System.out.print("Combien de notes ? ");
            taille = clavier.nextInt();
        } while (taille < 1);

        int[] notes = new int[taille];

        // On redemande tant que la note n'est pas entre 0 et 20
        for (int i = 0; i < notes.length; i++) {
            int note;
            do {
                System.out.print("Note " + (i + 1) + " : ");
                note = clavier.nextInt();
            } while (note < 0 || note > 20);
            notes[i] = note;
        }

        // Une seule boucle pour tout calculer
        int somme = 0;
        int min = notes[0];
        int max = notes[0];
        for (int i = 0; i < notes.length; i++) {
            somme = somme + notes[i];
            if (notes[i] < min) {
                min = notes[i];
            }
            if (notes[i] > max) {
                max = notes[i];
            }
        }
        double moyenne = (double) somme / notes.length;

        System.out.println("Somme : " + somme);
        System.out.println("Moyenne : " + moyenne);
        System.out.println("Minimum : " + min);
        System.out.println("Maximum : " + max);

        // Recherche : -1 veut dire "pas trouvée"
        System.out.print("Note à chercher : ");
        int recherche = clavier.nextInt();
        int position = -1;
        for (int i = 0; i < notes.length; i++) {
            if (notes[i] == recherche) {
                position = i;
                break;
            }
        }

        if (position == -1) {
            System.out.println("Cette note n'est pas dans le relevé");
        } else {
            System.out.println("Position : " + position);
        }
    }
}
