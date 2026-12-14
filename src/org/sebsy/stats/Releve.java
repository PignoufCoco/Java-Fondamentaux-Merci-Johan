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

        System.out.println("Somme : " + Stats.somme(notes));
        System.out.println("Moyenne : " + Stats.moyenne(notes));
        System.out.println("Minimum : " + Stats.min(notes));
        System.out.println("Maximum : " + Stats.max(notes));

        System.out.print("Note à chercher : ");
        int recherche = clavier.nextInt();
        int position = Stats.indexOf(notes, recherche);

        if (position == -1) {
            System.out.println("Cette note n'est pas dans le relevé");
        } else {
            System.out.println("Position : " + position);
        }

        // Une note présente et une note absente
        System.out.println("Position du 15 : " + Stats.indexOf(notes, 15));
        System.out.println("Position du 3 : " + Stats.indexOf(notes, 3));

        // Un second tableau, avec les mêmes méthodes
        int[] semestre = {14, 11, 16, 9, 13, 17, 12};
        System.out.println("Second tableau");
        System.out.println("Somme : " + Stats.somme(semestre));
        System.out.println("Moyenne : " + Stats.moyenne(semestre));
        System.out.println("Minimum : " + Stats.min(semestre));
        System.out.println("Maximum : " + Stats.max(semestre));

        // Une moyenne par matière : c'est la méthode moyenne(double[]) qui est appelée
        double[] matieres = {13.5, 11.25, 15};
        System.out.println("Moyenne des matières : " + Stats.moyenne(matieres));
    }
}
