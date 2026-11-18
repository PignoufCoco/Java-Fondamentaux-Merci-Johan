
package org.sebsy.calc;

import java.util.Scanner;

public class Tables {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez la table que vous voulez : ");
        int table = scanner.nextInt();
        int nb_ligne = 0;

        int[] num = {1,2,3,4,5,6,7,8,9,10};

        for (int i = 0; i < num.length; i++) {
            System.out.println(table + " x " + num[i] + " = " + (table * num[i]));
            nb_ligne +=1;
        }
        System.out.println(nb_ligne);


        scanner.close();
    }
}
