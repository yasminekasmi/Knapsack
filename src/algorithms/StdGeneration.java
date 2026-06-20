package algorithms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class StdGeneration implements Generation {

    // ATRRIBUTS
    private int number;
    private List<StdIndividu> generation;
    private List<Integer> quantitiesMax;  // Ajout du paramètre quantitiesMax

    // CONSTRUCTEUR
    public StdGeneration(int number, List<Integer> quantitiesMax) {
        this.generation = new ArrayList<StdIndividu>();
        this.number = number;
        this.quantitiesMax = quantitiesMax;
    }

    // REQUETE
    public List<StdIndividu> getGeneration() {
        return generation;
    }

    public int nbIndividus() {
        return generation.size();
    }

    public int getNumber() {
        return number;
    }

    public boolean containsSolution() {
        for (StdIndividu individu : generation) {
            if (individu.isSolution())
                return true;
        }
        return false;
    }

    // COMMANDE
    public void setGeneration(List<StdIndividu> gen) {
        if (generation == null) {
            throw new IllegalArgumentException("generation ne doit pas être null ");
        }
        generation = gen;
    }

    public void addIndividu(StdIndividu individu) {
        if (individu == null) {
            throw new IllegalArgumentException("individu ne doit pas être null ");
        }
        generation.add(individu);
    }

    public void addIndividus(List<StdIndividu> individus) {
        if (individus == null) {
            throw new IllegalArgumentException("individus ne doit pas être null ");
        }
        for (StdIndividu individu : individus) {
            addIndividu(individu);
        }
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public Individu getBestIndividu() {
        Individu bestIndividu = generation.get(0);
        for (StdIndividu individu : generation) {
            if (individu.getfitnessValue() > bestIndividu.getfitnessValue())
                bestIndividu = individu;
        }
        return bestIndividu;
    }

    public List<StdIndividu> selectParents(int nbrParents) {
        if (nbrParents <= 0) {
            throw new IllegalArgumentException("le nombre de parents doit être strictement positif ");
        }
        Collections.sort(generation, new Comparator<StdIndividu>() {
            @Override
            public int compare(StdIndividu individu1, StdIndividu individu2) {
                return Double.compare(individu2.getfitnessValue(), individu1.getfitnessValue());
            }
        });

        return generation.subList(0, nbrParents);
    }

    public List<StdIndividu> croisementParents(List<StdIndividu> parents) {
        if (parents.size() < 2) {
            throw new IllegalArgumentException("La génération ne contient pas suffisamment d'individus pour le croisement.");
        }

        List<StdIndividu> nouvelleGeneration = new ArrayList<StdIndividu>();

        // Parcours des paires de parents
        for (int i = 0; i < parents.size() - 1; i += 2) {
            StdIndividu parent1 = parents.get(i);
            StdIndividu parent2 = parents.get(i + 1);

            StdIndividu enfant1 = croisementIndiv(parent1, parent2);
            StdIndividu enfant2 = croisementIndiv(parent2, parent1);

            nouvelleGeneration.add(enfant1);
            nouvelleGeneration.add(enfant2);
        }

        // Si le nombre de parents est impair, ajoute le dernier parent sans le croiser
        if (parents.size() % 2 != 0) {
            nouvelleGeneration.add(parents.get(parents.size() - 1));
        }

        return nouvelleGeneration;
    }

    public List<StdIndividu> mutationIndividus(List<StdIndividu> individus) {
        if (individus == null) {
            throw new IllegalArgumentException("individus ne doit pas être null ");
        }
        List<StdIndividu> newGeneration = new ArrayList<StdIndividu>();
        StdIndividu newIndividu;
        for (StdIndividu individu : individus) {
            newIndividu = mutationIndiv(individu);
            newGeneration.add(newIndividu);
        }
        return newGeneration;
    }

    // OUTILS

    public static StdGeneration createInitialGeneration(int taille, int productNumber, List<Integer> quantitiesMax) {
        StdGeneration initialGeneration = new StdGeneration(0, quantitiesMax);
        Random random = new Random();

        for (int i = 0; i < taille; i++) {
            // Génère un individu aléatoire
            StdIndividu individu = new StdIndividu(productNumber, quantitiesMax);

            // 10% de chance de générer un individu "minimal" (1 seul produit)
            if (random.nextDouble() < 0.1) {
                List<Integer> minimalIndividu = new ArrayList<>(productNumber);
                for (int j = 0; j < productNumber; j++) {
                    minimalIndividu.add(0);  // Par défaut, 0 partout
                }
                // Sélectionne un produit aléatoire et met sa quantité à 1
                int randomProduct = random.nextInt(productNumber);
                minimalIndividu.set(randomProduct, 1);
                individu = new StdIndividu(minimalIndividu);
            }

            initialGeneration.addIndividu(individu);
        }
        return initialGeneration;
    }

    private StdIndividu croisementIndiv(StdIndividu parent1, StdIndividu parent2) {
        if (parent1 == null || parent2 == null) {
            throw new IllegalArgumentException();
        }

        List<Integer> genesParent1 = parent1.getIndividu();
        List<Integer> genesParent2 = parent2.getIndividu();

        List<Integer> childIndividu = new ArrayList<Integer>();

        for (int i = 0; i < genesParent1.size(); i++) {
            if (i % 2 == 0) {
                childIndividu.add(genesParent1.get(i));
            } else {
                childIndividu.add(genesParent2.get(i));
            }
        }

        StdIndividu newIndividu = new StdIndividu(childIndividu);
        return newIndividu;
    }

    private StdIndividu mutationIndiv(StdIndividu individu) {
        if (individu == null) {
            throw new IllegalArgumentException();
        }
        Random random = new Random();
        int i = random.nextInt(individu.getIndividu().size());
        int j = random.nextInt(individu.getIndividu().size());

        // Appliquer la mutation (échange des produits)
        StdIndividu mutatedIndividu = swap(individu, i, j);

        // Vérifier que les quantités respectent les limites après mutation
        adjustQuantities(mutatedIndividu);

        return mutatedIndividu;
    }

    private StdIndividu swap(StdIndividu individu, int i, int j) {
        List<Integer> genes = individu.getIndividu();
        int temp = genes.get(i);
        genes.set(i, genes.get(j));
        genes.set(j, temp);
        return new StdIndividu(genes);
    }

    private void adjustQuantities(StdIndividu individu) {
        List<Integer> quantities = individu.getIndividu();
        // Utilisation de quantitiesMax directement dans adjustQuantities
        for (int i = 0; i < quantities.size(); i++) {
            if (quantities.get(i) > quantitiesMax.get(i)) {
                // Ajuster la quantité si elle dépasse la limite
                quantities.set(i, quantitiesMax.get(i));
            }
        }
    }

    public List<Integer> getQuantitiesMax() {
        return this.quantitiesMax;  // Retourne quantitiesMax maintenant qu'il est défini dans StdGeneration
    }
}
