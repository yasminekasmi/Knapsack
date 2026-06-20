package model;

public class Objet {
    private final String nom;
    private final int poids;
    private final int valeur;
    
    public Objet(String nom, int poids, int valeur) {
        this.nom = nom;
        this.poids = poids;
        this.valeur = valeur;
    }
    
    // Getters
    public String getNom() { return nom; }
    public int getPoids() { return poids; }
    public int getValeur() { return valeur; }
    
    @Override
    public String toString() {
        return String.format("%s (poids: %d, valeur: %d)", nom, poids, valeur);
    }
}