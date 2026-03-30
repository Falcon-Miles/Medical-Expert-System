package com.medicalexpert.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Disease Class - Represents a medical condition/diagnosis
 *
 * This class stores all information about a disease including:
 * - Name of the disease
 * - Detailed description
 * - Treatment recommendations
 * - Self-care tips
 *
 * This is part of the KNOWLEDGE BASE component of our Expert System
 * Each disease object contains the expert knowledge that will be
 * presented to the user when a diagnosis is made
 *
 * @author Medical Expert System Team
 */
public class Disease {

    // ===== INSTANCE VARIABLES =====
    // These store the actual data for each disease

    /** The name of the disease (e.g., "Common Cold", "Influenza") */
    private String name;

    /** Detailed medical description of the disease */
    private String description;

    /** Recommended treatment plan for the disease */
    private String treatment;

    /**
     * List of self-care recommendations
     * Using List interface (contract) with ArrayList implementation
     * This allows flexibility to change to LinkedList later if needed
     */
    private List<String> recommendations;

    // ===== CONSTRUCTOR =====
    // Special method that runs when creating a new Disease object
    // Initializes all the disease information

    /**
     * Constructor - Creates a new Disease object
     *
     * @param name The name of the disease
     * @param description Detailed description of the disease
     * @param treatment Treatment information
     *
     * Example:
     * Disease cold = new Disease("Common Cold",
     *     "Viral infection of upper respiratory tract",
     *     "Rest and over-the-counter medications");
     */
    public Disease(String name, String description, String treatment) {
        this.name = name;                    // Set the disease name
        this.description = description;      // Set the description
        this.treatment = treatment;          // Set the treatment
        this.recommendations = new ArrayList<>();  // Create empty list for recommendations
    }

    // ===== GETTER METHODS =====
    // These methods allow OTHER classes to READ the private variables
    // This is called ENCAPSULATION - hiding data but providing controlled access

    /**
     * Gets the name of the disease
     * Used when displaying the diagnosis title
     *
     * @return The disease name (e.g., "Influenza (Flu)")
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the description of the disease
     * Used to explain what the disease is to the user
     *
     * @return Detailed disease description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Gets the treatment information
     * Provides medical guidance on how to manage the condition
     *
     * @return Treatment recommendations
     */
    public String getTreatment() {
        return treatment;
    }

    /**
     * Gets all self-care recommendations
     * Returns the entire list of tips for the patient
     *
     * @return List of recommendations
     */
    public List<String> getRecommendations() {
        return recommendations;
    }

    // ===== SETTER/UTILITY METHODS =====

    /**
     * Adds a self-care recommendation to the disease
     * This allows us to add multiple tips for each disease
     *
     * Example:
     * cold.addRecommendation("Get plenty of rest");
     * cold.addRecommendation("Drink warm fluids");
     *
     * @param recommendation A self-care tip (e.g., "Stay hydrated")
     */
    public void addRecommendation(String recommendation) {
        this.recommendations.add(recommendation);
        // The ArrayList automatically grows to accommodate new items
    }

    // ===== OVERRIDDEN METHODS =====

    /**
     * toString method - Overrides the default Object.toString()
     * When we print a Disease object, it shows the NAME instead of memory address
     *
     * Without this: System.out.println(cold) would show: Disease@15db9742
     * With this:    System.out.println(cold) shows: Common Cold
     *
     * @return The disease name for easy display
     */
    @Override
    public String toString() {
        return name;  // Returns just the name for simple display
    }
}