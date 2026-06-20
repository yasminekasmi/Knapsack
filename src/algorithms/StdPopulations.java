package algorithms;

import java.util.ArrayList;
import java.util.List;

public class StdPopulations {

    private List<StdGeneration> generations;

    public StdPopulations() {
        this.generations = new ArrayList<>();
    }

    public void addGeneration(StdGeneration generation) {
        generations.add(generation);
    }

    public List<StdGeneration> getGenerations() {
        return generations;
    }

    public StdIndividu getBestSolution() {
        StdIndividu best = null;
        double bestFitness = -1;

        for (StdGeneration gen : generations) {
            for (StdIndividu ind : gen.getGeneration()) {
                if (ind.isSolution() && ind.getfitnessValue() > bestFitness) {
                    best = ind;
                    bestFitness = ind.getfitnessValue();
                }
            }
        }

        return best;
    }
}  
