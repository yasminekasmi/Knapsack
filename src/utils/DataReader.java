package utils;

import java.util.List;
import model.Item;

/**
 * Une interface représentant un lecteur de données capable de lire des informations sur les items à partir d'un fichier CSV.
 * 
 * @inv <pre>
 *     filename != null
 *     nbItems >= 0
 *     items != null
 * </pre>
 * 
 * @cons <pre>
 * $ARGS$ String filename, int nbItems
 * $PRE$
 *     filename != null
 *     nbItems >= 0
 * $POST$
 *     filename().equals(filename)
 *     nbItems() == nbItems
 *     items().size() == nbItems
 * </pre>
 */
public interface DataReader {

    // =======================
    // REQUÊTES
    // =======================

    /**
     * Renvoie la liste des items lus à partir du fichier.
     */
    List<Item> getItems();

    /**
     * Renvoie la liste des poids des items.
     */
    List<Double> getWeights();

    /**
     * Renvoie la liste des volumes des items.
     */
    List<Double> getVolumes();

    /**
     * Renvoie la liste des prix des items.
     */
    List<Integer> getPrices();

    /**
     * Renvoie la liste des quantités des items.
     */
    List<Integer> getQuantities();

    // =======================
    // COMMANDES
    // =======================

    /**
     * Modifie le nom du fichier à partir duquel les données sont lues.
     * 
     * @pre <pre> filename != null </pre>
     * @post <pre> Le nom du fichier est mis à jour avec la valeur spécifiée. </pre>
     * @param filename Le nouveau nom du fichier.
     */
    void setFileName(String filename);

    /**
     * Met à jour la liste des items en lisant les données à partir du fichier.
     * 
     * @param nbItems Le nombre d'items à lire.
     * @post <pre> La liste des items est mise à jour avec les données lues à partir du fichier spécifié. </pre>
     */
    void setItems(int nbItems);
}
