public class VentesSemaine {

    // total d'une ligne (un produit)
    public static int totalParProduit(int[][] ventes, int p) {
        int total = 0;
        for (int j = 0; j < ventes[p].length; j++) {
            total = total + ventes[p][j];
        }
        return total;
    }

    // total d'une colonne (un jour)
    public static int totalParJour(int[][] ventes, int j) {
        int total = 0;
        for (int p = 0; p < ventes.length; p++) {
            total = total + ventes[p][j];
        }
        return total;
    }

    // retourne l'indice du jour avec le plus grand total
    public static int meilleurJour(int[][] ventes) {
        int meilleur = 0;
        for (int j = 1; j < ventes[0].length; j++) {
            if (totalParJour(ventes, j) > totalParJour(ventes, meilleur)) {
                meilleur = j;
            }
        }
        return meilleur;
    }

    public static double chiffreAffaires(int[][] ventes, double[] prix) {
        double ca = 0;
        for (int p = 0; p < ventes.length; p++) {
            ca = ca + totalParProduit(ventes, p) * prix[p];
        }
        return ca;
    }

    public static void main(String[] args) {
        int N = 6;
        String[] produits = {"Cahier", "Stylo", "Crayon", "Gomme", "Regle"};
        double[] prix = {500, 150, 100, 75, 200};
        String[] jours = {"Lun", "Mar", "Mer", "Jeu", "Ven", "Sam"};

        // C1 : 5 produits x 6 jours, premiere case = N
        int[][] ventes = {
            {N, 4, 5, 3, 6, 8},
            {10, 12, 8, 9, 11, 15},
            {7, 5, 6, 4, 8, 9},
            {3, 2, 4, 1, 5, 6},
            {2, 3, 1, 4, 2, 5}
        };

        for (int p = 0; p < produits.length; p++) {
            System.out.println(produits[p] + " : " + totalParProduit(ventes, p) + " vendus");
        }
        for (int j = 0; j < jours.length; j++) {
            System.out.println(jours[j] + " : " + totalParJour(ventes, j) + " vendus");
        }

        int mj = meilleurJour(ventes);
        System.out.println("Meilleur jour : " + jours[mj]);
        System.out.println("Chiffre d'affaires : " + chiffreAffaires(ventes, prix));
    }
}
