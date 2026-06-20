package model;

import java.util.ArrayList;
import java.util.List;


public class StdSac implements Sac {

    // =======================
    // ATTRIBUTS
    // =======================
    private double maxWeight;
    private List<Item> items;

    // =======================
    // CONSTRUCTEUR
    // =======================
    
 
    public StdSac(double maxWeight) {
        if (maxWeight < 0) {
            throw new IllegalArgumentException("La capacité du sac ne peut pas être négative.");
        }
        this.maxWeight = maxWeight;
        this.items = new ArrayList<Item>();
    }

    // =======================
    // REQUÊTES 
    // =======================
    
    /**
     * Retourne la capacité maximale du sac.
     */
    public double getMaxWeight() {
        return maxWeight;
    }

    /**
     * Retourne la liste des objets dans le sac.
     */
    public List<Item> getItems() {
        return new ArrayList<Item>(items); // Renvoie une copie pour éviter les modifications extérieures
    }

    /**
     * Retourne le poids total des objets dans le sac.
     */
    public double getCurrentWeight() {
        double totalWeight = 0;
        for (Item item : items) {
            totalWeight += item.getWeight();
        }
        return totalWeight;
    }

    /**
     * Retourne la valeur totale des objets dans le sac.
     */
    public int getTotalValue() {
        int totalValue = 0;
        for (Item item : items) {
            totalValue += item.getPrice();
        }
        return totalValue;
    }

    /**
     * Vérifie si un objet peut être ajouté sans dépasser la capacité du sac.
     */
    public boolean canAddItem(Item item) {
        return (getCurrentWeight() + item.getWeight()) <= maxWeight;
    }

    // =======================
    // COMMANDES
    // =======================

    /**
     * Ajoute un objet au sac si cela respecte la contrainte de poids.
     */
    public boolean addItem(Item item) {
        if (canAddItem(item)) {
            items.add(item);
            return true;
        }
        return false;
    }
    public void setMaxWeight(double maxWeight) {
        if (maxWeight < 0) {
            throw new IllegalArgumentException("La capacité du sac ne peut pas être négative.");
        }
        this.maxWeight = maxWeight;
    }

    /**
     * Retire un objet du sac.
     */
    public boolean removeItem(Item item) {
        return items.remove(item);
    }

    /**
     * Vide le sac.
     */
    public void clear() {
        items.clear();
    }

    // =======================
    // AFFICHAGE
    // =======================
    
    /**
     * Retourne une représentation textuelle du sac.
     */
    public String toString() {
        return "Sac{maxWeight=" + maxWeight + ", currentWeight=" + getCurrentWeight() + ", totalValue=" + getTotalValue() + ", items=" + items + "}";
    }
}
