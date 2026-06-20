package algorithms;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class StdIndividu implements Individu {

    private List<Integer> individu;
    private int nbProducts;
    private double weight;
    private double value;
    private double volume;
    private double fitnessValue;
    private boolean isSolution;

    public StdIndividu(int nbProducts, List<Integer> quantitiesMax) {
        if (nbProducts < 1) {
            throw new AssertionError();
        }
        this.nbProducts = nbProducts;
        individu = generate_individual(nbProducts, quantitiesMax);
    }

    public StdIndividu(List<Integer> individu) {
        this.individu = individu;
        this.nbProducts = individu.size();
    }

    public int getNbProducts() {
        return nbProducts;
    }

    public List<Integer> getIndividu() {
        return individu;
    }

    public double getWeight() {
        return weight;
    }

    public double getValue() {
        return value;
    }

    public double getVolume() {
        return volume;
    }

    public double getfitnessValue() {
        return fitnessValue;
    }

    public boolean isSolution() {
        return isSolution;
    }

    public void setIsSolution(boolean b) {
        isSolution = b;
    }

    public void setWeight(List<Double> weightProducts) {
        if (weightProducts.size() != individu.size()) {
            throw new IllegalArgumentException("Les listes weightProducts et individu doivent avoir la même taille");
        }
        weight = 0;
        for (int i = 0; i < individu.size(); i++) {
            int quantity = individu.get(i);
            double weightp = weightProducts.get(i);
            weight += quantity * weightp;
        }
    }

    public void setVolume(List<Double> volumeProducts) {
        if (volumeProducts == null) {
            throw new IllegalArgumentException("volumeProducts ne doit pas être null");
        }

        volume = 0;
        for (int i = 0; i < individu.size(); i++) {
            int quantity = individu.get(i);
            double volumep = volumeProducts.get(i);
            volume += quantity * volumep;
        }
    }

    public void setValue(List<Integer> valueProducts) {
        if (valueProducts == null) {
            throw new IllegalArgumentException("valueProducts ne doit pas être null");
        }

        value = 0;
        for (int i = 0; i < individu.size(); i++) {
            int quantity = individu.get(i);
            int price = valueProducts.get(i);
            value += quantity * price;
        }
    }

    public void setFitness(double max_weight, double max_volume) {
        if (max_weight <= 0 || max_volume <= 0) {
            throw new IllegalArgumentException("max_weight et max_volume doivent être strictement positifs");
        }

        if (getWeight() > max_weight || getVolume() > max_volume) {
            // Pénalité moins sévère pour permettre une exploration
            fitnessValue = getValue() / (getWeight() + getVolume());  // Pénalité relative
            isSolution = false;
        } else {
            fitnessValue = getValue();  // Fitness = valeur totale (ou autre formule)
            isSolution = true;
        }
    }

    public void affichageCaraIndividu() {
        System.out.println(toString());
    }

    private List<Integer> generate_individual(int nbr_products, List<Integer> quantitiesMax) {
        assert quantitiesMax.size() == nbr_products;

        List<Integer> individu = new ArrayList<>(nbr_products);
        Random random = new Random();

        for (int i = 0; i < nbr_products; i++) {
            individu.add(random.nextInt(quantitiesMax.get(i) + 1)); // +1 pour inclure la quantité max
        }

        return individu;
    }

    @Override
    public String toString() {
        return "Individu :\n" +
                "  Quantités par produit : " + individu + "\n" +
                String.format("  Nombre de produits : %d\n", nbProducts) +
                String.format("  Poids total : %.2f\n", weight) +
                String.format("  Volume total : %.2f\n", volume) +
                String.format("  Valeur totale : %.2f\n", value) +
                String.format("  Valeur fitness : %.4f\n", fitnessValue) +
                "  Est solution valide : " + isSolution;
    }
}
