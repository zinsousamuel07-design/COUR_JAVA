public class StockKiosque {

    public static void main(String[] args) {
        int N = 6; // Ignace = 6 lettres

        // A1 : trois tableaux paralleles
        String[] produits = {"Cahier", "Stylo", "Crayon", "Gomme", "Regle"};
        double[] prix = {500, 150, 100, 75, 200};
        int[] quantites = {10 + N, 40, 30, 25, 20}; // A2

        // A3 : affichage du stock
        System.out.println("Produit\tPrix\tQuantite");
        for (int i = 0; i < produits.length; i++) {
            System.out.println(produits[i] + "\t" + prix[i] + "\t" + quantites[i]);
        }

        // A4 : valeur totale
        double total = 0;
        for (int i = 0; i < produits.length; i++) {
            total = total + prix[i] * quantites[i];
        }
        System.out.println("Valeur totale du stock : " + total);

        // A5 : plus cher et moins cher
        int iMax = 0;
        int iMin = 0;
        for (int i = 1; i < prix.length; i++) {
            if (prix[i] > prix[iMax]) {
                iMax = i;
            }
            if (prix[i] < prix[iMin]) {
                iMin = i;
            }
        }
        System.out.println("Plus cher : " + produits[iMax]);
        System.out.println("Moins cher : " + produits[iMin]);

        // A6 : recherche avec equals
        String recherche = "Stylo";
        boolean trouve = false;
        for (int i = 0; i < produits.length; i++) {
            if (produits[i].equals(recherche)) {
                System.out.println(recherche + " : prix " + prix[i] + ", quantite " + quantites[i]);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Produit non trouve");
        }
    }
}
