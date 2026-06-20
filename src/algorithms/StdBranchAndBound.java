package algorithms;

import model.Item;
import model.Sac;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class StdBranchAndBound implements BranchAndBound {
    private double maxValue;
    private List<Item> bestSolution;
    private boolean solutionFound;

    public StdBranchAndBound() {
        this.maxValue = 0;
        this.bestSolution = new ArrayList<>();
        this.solutionFound = false;
    }

    @Override
    public double solve(List<Item> items, Sac sac) {
        this.maxValue = 0;
        this.bestSolution.clear();
        this.solutionFound = false;

        // Tri des items par ratio valeur/poids décroissant
        items.sort((a, b) -> Double.compare(
            (double)b.getPrice() / b.getWeight(), 
            (double)a.getPrice() / a.getWeight()
        ));

        if (!canFitAtLeastOneItem(items, sac)) {
            return 0;
        }

        PriorityQueue<Node> queue = new PriorityQueue<>(
            (n1, n2) -> Double.compare(n2.getBound(), n1.getBound())
        );

        queue.offer(new Node(0, 0, 0, sac.getMaxWeight(), items, new ArrayList<>()));

        int maxIterations = 100000;
        int iterations = 0;

        while (!queue.isEmpty() && iterations < maxIterations) {
            iterations++;
            Node currentNode = queue.poll();

            if (currentNode.getBound() > maxValue) {
                exploreNode(currentNode, queue, items, sac);
            }
        }

        if (!solutionFound) {
            System.out.println("Aucune solution valide trouvée (contrainte de poids non respectée)");
        }

        return maxValue;
    }

    private boolean canFitAtLeastOneItem(List<Item> items, Sac sac) {
        for (Item item : items) {
            if (item.getWeight() <= sac.getMaxWeight()) {
                return true;
            }
        }
        return false;
    }

    private void exploreNode(Node node, PriorityQueue<Node> queue, List<Item> items, Sac sac) {
        if (node.level >= items.size()) {
            return;
        }

        Item currentItem = items.get(node.level);

        // Option 1: Inclure l'item (si possible)
        double newWeight = node.weight + currentItem.getWeight();
        if (newWeight <= sac.getMaxWeight()) {
            List<Item> newSolution = new ArrayList<>(node.solution);
            newSolution.add(currentItem);
            
            double newValue = node.value + currentItem.getPrice();
            Node includedNode = new Node(
                node.level + 1, 
                newValue, 
                newWeight,
                sac.getMaxWeight(), 
                items, 
                newSolution
            );

            if (newValue > maxValue) {
                maxValue = newValue;
                bestSolution = new ArrayList<>(newSolution);
                solutionFound = true;
            }

            if (includedNode.getBound() > maxValue) {
                queue.offer(includedNode);
            }
        }

        // Option 2: Exclure l'item
        Node excludedNode = new Node(
            node.level + 1, 
            node.value, 
            node.weight,
            sac.getMaxWeight(), 
            items, 
            new ArrayList<>(node.solution)
        );

        if (excludedNode.getBound() > maxValue) {
            queue.offer(excludedNode);
        }
    }

    public List<Item> getBestSolution() {
        return solutionFound ? new ArrayList<>(bestSolution) : new ArrayList<>();
    }

    public boolean isSolutionFound() {
        return solutionFound;
    }

    private static class Node {
        private int level;
        private double value;
        private double weight;
        private double bound;
        private List<Item> items;
        private List<Item> solution;

        Node(int level, double value, double weight, double maxWeight, 
             List<Item> items, List<Item> solution) {
            this.level = level;
            this.value = value;
            this.weight = weight;
            this.items = items;
            this.solution = solution;
            this.bound = calculateBound(maxWeight);
        }

        private double calculateBound(double maxWeight) {
            double bound = value;
            double remainingWeight = maxWeight - weight;
            int i = level;

            // Ajout des items entiers qui tiennent encore
            while (i < items.size() && remainingWeight >= items.get(i).getWeight()) {
                Item item = items.get(i);
                bound += item.getPrice();
                remainingWeight -= item.getWeight();
                i++;
            }

            // Ajout de la partie fractionnaire du prochain item si il reste de la place
            if (i < items.size() && remainingWeight > 0) {
                Item item = items.get(i);
                bound += item.getPrice() * (remainingWeight / item.getWeight());
            }

            return bound;
        }

        public double getBound() { return bound; }
    }
}