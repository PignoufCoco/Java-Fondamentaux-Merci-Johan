package org.sebsy.calc;

public class FabriquerMur {
    // Peut-on faire un mur de "longueur" mètres avec nbPetites briques de 1 m et nbGrandes briques de 5 m ?
    static boolean fabriquerMur(int nbPetites, int nbGrandes, int longueur) {
        // On pose le plus de grandes briques possible, sans dépasser le mur ni ce qu'on a
        int grandesPosees = Math.min(nbGrandes, longueur / 5);
        // Ce qui reste doit être comblé avec des petites
        int reste = longueur - grandesPosees * 5;
        return reste <= nbPetites;
    }

    // Compare la réponse de fabriquerMur à la réponse attendue, affiche le cas s'il échoue
    static boolean verifier(int nbPetites, int nbGrandes, int longueur, boolean attendu) {
        boolean reponse = fabriquerMur(nbPetites, nbGrandes, longueur);
        if (reponse != attendu) {
            System.out.println("ÉCHEC : fabriquerMur(" + nbPetites + ", " + nbGrandes + ", " + longueur
                    + ") rend " + reponse + " au lieu de " + attendu);
        }
        return reponse == attendu;
    }

    public static void main(String[] args) {
        int reussies = 0;
        if (verifier(3, 1, 8, true)) reussies++;
        if (verifier(3, 1, 9, false)) reussies++;
        if (verifier(3, 2, 10, true)) reussies++;
        if (verifier(5, 0, 6, false)) reussies++;
        if (verifier(0, 2, 10, true)) reussies++;
        if (verifier(4, 1, 10, false)) reussies++;
        System.out.println(reussies + "/6 vérifications passent");
    }
}
