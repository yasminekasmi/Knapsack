package gui;

import algorithms.StdBranchAndBound;
import model.Item;
import model.StdSac;
import utils.StdDataReader;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class KnapsackGUI extends JFrame {
    private JTextField maxWeightField;
    private JLabel valueLabel;
    private JLabel weightLabel;
    private JTable resultsTable;
    private DefaultTableModel tableModel;
    private StdDataReader dataReader;

    public KnapsackGUI() {
        super("Optimisation de Sac à Dos - Branch and Bound");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLayout(new BorderLayout(10, 10));

        dataReader = new StdDataReader("data.csv");
        createInputPanel();
        createResultsPanel();
        setLocationRelativeTo(null);
    }

    private void createInputPanel() {
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Paramètres"));

        inputPanel.add(new JLabel("Poids max (kg):"));
        maxWeightField = new JTextField("110.0");
        inputPanel.add(maxWeightField);

        JButton calculateButton = new JButton("Calculer la solution optimale");
        calculateButton.addActionListener(this::calculateSolution);
        inputPanel.add(new JLabel());
        inputPanel.add(calculateButton);

        add(inputPanel, BorderLayout.NORTH);
    }

    private void createResultsPanel() {
        JPanel resultsPanel = new JPanel(new BorderLayout(5, 5));
        resultsPanel.setBorder(BorderFactory.createTitledBorder("Résultats"));

        JPanel summaryPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        valueLabel = new JLabel("Valeur totale: -");
        weightLabel = new JLabel("Poids total: - / - kg");
        
        summaryPanel.add(valueLabel);
        summaryPanel.add(weightLabel);
        resultsPanel.add(summaryPanel, BorderLayout.NORTH);

        String[] columns = {"Item", "Poids", "Valeur"};
        tableModel = new DefaultTableModel(columns, 0);
        resultsTable = new JTable(tableModel);
        
        resultsPanel.add(new JScrollPane(resultsTable), BorderLayout.CENTER);
        add(resultsPanel, BorderLayout.CENTER);
    }

    private void calculateSolution(ActionEvent e) {
        try {
            double maxWeight = Double.parseDouble(maxWeightField.getText());
            List<Item> items = dataReader.getItems();

            StdSac sac = new StdSac(maxWeight);
            StdBranchAndBound algo = new StdBranchAndBound();
            double bestValue = algo.solve(items, sac);
            List<Item> bestSolution = algo.getBestSolution();

            displayResults(bestSolution, bestValue, maxWeight);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Erreur: " + ex.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displayResults(List<Item> solution, double bestValue, double maxWeight) {
        valueLabel.setText(String.format("Valeur totale: %.2f €", bestValue));
        
        double totalWeight = 0;
        tableModel.setRowCount(0);
        
        // Compter les occurrences de chaque item pour l'affichage
        Map<String, Integer> itemCounts = new HashMap<>();
        Map<String, Double> itemWeights = new HashMap<>();
        Map<String, Double> itemValues = new HashMap<>();
        
        for (Item item : solution) {
            String name = item.getName();
            itemCounts.put(name, itemCounts.getOrDefault(name, 0) + 1);
            itemWeights.put(name, itemWeights.getOrDefault(name, 0.0) + item.getWeight());
            itemValues.put(name, itemValues.getOrDefault(name, 0.0) + item.getPrice());
            totalWeight += item.getWeight();
        }
        
        // Afficher les items groupés
        for (Map.Entry<String, Integer> entry : itemCounts.entrySet()) {
            String name = entry.getKey();
            int count = entry.getValue();
            double weight = itemWeights.get(name);
            double value = itemValues.get(name);
            
            tableModel.addRow(new Object[]{
                name,
                String.format("%.2f kg", weight),
                String.format("%.2f €", value)
            });
        }
        
        weightLabel.setText(String.format("Poids total: %.2f / %.2f kg", totalWeight, maxWeight));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            KnapsackGUI gui = new KnapsackGUI();
            gui.setVisible(true);
        });
    }
}