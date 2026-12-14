package org.sebsy.calc;

/**
 * Can a wall of the given length be built with small bricks (1 m) and big bricks (5 m)?
 * main runs self-checks and prints how many pass; a failing case is printed with its details.
 */
public class FabriquerMur {

    public static void main(String[] args) {
        int passes = 0;
        if (verifier(3, 1, 8, true)) passes++;
        if (verifier(3, 1, 9, false)) passes++;
        if (verifier(3, 2, 10, true)) passes++;
        if (verifier(3, 2, 8, true)) passes++;
        if (verifier(3, 2, 9, false)) passes++;
        if (verifier(6, 1, 11, true)) passes++;
        System.out.println(passes + "/" + 6 + " vérifications passent");
    }

    static boolean fabriquerMur(int nbPetites, int nbGrandes, int longueur) {
        // On pose le plus de grandes briques possible, sans dépasser le mur ni ce qu'on a
        int grandesPosees = Math.min(nbGrandes, longueur / 5);
        // Ce qui reste doit être comblé avec des petites
        int reste = longueur - grandesPosees * 5;
        return reste <= nbPetites;
    }

    static boolean verifier(int petites, int grandes, int longueur, boolean attendu) {
        boolean obtenu = fabriquerMur(petites, grandes, longueur);
        if (obtenu != attendu) {
            System.out.println("ÉCHEC fabriquerMur(" + petites + ", " + grandes + ", " + longueur
                    + ") : attendu " + attendu + ", obtenu " + obtenu);
        }
        return obtenu == attendu;
    }
}
