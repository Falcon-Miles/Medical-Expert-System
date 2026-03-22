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
    private java.util.List<JCheckBox> symptomCheckboxes;
    private String patientName;
    private JLabel patientNameLabel;
    private JLabel welcomeLabel;

    public MedicalDiagnosisUI() {
        knowledgeBase = new KnowledgeBase();
        inferenceEngine = new InferenceEngine(knowledgeBase);
        symptomCheckboxes = new ArrayList<>();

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
        welcomeDialog.setSize(500, 400);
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

        JLabel titleLabel = new JLabel("[H] Medical Diagnosis Expert System");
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
        frame.setSize(1200, 800);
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
        splitPane.setDividerLocation(450);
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

        JLabel titleLabel = new JLabel("[H] Medical Diagnosis Expert System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitleLabel = new JLabel("Rule-Based Diagnostic Assistant | Forward Chaining Inference Engine");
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

        JLabel iconLabel = new JLabel("[@]");
        iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));

        patientNameLabel = new JLabel("Patient: " + patientName);
        patientNameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        patientNameLabel.setForeground(new Color(44, 62, 80));

        welcomeLabel = new JLabel("Welcome! I'm here to help you with your health concerns.");
        welcomeLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        welcomeLabel.setForeground(new Color(127, 140, 141));

        infoPanel.add(iconLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        infoPanel.add(patientNameLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        infoPanel.add(welcomeLabel);

        return infoPanel;
    }

    private JPanel createEnhancedSymptomsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(Color.WHITE);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JLabel titleIcon = new JLabel("[*]");
        titleIcon.setFont(new Font("Segoe UI", Font.PLAIN, 20));

        JLabel titleLabel = new JLabel("Select Your Symptoms");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(new Color(44, 62, 80));

        titlePanel.add(titleIcon);
        titlePanel.add(Box.createRigidArea(new Dimension(8, 0)));
        titlePanel.add(titleLabel);

        panel.add(titlePanel, BorderLayout.NORTH);

        symptomsPanel = new JPanel();
        symptomsPanel.setLayout(new BoxLayout(symptomsPanel, BoxLayout.Y_AXIS));
        symptomsPanel.setBackground(Color.WHITE);
        symptomsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        addSymptomCategory("[C] Common Symptoms", Arrays.asList(0, 1, 2, 3));
        addSymptomCategory("[B] Body Symptoms", Arrays.asList(4, 5, 6));
        addSymptomCategory("[R] Respiratory Symptoms", Arrays.asList(7, 8, 9));
        addSymptomCategory("[O] Other Symptoms", Arrays.asList(10, 11));

        JScrollPane scrollPane = new JScrollPane(symptomsPanel);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void addSymptomCategory(String categoryName, List<Integer> symptomIndices) {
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
            Symptom symptom = knowledgeBase.getAllSymptoms().get(index);
            JCheckBox checkBox = new JCheckBox(symptom.getQuestion());
            checkBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            checkBox.setBackground(Color.WHITE);
            checkBox.setForeground(new Color(85, 85, 85));
            checkBox.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 5));
            symptomCheckboxes.add(checkBox);
            categoryPanel.add(checkBox);
        }

        symptomsPanel.add(categoryPanel);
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
                "[!] Welcome, %s!\n\n" +
                        "========================================\n\n" +
                        "[*] How to use this system:\n" +
                        "1. Select your symptoms from the left panel\n" +
                        "2. Click 'DIAGNOSE' to get analysis\n" +
                        "3. Click 'SHOW REASONING' to understand the logic\n" +
                        "4. Use 'CLEAR ALL' to start over\n\n" +
                        "[+] The system will provide:\n" +
                        "   - Possible diagnoses with confidence levels\n" +
                        "   - Detailed descriptions of conditions\n" +
                        "   - Treatment recommendations\n" +
                        "   - Self-care advice\n\n" +
                        "[!] IMPORTANT: This is an educational tool only.\n" +
                        "    Always consult a healthcare professional for medical advice.",
                patientName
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

        JButton diagnoseButton = createStyledButton("[D] DIAGNOSE", new Color(46, 204, 113), 160, 50);
        diagnoseButton.addActionListener(e -> performDiagnosis());

        JButton clearButton = createStyledButton("[X] CLEAR ALL", new Color(231, 76, 60), 160, 50);
        clearButton.addActionListener(e -> clearSymptoms());

        JButton reasoningButton = createStyledButton("[?] SHOW REASONING", new Color(52, 152, 219), 200, 50);
        reasoningButton.addActionListener(e -> showReasoning());

        panel.add(Box.createRigidArea(new Dimension(15, 0)));
        panel.add(diagnoseButton);
        panel.add(Box.createRigidArea(new Dimension(15, 0)));
        panel.add(clearButton);
        panel.add(Box.createRigidArea(new Dimension(15, 0)));
        panel.add(reasoningButton);
        panel.add(Box.createRigidArea(new Dimension(15, 0)));

        panel.add(Box.createHorizontalGlue());

        return panel;
    }

    private JButton createStyledButton(String text, Color bgColor, int width, int height) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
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
        inferenceEngine.clearSymptoms();

        for (int i = 0; i < symptomCheckboxes.size(); i++) {
            if (symptomCheckboxes.get(i).isSelected()) {
                Symptom symptom = knowledgeBase.getAllSymptoms().get(i);
                inferenceEngine.addSymptom(symptom);
            }
        }

        if (!inferenceEngine.hasSymptoms()) {
            JOptionPane.showMessageDialog(frame,
                    "[X] Please select at least one symptom to diagnose, " + patientName + ".",
                    "No Symptoms Selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Map<Disease, Integer> diagnosis = inferenceEngine.diagnose();

        StringBuilder results = new StringBuilder();
        results.append(String.format("[R] DIAGNOSIS RESULTS for %s\n", patientName.toUpperCase()));
        results.append("============================================================\n\n");

        if (diagnosis.isEmpty()) {
            results.append("[!] No matching diagnosis found in knowledge base.\n\n");
            results.append("[*] Your reported symptoms:\n");
            for (int i = 0; i < symptomCheckboxes.size(); i++) {
                if (symptomCheckboxes.get(i).isSelected()) {
                    results.append("    - ").append(knowledgeBase.getAllSymptoms().get(i).getName()).append("\n");
                }
            }
            results.append("\n[+] Recommendation: Please consult a healthcare professional ");
            results.append("for proper medical diagnosis and treatment.\n");
        } else {
            results.append("[+] POSSIBLE DIAGNOSES (Ranked by Confidence Level)\n\n");
            int rank = 1;
            for (Map.Entry<Disease, Integer> entry : diagnosis.entrySet()) {
                Disease disease = entry.getKey();
                int confidence = Math.min(entry.getValue(), 100);

                results.append(String.format("%d. %s\n", rank, disease.getName()));
                results.append(String.format("   [C] Confidence: %d%%\n", confidence));

                results.append("   [|] ");
                int barLength = confidence / 5;
                for (int i = 0; i < barLength; i++) results.append("#");
                for (int i = barLength; i < 20; i++) results.append(".");
                results.append(String.format(" %d%%\n", confidence));

                results.append("   [D] Description: ").append(disease.getDescription()).append("\n");
                results.append("   [T] Treatment: ").append(disease.getTreatment()).append("\n");
                results.append("   [*] Recommendations:\n");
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
        inferenceEngine.clearSymptoms();
        resultArea.setText(String.format(
                "[*] All symptoms cleared, %s.\n\n[*] Select new symptoms and click 'DIAGNOSE' to start a new diagnosis.\n\n[+] Tip: You can select multiple symptoms for more accurate results.",
                patientName
        ));
    }

    private void showReasoning() {
        inferenceEngine.clearSymptoms();
        for (int i = 0; i < symptomCheckboxes.size(); i++) {
            if (symptomCheckboxes.get(i).isSelected()) {
                Symptom symptom = knowledgeBase.getAllSymptoms().get(i);
                inferenceEngine.addSymptom(symptom);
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

        String formattedReasoning = String.format(
                "[?] DIAGNOSTIC REASONING PROCESS for %s\n" +
                        "============================================================\n\n%s\n\n" +
                        "============================================================\n\n" +
                        "[*] How Forward Chaining Works:\n" +
                        "1. The system starts with your observed symptoms\n" +
                        "2. It applies all rules where conditions are met\n" +
                        "3. Each rule contributes confidence to a diagnosis\n" +
                        "4. Diagnoses are ranked by total confidence score\n\n" +
                        "[+] This demonstrates rule-based expert system inference!",
                patientName, reasoning
        );

        reasoningArea.setText(formattedReasoning);
        reasoningArea.setLineWrap(true);
        reasoningArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(reasoningArea);
        scrollPane.setPreferredSize(new Dimension(650, 500));
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199)));

        JOptionPane.showMessageDialog(frame, scrollPane,
                "[?] Diagnostic Reasoning Details", JOptionPane.INFORMATION_MESSAGE);
    }
}