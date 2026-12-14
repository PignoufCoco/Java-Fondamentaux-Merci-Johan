package org.sebsy.stats;

import java.util.Arrays;

public class ParValeur {
    // Reçoit une copie du nombre
    static void doubler(int nombre) {
        nombre = nombre * 2;
    }

    // Reçoit une copie de la référence, mais elle désigne le même tableau
    static void doublerPremiere(int[] tab) {
        tab[0] = tab[0] * 2;
    }

    // On change seulement la variable de la méthode, pas le tableau de main
    static void remplacer(int[] tab) {
        tab = new int[]{0, 0, 0};
    }

    public static void main(String[] args) {
        int note = 12;
        int[] notes = {12, 8, 15};

        doubler(note);
        doublerPremiere(notes);
        System.out.println("Note : " + note + ", première case : " + notes[0]);

        remplacer(notes);
        System.out.println(Arrays.toString(notes));
    }
}
