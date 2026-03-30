package com.medicalexpert.ui;

import com.medicalexpert.model.*;
import com.medicalexpert.engine.*;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class MedicalDiagnosisUI {
    private JFrame frame;
    private KnowledgeBase knowledgeBase;
    private InferenceEngine inferenceEngine;
    private JPanel mainPanel;
    private JTextArea resultArea;
    private JPanel symptomsPanel;
    private List<JCheckBox> symptomCheckboxes;
    private List<Symptom> symptomList;  // Store symptoms in same order as checkboxes
    private String patientName;
    private JLabel patientNameLabel;
    private JLabel welcomeLabel;
    private JLabel symptomCountLabel;
    private JPanel quickActionsPanel;

    public MedicalDiagnosisUI() {
        knowledgeBase = new KnowledgeBase();
        inferenceEngine = new InferenceEngine(knowledgeBase);
        symptomCheckboxes = new ArrayList<>();
        symptomList = new ArrayList<>();

        showWelcomeDialog();

        if (patientName != null && !patientName.trim().isEmpty()) {
            initializeUI();
        } else {
            System.exit(0);
        }
    }

    private void showWelcomeDialog() {
        JDialog welcomeDialog = new JDialog();
        welcomeDialog.setModal(true);
        welcomeDialog.setUndecorated(true);
        welcomeDialog.setSize(550, 450);
        welcomeDialog.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gp = new GradientPaint(0, 0, new Color(41, 128, 185),
                        getWidth(), getHeight(), new Color(52, 73, 94));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JPanel headerPanel = new JPanel();
        headerPanel.setOpaque(false);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("Medical Diagnosis Expert System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("AI-Powered Rule-Based Diagnostic Assistant");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(236, 240, 241));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        headerPanel.add(subtitleLabel);

        JLabel welcomeTextLabel = new JLabel("Welcome! Let's get started with your diagnosis");
        welcomeTextLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        welcomeTextLabel.setForeground(Color.WHITE);
        welcomeTextLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel inputPanel = new JPanel();
        inputPanel.setOpaque(false);
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel nameLabel = new JLabel("Please enter your name:");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField nameField = new JTextField(20);
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        nameField.setMaximumSize(new Dimension(300, 40));
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));

        JButton enterButton = new JButton("Start Diagnosis >>");
        enterButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        enterButton.setBackground(new Color(46, 204, 113));
        enterButton.setForeground(Color.WHITE);
        enterButton.setFocusPainted(false);
        enterButton.setBorderPainted(false);
        enterButton.setPreferredSize(new Dimension(200, 45));
        enterButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        enterButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        enterButton.addActionListener(e -> {
            patientName = nameField.getText().trim();
            if (patientName.isEmpty()) {
                JOptionPane.showMessageDialog(welcomeDialog,
                        "Please enter your name to continue.",
                        "Name Required",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                welcomeDialog.dispose();
            }
        });

        nameField.addActionListener(e -> enterButton.doClick());

        inputPanel.add(nameLabel);
        inputPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        inputPanel.add(nameField);
        inputPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        inputPanel.add(enterButton);

        JLabel disclaimerLabel = new JLabel("[!] For educational purposes only");
        disclaimerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        disclaimerLabel.setForeground(new Color(241, 196, 15));
        disclaimerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(inputPanel, BorderLayout.CENTER);

        JPanel southPanel = new JPanel();
        southPanel.setOpaque(false);
        southPanel.add(disclaimerLabel);
        mainPanel.add(southPanel, BorderLayout.SOUTH);

        welcomeDialog.add(mainPanel);
        welcomeDialog.setVisible(true);
    }

    private void initializeUI() {
        frame = new JFrame("Medical Diagnosis Expert System - Welcome, " + patientName);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1400, 900);
        frame.setLayout(new BorderLayout());

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        JPanel headerPanel = createHeaderPanel();
        frame.add(headerPanel, BorderLayout.NORTH);

        JPanel infoPanel = createPatientInfoPanel();
        frame.add(infoPanel, BorderLayout.BEFORE_FIRST_LINE);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(500);
        splitPane.setDividerSize(3);

        JPanel leftPanel = createEnhancedSymptomsPanel();
        splitPane.setLeftComponent(leftPanel);

        JPanel rightPanel = createEnhancedResultsPanel();
        splitPane.setRightComponent(rightPanel);

        frame.add(splitPane, BorderLayout.CENTER);

        JPanel buttonPanel = createEnhancedButtonPanel();
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gp = new GradientPaint(0, 0, new Color(41, 128, 185),
                        getWidth(), getHeight(), new Color(52, 73, 94));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setPreferredSize(new Dimension(frame.getWidth(), 100));
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Medical Diagnosis Expert System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitleLabel = new JLabel("Rule-Based Diagnostic Assistant | Forward Chaining Inference Engine | 16 Symptoms | 18+ Diseases");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(236, 240, 241));
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);

        headerPanel.add(textPanel, BorderLayout.CENTER);

        return headerPanel;
    }

    private JPanel createPatientInfoPanel() {
        JPanel infoPanel = new JPanel();
        infoPanel.setBackground(new Color(236, 240, 241));
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(189, 195, 199)),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        infoPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        JLabel iconLabel = new JLabel("[+]");
        iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));

        patientNameLabel = new JLabel("Patient: " + patientName);
        patientNameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        patientNameLabel.setForeground(new Color(44, 62, 80));

        welcomeLabel = new JLabel("Welcome! I'm here to help you with your health concerns.");
        welcomeLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        welcomeLabel.setForeground(new Color(127, 140, 141));

        symptomCountLabel = new JLabel("[*] 0 symptoms selected");
        symptomCountLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        symptomCountLabel.setForeground(new Color(52, 152, 219));

        infoPanel.add(iconLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        infoPanel.add(patientNameLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        infoPanel.add(welcomeLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        infoPanel.add(symptomCountLabel);

        return infoPanel;
    }

    private JPanel createEnhancedSymptomsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(Color.WHITE);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JLabel titleIcon = new JLabel("[+]");
        titleIcon.setFont(new Font("Segoe UI", Font.PLAIN, 20));

        JLabel titleLabel = new JLabel("Select Your Symptoms");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(new Color(44, 62, 80));

        titlePanel.add(titleIcon);
        titlePanel.add(Box.createRigidArea(new Dimension(8, 0)));
        titlePanel.add(titleLabel);

        panel.add(titlePanel, BorderLayout.NORTH);

        // Quick action buttons
        quickActionsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        quickActionsPanel.setBackground(Color.WHITE);
        quickActionsPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        JButton selectAllBtn = createQuickButton("Select All", new Color(52, 152, 219));
        selectAllBtn.addActionListener(e -> selectAllSymptoms(true));

        JButton deselectAllBtn = createQuickButton("Deselect All", new Color(149, 165, 166));
        deselectAllBtn.addActionListener(e -> selectAllSymptoms(false));

        quickActionsPanel.add(selectAllBtn);
        quickActionsPanel.add(Box.createRigidArea(new Dimension(5, 0)));
        quickActionsPanel.add(deselectAllBtn);

        panel.add(quickActionsPanel, BorderLayout.NORTH);

        symptomsPanel = new JPanel();
        symptomsPanel.setLayout(new BoxLayout(symptomsPanel, BoxLayout.Y_AXIS));
        symptomsPanel.setBackground(Color.WHITE);
        symptomsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Get all symptoms from knowledge base
        List<Symptom> allSymptoms = knowledgeBase.getAllSymptoms();

        // Clear existing lists
        symptomCheckboxes.clear();
        symptomList.clear();

        // Define categories with actual symptom indices based on your KnowledgeBase
        // S0: Fever (S1), S1: Cough (S2), S2: Sore Throat (S3), S3: Sneezing (S4)
        // S4: Body Ache (S5), S5: Fatigue (S6), S6: Headache (S7), S7: Runny Nose (S8)
        // S8: Shortness of Breath (S9), S9: Chest Pain (S10), S10: Nausea (S11)
        // S11: High Fever (S12), S12: Itchy Eyes (S13), S13: Chills (S14)
        // S14: Loss of Appetite (S15), S15: Swollen Lymph Nodes (S16)

        addSymptomCategoryWithSymptoms("Fever & Temperature", Arrays.asList(0, 11), allSymptoms);
        addSymptomCategoryWithSymptoms("Respiratory Symptoms", Arrays.asList(1, 2, 3, 7, 8, 9), allSymptoms);
        addSymptomCategoryWithSymptoms("Body Symptoms", Arrays.asList(4, 5, 6, 13), allSymptoms);
        addSymptomCategoryWithSymptoms("Head & Throat", Arrays.asList(2, 6, 15), allSymptoms);
        addSymptomCategoryWithSymptoms("Digestive & Other", Arrays.asList(10, 14), allSymptoms);
        addSymptomCategoryWithSymptoms("Eye & Nose", Arrays.asList(7, 12), allSymptoms);

        JScrollPane scrollPane = new JScrollPane(symptomsPanel);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void addSymptomCategoryWithSymptoms(String categoryName, List<Integer> symptomIndices, List<Symptom> allSymptoms) {
        JPanel categoryPanel = new JPanel();
        categoryPanel.setLayout(new BoxLayout(categoryPanel, BoxLayout.Y_AXIS));
        categoryPanel.setBackground(Color.WHITE);
        categoryPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(230, 230, 230)),
                BorderFactory.createEmptyBorder(10, 5, 10, 5)
        ));

        JLabel categoryLabel = new JLabel(categoryName);
        categoryLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        categoryLabel.setForeground(new Color(52, 73, 94));
        categoryLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));
        categoryPanel.add(categoryLabel);

        for (Integer index : symptomIndices) {
            if (index < allSymptoms.size()) {
                Symptom symptom = allSymptoms.get(index);
                JCheckBox checkBox = new JCheckBox(symptom.getQuestion());
                checkBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                checkBox.setBackground(Color.WHITE);
                checkBox.setForeground(new Color(85, 85, 85));
                checkBox.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 5));
                checkBox.addActionListener(e -> updateSymptomCount());

                // Store the symptom object with the checkbox
                checkBox.putClientProperty("symptom", symptom);

                symptomCheckboxes.add(checkBox);
                symptomList.add(symptom);
                categoryPanel.add(checkBox);
            }
        }

        symptomsPanel.add(categoryPanel);
    }

    private JButton createQuickButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void updateSymptomCount() {
        int count = 0;
        for (JCheckBox cb : symptomCheckboxes) {
            if (cb.isSelected()) count++;
        }
        symptomCountLabel.setText("[*] " + count + " symptom(s) selected");
    }

    private void selectAllSymptoms(boolean select) {
        for (JCheckBox cb : symptomCheckboxes) {
            cb.setSelected(select);
        }
        updateSymptomCount();
    }

    private JPanel createEnhancedResultsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(248, 249, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(new Color(248, 249, 250));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JLabel titleIcon = new JLabel("[R]");
        titleIcon.setFont(new Font("Segoe UI", Font.PLAIN, 20));

        JLabel titleLabel = new JLabel("Diagnosis Results");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(new Color(44, 62, 80));

        titlePanel.add(titleIcon);
        titlePanel.add(Box.createRigidArea(new Dimension(8, 0)));
        titlePanel.add(titleLabel);

        panel.add(titlePanel, BorderLayout.NORTH);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setBackground(Color.WHITE);
        resultArea.setForeground(new Color(33, 33, 33));
        resultArea.setMargin(new Insets(20, 20, 20, 20));
        resultArea.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(null);
        panel.add(scrollPane, BorderLayout.CENTER);

        String initialMessage = String.format(
                "[!] WELCOME, %s!\n\n" +
                        "============================================================\n\n" +
                        "[*] HOW TO USE THIS SYSTEM:\n" +
                        "   1. Select your symptoms from the left panel\n" +
                        "   2. Click 'DIAGNOSE' to get AI-powered analysis\n" +
                        "   3. Click 'SHOW REASONING' to understand the logic\n" +
                        "   4. Use 'CLEAR ALL' to start over\n\n" +
                        "[+] WHAT'S NEW:\n" +
                        "   * Now supports 16 symptoms and 18+ diseases\n" +
                        "   * Even single symptoms will provide a diagnosis\n" +
                        "   * Confidence scores with visual progress bars\n" +
                        "   * Detailed treatment recommendations\n\n" +
                        "[!] IMPORTANT MEDICAL DISCLAIMER:\n" +
                        "   This is an EDUCATIONAL TOOL only.\n" +
                        "   Always consult a qualified healthcare professional.\n\n" +
                        "[+] Stay healthy, %s!",
                patientName, patientName
        );
        resultArea.setText(initialMessage);

        return panel;
    }

    private JPanel createEnhancedButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(Box.createHorizontalGlue());

        JButton diagnoseButton = createStyledButton("DIAGNOSE", new Color(46, 204, 113), 150, 45);
        diagnoseButton.addActionListener(e -> performDiagnosis());

        JButton clearButton = createStyledButton("CLEAR ALL", new Color(231, 76, 60), 140, 45);
        clearButton.addActionListener(e -> clearSymptoms());

        JButton reasoningButton = createStyledButton("SHOW REASONING", new Color(52, 152, 219), 170, 45);
        reasoningButton.addActionListener(e -> showReasoning());

        panel.add(Box.createRigidArea(new Dimension(10, 0)));
        panel.add(diagnoseButton);
        panel.add(Box.createRigidArea(new Dimension(10, 0)));
        panel.add(clearButton);
        panel.add(Box.createRigidArea(new Dimension(10, 0)));
        panel.add(reasoningButton);

        panel.add(Box.createHorizontalGlue());

        return panel;
    }

    private JButton createStyledButton(String text, Color bgColor, int width, int height) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setPreferredSize(new Dimension(width, height));
        button.setMaximumSize(new Dimension(width, height));
        button.setMinimumSize(new Dimension(width, height));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void performDiagnosis() {
        // Clear previous symptoms FIRST
        inferenceEngine.clearSymptoms();

        // Debug output
        System.out.println("\n=== SELECTED SYMPTOMS ===");

        // Add selected symptoms
        for (JCheckBox checkBox : symptomCheckboxes) {
            if (checkBox.isSelected()) {
                // Get symptom from client property
                Symptom symptom = (Symptom) checkBox.getClientProperty("symptom");
                if (symptom != null) {
                    inferenceEngine.addSymptom(symptom);
                    System.out.println("Added: " + symptom.getName());
                }
            }
        }

        System.out.println("Total symptoms in engine: " + inferenceEngine.getObservedSymptoms().size());
        System.out.println("=========================\n");

        if (!inferenceEngine.hasSymptoms()) {
            JOptionPane.showMessageDialog(frame,
                    "[X] Please select at least one symptom to diagnose, " + patientName + ".",
                    "No Symptoms Selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Use the enhanced diagnosis method with percentages
        Map<Disease, Double> diagnosis = inferenceEngine.getDiagnosisWithPercentages();

        StringBuilder results = new StringBuilder();
        results.append(String.format("[R] DIAGNOSIS RESULTS for %s\n", patientName.toUpperCase()));
        results.append("============================================================\n\n");

        if (diagnosis.isEmpty()) {
            results.append("[X] No matching diagnosis found in knowledge base.\n\n");
            results.append("[*] Your reported symptoms:\n");
            for (Symptom symptom : inferenceEngine.getObservedSymptoms()) {
                results.append("   - ").append(symptom.getName()).append("\n");
            }
            results.append("\n[+] SUGGESTION: Try adding more symptoms or consult a healthcare professional.\n");
        } else {
            results.append("[+] POSSIBLE DIAGNOSES (Ranked by Confidence Level)\n\n");
            int rank = 1;
            for (Map.Entry<Disease, Double> entry : diagnosis.entrySet()) {
                Disease disease = entry.getKey();
                int confidence = entry.getValue().intValue();

                results.append(String.format("%d. %s\n", rank, disease.getName()));
                results.append(String.format("   Confidence: %d%%\n", confidence));

                // Visual confidence bar
                results.append("   ");
                int barLength = confidence / 5;
                results.append("[");
                for (int i = 0; i < barLength; i++) results.append("#");
                for (int i = barLength; i < 20; i++) results.append(".");
                results.append(String.format("] %d%%\n", confidence));

                results.append("   Description: ").append(disease.getDescription()).append("\n");
                results.append("   Treatment: ").append(disease.getTreatment()).append("\n");
                results.append("   Recommendations:\n");
                for (String rec : disease.getRecommendations()) {
                    results.append("       - ").append(rec).append("\n");
                }
                results.append("\n");
                rank++;
            }
        }

        results.append("\n============================================================\n");
        results.append("[!] IMPORTANT MEDICAL DISCLAIMER\n");
        results.append("============================================================\n");
        results.append("This expert system is an EDUCATIONAL TOOL only. ");
        results.append("Always consult a qualified healthcare professional for proper medical advice.\n\n");
        results.append("[+] Stay healthy, ").append(patientName).append("!");

        resultArea.setText(results.toString());
        resultArea.setCaretPosition(0);
    }

    private void clearSymptoms() {
        for (JCheckBox checkBox : symptomCheckboxes) {
            checkBox.setSelected(false);
        }
        updateSymptomCount();
        inferenceEngine.clearSymptoms();
        resultArea.setText(String.format(
                "[*] All symptoms cleared, %s.\n\n" +
                        "[*] Select new symptoms and click 'DIAGNOSE' to start a new diagnosis.\n\n" +
                        "[+] Tip: You can select multiple symptoms for more accurate results.\n\n" +
                        "[+] NEW FEATURE: Even a single symptom will now provide a diagnosis!",
                patientName
        ));
    }

    private void showReasoning() {
        // Clear and re-add symptoms to ensure they're current
        inferenceEngine.clearSymptoms();

        for (JCheckBox checkBox : symptomCheckboxes) {
            if (checkBox.isSelected()) {
                Symptom symptom = (Symptom) checkBox.getClientProperty("symptom");
                if (symptom != null) {
                    inferenceEngine.addSymptom(symptom);
                }
            }
        }

        if (!inferenceEngine.hasSymptoms()) {
            JOptionPane.showMessageDialog(frame,
                    "[X] Please select symptoms first to see the reasoning, " + patientName + ".",
                    "No Symptoms Selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String reasoning = inferenceEngine.getReasoning();

        JTextArea reasoningArea = new JTextArea();
        reasoningArea.setEditable(false);
        reasoningArea.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        reasoningArea.setBackground(new Color(248, 249, 250));
        reasoningArea.setForeground(new Color(33, 33, 33));
        reasoningArea.setMargin(new Insets(20, 20, 20, 20));

        reasoningArea.setText(reasoning);
        reasoningArea.setLineWrap(true);
        reasoningArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(reasoningArea);
        scrollPane.setPreferredSize(new Dimension(700, 500));
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199)));

        JOptionPane.showMessageDialog(frame, scrollPane,
                "[?] Diagnostic Reasoning Details", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new MedicalDiagnosisUI();
        });
    }
}