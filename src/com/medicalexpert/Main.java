package com.medicalexpert;

import com.medicalexpert.ui.MedicalDiagnosisUI;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Run GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new MedicalDiagnosisUI();
        });
    }
}