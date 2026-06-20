package model;

import java.util.List;

/**
 * Interface représentant un sac à dos contenant des objets.
 * 
 * @inv <pre>
 *     getMaxWeight() >= 0
 *     getItems() != null
 *     getCurrentWeight() >= 0
 *     getTotalValue() >= 0 </pre>
 * 
 * @cons <pre>
 * $ARGS$ double maxWeight
 * $PRE$ 
 *     maxWeight >= 0
 * $POST$
 *     getMaxWeight() == maxWeight </pre>
 */
public interface Sac {

    // =======================
    // REQUÊTES
    // =======================

    /**
     * Retourne la capacité maximale du sac en poids.
     */
    double getMaxWeight();

    /**
     * Retourne la liste des objets actuellement dans le sac.
     */
    List<Item> getItems();

    /**
     * Retourne le poids total des objets dans le sac.
     */
    double getCurrentWeight();

    /**
     * Retourne la valeur totale des objets dans le sac.
     */
    int getTotalValue();

    /**
     * Vérifie si un objet peut être ajouté au sac sans dépasser la capacité.
     * 
     * @param item L'objet à tester.
     * @return `true` si l'objet peut être ajouté, sinon `false`.
     */
    boolean canAddItem(Item item);

    // =======================
    // COMMANDES
    // =======================

    /**
     * Ajoute un objet au sac si possible.
     * 
     * @param item L'objet à ajouter.
     * @return `true` si l'ajout est réussi, sinon `false`.
     */
    boolean addItem(Item item);
    
    void setMaxWeight(double maxWeight);
    /**
     * Retire un objet du sac.
     * 
     * @param item L'objet à retirer.
     * @return `true` si l'objet a été retiré, sinon `false`.
     */
    boolean removeItem(Item item);

    /**
     * Vide entièrement le sac.
     */
    void clear();
}
