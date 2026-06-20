package algorithms;

import java.util.List;

public class AlgoGen {

    private int maxGenerations;
    private int populationSize;
    private double mutationRate;
    private int productNumber;
    private List<Integer> quantitiesMax;
    private double maxWeight;
    private double maxVolume;
    private List<Integer> valueProducts;
    private List<Double> weightProducts;
    private List<Double> volumeProducts;

    public AlgoGen(int maxGenerations, int populationSize, double mutationRate, double crossoverRate,
                   int productNumber, List<Integer> quantitiesMax, double maxWeight, double maxVolume,
                   List<Integer> valueProducts, List<Double> weightProducts, List<Double> volumeProducts) {
        this.maxGenerations = maxGenerations;
        this.populationSize = populationSize;
        this.mutationRate = mutationRate;
        this.productNumber = productNumber;
        this.quantitiesMax = quantitiesMax;
        this.maxWeight = maxWeight;
        this.maxVolume = maxVolume;
        this.valueProducts = valueProducts;
        this.weightProducts = weightProducts;
        this.volumeProducts = volumeProducts;
    }

    public StdIndividu execute() {
        StdPopulations populations = new StdPopulations();
        StdGeneration currentGeneration = StdGeneration.createInitialGeneration(populationSize, productNumber, quantitiesMax);
        
        // Initialisation de la population
        for (StdIndividu individu : currentGeneration.getGeneration()) {
            individu.setWeight(weightProducts);
            individu.setVolume(volumeProducts);
            individu.setValue(valueProducts);
            individu.setFitness(maxWeight, maxVolume);
        }
        populations.addGeneration(currentGeneration);

        // Exécution des générations
        for (int gen = 1; gen <= maxGenerations; gen++) {
            List<StdIndividu> parents = currentGeneration.selectParents(populationSize / 2);
            
            // Croisement
            List<StdIndividu> offspring = currentGeneration.croisementParents(parents);
            
            // Mutation
            if (Math.random() < mutationRate) {
                offspring = currentGeneration.mutationIndividus(offspring);
            }
            
            // Création de la nouvelle génération
            StdGeneration newGeneration = new StdGeneration(gen, quantitiesMax);
            newGeneration.addIndividus(offspring);

            // Évaluation de la fitness
            for (StdIndividu individu : newGeneration.getGeneration()) {
                individu.setWeight(weightProducts);
                individu.setVolume(volumeProducts);
                individu.setValue(valueProducts);
                individu.setFitness(maxWeight, maxVolume);
            }
            
            populations.addGeneration(newGeneration);
            currentGeneration = newGeneration;
        }
        
        return populations.getBestSolution();
    }
}
