package org.sebsy.stats;

public class Bornes {
    public static void main(String[] args) {
        int[] notes = {12, 8, 15, 20, 9};

        // Avant correction : i <= notes.length, ce qui va une case trop loin (index 5).
        for (int i = 0; i < notes.length; i++) {
            System.out.println(notes[i]);
        }
    }
}
