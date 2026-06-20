package gui;

import model.Objet;
import algorithms.DynamicALgo;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class DynamicGUI extends JFrame {
    
    private JTextPane resultPane;
    private JTextField capacityField;
    private List<Objet> objets;
    private JButton solveButton;
    private JButton loadButton;

    public DynamicGUI() {
        super("Solveur de problème de sac à dos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 600);
        setLayout(new BorderLayout());
        
        initUI();
    }
    
    private void initUI() {
        // Panel de contrôle
        JPanel controlPanel = new JPanel(new FlowLayout());
        capacityField = new JTextField("5", 5);
        loadButton = new JButton("Charger CSV");
        solveButton = new JButton("Résoudre");
        
        controlPanel.add(new JLabel("Capacité:"));
        controlPanel.add(capacityField);
        controlPanel.add(loadButton);
        controlPanel.add(solveButton);
        
        // Zone de résultats (JTextPane pour le style)
        resultPane = new JTextPane();
        resultPane.setContentType("text/html");
        resultPane.setEditable(false);
        JScrollPane resultScroll = new JScrollPane(resultPane);
        
        // Organisation des composants
        add(controlPanel, BorderLayout.NORTH);
        add(resultScroll, BorderLayout.CENTER);
        
        setLocationRelativeTo(null);
        
        // Gestion des événements
        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                chargerFichierCSV();
            }
        });
        
        solveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resoudreProbleme();
            }
        });
    }
    
    private void chargerFichierCSV() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Fichiers CSV", "csv"));
        
        int returnVal = fileChooser.showOpenDialog(this);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            try {
                objets = DynamicALgo.lireObjetsDepuisCSV(fileChooser.getSelectedFile().getPath());
                StringBuilder sb = new StringBuilder();
                sb.append("<html><b>Fichier chargé avec succès.</b><br>Objets disponibles:<ul>");
                for (Objet obj : objets) {
                    sb.append("<li>").append(obj).append("</li>");
                }
                sb.append("</ul></html>");
                resultPane.setText(sb.toString());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, 
                    "Erreur lors du chargement: " + ex.getMessage(), 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void resoudreProbleme() {
        if (objets == null ) {
            JOptionPane.showMessageDialog(this, 
                "Veuillez d'abord charger un fichier CSV valide.", 
                "Erreur", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (objets.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Veuillez d'abord charger un BON fichier CSV valide.", 
                "Erreur", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            int capacite = Integer.parseInt(capacityField.getText());
            int[][] dp = DynamicALgo.resoudreKnapsack(objets, capacite);
            List<Objet> selection = DynamicALgo.trouverObjetsSelectionnes(objets, dp, capacite);
            
            // Construction du HTML stylisé
            StringBuilder sb = new StringBuilder();
            sb.append("<html><h2 style='color: #0066cc;'>Résultats:</h2>");
            sb.append("<p><b>Valeur maximale:</b> <span style='color: #009933;'>").append(dp[objets.size()][capacite]).append("</span></p>");
            sb.append("<p><b>Objets sélectionnés (").append(selection.size()).append("):</b></p><ul>");
            
            int poidsTotal = 0;
            int valeurTotal = 0;
            for (Objet obj : selection) {
                sb.append("<li>").append(obj).append("</li>");
                poidsTotal += obj.getPoids();
                valeurTotal += obj.getValeur();
            }
            sb.append("</ul>");
            sb.append("<p><b>Poids total:</b> <span style='color: ").append(poidsTotal > capacite ? "#ff0000" : "#009933").append(";'>")
              .append(poidsTotal).append("/").append(capacite).append("</span></p>");
            sb.append("<p><b>Valeur totale:</b> <span style='color: #009933;'>").append(valeurTotal).append("</span></p></html>");
            
            resultPane.setText(sb.toString());
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Capacité invalide. Entrez un nombre valide.", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Erreur lors de la résolution: " + ex.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DynamicGUI gui = new DynamicGUI();
            gui.setVisible(true);
        });
    }
}