package gui;

import algorithms.AlgoGen;
import utils.StdDataReader;
import model.Item;
import algorithms.StdIndividu;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.util.List;

public class Appli {

    // --- ATTRIBUTS ---

    private final JFrame frame;
    private final JTextField maxWeightField;
    private final JTextField maxVolumeField;
    private final JTextField fileNameField;
    private final JTextField populationSizeField;
    private final JTextField generationsField;
    private final JTextField mutationRateField;
    private final JTextField crossoverRateField;
    private final JButton runButton;
    private final JTextArea resultArea;

    // --- CONSTRUCTEUR ---

    public Appli() {
        frame = new JFrame("Algorithme Génétique - Configuration");

        maxWeightField = new JTextField(10);
        maxVolumeField = new JTextField(10);
        fileNameField = new JTextField(10);
        populationSizeField = new JTextField(10);
        generationsField = new JTextField(10);
        mutationRateField = new JTextField(10);
        crossoverRateField = new JTextField(10);
        runButton = new JButton("Exécuter l'algorithme");
        resultArea = new JTextArea(5, 40);
        resultArea.setEditable(false);

        buildUI();
        connectController();
    }

    // --- MÉTHODE DE LANCEMENT ---

    public void display() {
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // --- MÉTHODES PRIVÉES ---

    private void buildUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        
        frame.add(createInputPanel("Poids maximum:", maxWeightField));
        frame.add(createInputPanel("Volume maximum:", maxVolumeField));
        frame.add(createInputPanel("Nom du fichier CSV:", fileNameField));
        frame.add(createInputPanel("Taille de la population:", populationSizeField));
        frame.add(createInputPanel("Nombre de générations:", generationsField));
        frame.add(createInputPanel("Taux de mutation:", mutationRateField));
        frame.add(createInputPanel("Taux de croisement:", crossoverRateField));
        frame.add(runButton);
        frame.add(new JScrollPane(resultArea));
    }

    private JPanel createInputPanel(String label, JTextField field) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.add(new JLabel(label));
        panel.add(field);
        return panel;
    }

    private void connectController() {
        runButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                executeAlgorithm();
            }
        });
    }

    private void executeAlgorithm() {
        try {
            // Récupération des valeurs
            String fileName = fileNameField.getText();
            double maxWeight = Double.parseDouble(maxWeightField.getText());
            double maxVolume = Double.parseDouble(maxVolumeField.getText());
            int populationSize = Integer.parseInt(populationSizeField.getText());
            int generations = Integer.parseInt(generationsField.getText());
            double mutationRate = Double.parseDouble(mutationRateField.getText());
            double crossoverRate = Double.parseDouble(crossoverRateField.getText());

            // Chargement des données
            StdDataReader dataReader = new StdDataReader(fileName);

            dataReader.setFileName(fileName);
            dataReader.setItems(53);
            List<Item> items = dataReader.getItems();

            if (items.isEmpty()) {
                resultArea.setText("Erreur : Aucun item n'a été chargé depuis le fichier " + fileName);
                return;
            }

            // Exécution de l'algo
            AlgoGen algo = new AlgoGen(
                populationSize,
                generations,
                mutationRate,
                crossoverRate,
                items.size(),
                dataReader.getQuantities(),
                maxWeight,
                maxVolume,
                dataReader.getPrices(),
                dataReader.getWeights(),
                dataReader.getVolumes()
            );

            StdIndividu best = algo.execute();
            resultArea.setText("Meilleur individu trouvé :\n" + best);

        } catch (NumberFormatException ex) {
            resultArea.setText("Erreur : veuillez entrer des valeurs numériques valides.");
        } catch (Exception ex) {
            resultArea.setText("Une erreur s'est produite :\n" + ex.getMessage());
        }
    }


    // --- MAIN ---

    public static void main(String[] args) {
        Appli app = new Appli();
        app.display();
    }
}
