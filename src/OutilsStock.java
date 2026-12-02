public class OutilsStock {

    public static double valeurTotale(double[] prix, int[] quantites) {
        double total = 0;
        for (int i = 0; i < prix.length; i++) {
            total = total + prix[i] * quantites[i];
        }
        return total;
    }

    // retourne -1 si le produit est absent
    public static int indiceProduit(String nom, String[] produits) {
        for (int i = 0; i < produits.length; i++) {
            if (produits[i].equals(nom)) {
                return i;
            }
        }
        return -1;
    }

    public static double prixMoyen(double[] prix) {
        double somme = 0;
        for (int i = 0; i < prix.length; i++) {
            somme = somme + prix[i];
        }
        return somme / prix.length;
    }

    // modifie le tableau recu en parametre
    public static void appliquerRemise(double[] prix, double taux) {
        for (int i = 0; i < prix.length; i++) {
            prix[i] = prix[i] - prix[i] * taux;
        }
    }

    // surcharge 1 : tout le stock
    public static void afficher(String[] produits, double[] prix, int[] quantites) {
        System.out.println("Produit\tPrix\tQuantite");
        for (int i = 0; i < produits.length; i++) {
            System.out.println(produits[i] + "\t" + prix[i] + "\t" + quantites[i]);
        }
    }

    // surcharge 2 : un seul produit
    public static void afficher(String[] produits, double[] prix, int[] quantites, int i) {
        System.out.println(produits[i] + "\t" + prix[i] + "\t" + quantites[i]);
    }

    public static void main(String[] args) {
        int N = 6;
        String[] produits = {"Cahier", "Stylo", "Crayon", "Gomme", "Regle"};
        double[] prix = {500, 150, 100, 75, 200};
        int[] quantites = {10 + N, 40, 30, 25, 20};

        afficher(produits, prix, quantites);
        System.out.println("Valeur totale : " + valeurTotale(prix, quantites));
        System.out.println("Prix moyen : " + prixMoyen(prix));

        int idx = indiceProduit("Gomme", produits);
        System.out.println("Indice de Gomme : " + idx);
        afficher(produits, prix, quantites, idx);
        System.out.println("Indice de Compas : " + indiceProduit("Compas", produits));

        appliquerRemise(prix, 0.10);
        System.out.println("--- Apres remise de 10 % ---");
        afficher(produits, prix, quantites);
        System.out.println("Valeur totale : " + valeurTotale(prix, quantites));
    }
}
