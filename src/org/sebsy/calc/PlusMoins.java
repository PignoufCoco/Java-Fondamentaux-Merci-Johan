package org.sebsy.calc;
import java.util.Random;
import java.util.Scanner;

public class PlusMoins {
    public static void main(){
        Scanner scanner = new Scanner(System.in);
        Random chiffre_aleatoire = new Random();

        int chiffre_random = chiffre_aleatoire.nextInt(100);

        System.out.print(chiffre_random);

        int nombre_utilisateur;
        int compteur_essaie = 0;

        do{
            compteur_essaie ++;
            System.out.print("Devinez le numéro : ");
            nombre_utilisateur = scanner.nextInt();
            if (nombre_utilisateur < chiffre_random){

                System.out.print("Nombre plus grand");
            }
            else if(nombre_utilisateur > chiffre_random) {
                System.out.print("Nombre plus petit");

            }
            else {
                System.out.print("Bravo !!! vous avez réussi en " + compteur_essaie + "essaie");
            }

        }
        while (nombre_utilisateur != chiffre_random);
    }
}
