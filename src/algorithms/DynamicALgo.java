package algorithms;

import model.Objet;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class DynamicALgo {
    
    public static List<Objet> lireObjetsDepuisCSV(String cheminFichier) throws Exception {
        List<Objet> objets = new ArrayList<>();
        BufferedReader reader = null;
        
        try {
            reader = new BufferedReader(new FileReader(cheminFichier));
            reader.readLine(); // Ignorer l'en-tête
            
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                String[] parts = ligne.split(";");
                if (parts.length >= 3) {
                    String nom = parts[0].trim();
                    int poids = Integer.parseInt(parts[1].trim());
                    int valeur = Integer.parseInt(parts[2].trim());
                    objets.add(new Objet(nom, poids, valeur));
                }
            }
        } finally {
            if (reader != null) {
                reader.close();
            }
        }
        return objets;
    }

    /*
     *  dp[i][w] = {
     *	   dp[i-1][w]  si poids_objet > w (on ne prend pas l'objet)
     *		   max(
     * 		      dp[i-1][w],  // Cas où on ne prend pas l'objet
     *		      dp[i-1][w - poids_objet] + valeur_objet  // Cas où on prend l'objet
     *		   ) sinon
     *		}
     */
    
    public static int[][] resoudreKnapsack(List<Objet> objets, int capacite) {
        int n = objets.size();
        int[][] dp = new int[n + 1][capacite + 1];
        
        for (int i = 1; i <= n; i++) {
            Objet objet = objets.get(i - 1);
            for (int w = 0; w <= capacite; w++) {
                if (objet.getPoids() <= w) {
                    dp[i][w] = Math.max(
                        dp[i - 1][w],
                        dp[i - 1][w - objet.getPoids()] + objet.getValeur()
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        return dp;
    }

    public static List<Objet> trouverObjetsSelectionnes(List<Objet> objets, int[][] dp, int capacite) {
        List<Objet> selection = new ArrayList<>();
        int w = capacite;
        
        for (int i = objets.size(); i > 0; i--) {
            if (dp[i][w] != dp[i-1][w]) {
                selection.add(objets.get(i-1));
                w -= objets.get(i-1).getPoids();
            }
        }
        return selection;
    }
}