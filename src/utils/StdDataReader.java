package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import model.Item;
import model.StdItem;

public class StdDataReader implements DataReader {

    private String filename;
    private List<Item> items;
    private int nbItems;

    // =======================
    // CONSTRUCTEURS
    // =======================

    public StdDataReader(String filename, int nbItems) {
        if (filename == null || nbItems <= 0) {
            throw new IllegalArgumentException("filename ne doit pas être null et nbItems doit être positif");
        }
        this.filename = filename;
        this.nbItems = nbItems;
        this.items = readItems(filename, nbItems);
    }

    public StdDataReader(String filename) {
        if (filename == null) {
            throw new IllegalArgumentException("filename ne doit pas être null");
        }
        this.filename = filename;
        this.nbItems = countLines(filename) - 1; // enlever l'en-tête
        this.items = readItems(filename, nbItems);
    }

    // =======================
    // REQUÊTES
    // =======================

    public List<Item> getItems() {
        return items;
    }

    public List<Double> getWeights() {
        List<Double> weights = new ArrayList<>();
        for (Item item : items) {
            weights.add(item.getWeight());
        }
        return weights;
    }

    public List<Double> getVolumes() {
        List<Double> volumes = new ArrayList<>();
        for (Item item : items) {
            volumes.add(item.getVolume());
        }
        return volumes;
    }

    public List<Integer> getPrices() {
        List<Integer> prices = new ArrayList<>();
        for (Item item : items) {
            prices.add(item.getPrice());
        }
        return prices;
    }

    public List<Integer> getQuantities() {
        List<Integer> quantities = new ArrayList<>();
        for (Item item : items) {
            quantities.add(item.getQuantity());
        }
        return quantities;
    }

    // =======================
    // COMMANDES
    // =======================

    public void setFileName(String filename) {
        if (filename == null) {
            throw new IllegalArgumentException("filename ne doit pas être null");
        }
        this.filename = filename;
    }

    public void setItems(int nbItems) {
        this.nbItems = nbItems;
        this.items = readItems(filename, nbItems);
    }

    // =======================
    // OUTILS
    // =======================

    private int countLines(String filename) {
        int lineCount = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            while (reader.readLine() != null) {
                lineCount++;
            }
        } catch (IOException e) {
            System.err.println("Erreur lors du comptage des lignes : " + e.getMessage());
        }
        return lineCount;
    }

    private List<Item> readItems(String filename, int nbItems) {
        List<Item> itemList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            int i = 0;

            br.readLine(); // sauter l'en-tête

            while ((line = br.readLine()) != null && i < nbItems) {
                String[] parts = line.split(",");
                if (parts.length < 6) continue;

                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                double weight = Double.parseDouble(parts[2].trim());
                double volume = Double.parseDouble(parts[3].trim());
                int price = Integer.parseInt(parts[4].trim());
                int quantity = Integer.parseInt(parts[5].trim());

                StdItem item = new StdItem(id, name, weight, volume, price, quantity);
                itemList.add(item);
                i++;
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        }
        return itemList;
    }
}
