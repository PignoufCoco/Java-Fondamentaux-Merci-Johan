package org.sebsy.calc;

public class Tables {
    public static void main(String[] args) {
        for (int table = 1; table <= 10; table++) {
            System.out.println("Table de " + table);
            for (int facteur = 1; facteur <= 10; facteur++) {
                System.out.println("  " + table + " x " + facteur + " = " + (table * facteur));
            }
        }
    }
}
