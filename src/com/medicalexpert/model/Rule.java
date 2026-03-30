package com.medicalexpert.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Rule Class - Represents an IF-THEN rule in the expert system
 *
 * This is the KNOWLEDGE RULE that connects symptoms to diagnoses
 *
 * Structure: IF conditions (symptoms) are met THEN conclude disease
 *
 * Example Rule:
 * IF Fever AND Cough AND Sore Throat
 * THEN Common Cold (85% confidence)
 *
 * This is the core of our EXPERT KNOWLEDGE - it mimics how
 * doctors make diagnostic decisions based on symptoms
 *
 * @author Medical Expert System Team
 */
public class Rule {

    // ===== INSTANCE VARIABLES =====

    /** Name of the rule for identification (e.g., "Cold Diagnosis 1") */
    private String name;

    /**
     * List of conditions (symptoms) that must be true for this rule to fire
     * Using List interface for flexibility
     * All conditions must be present for rule to apply (AND logic)
     */
    private List<Symptom> conditions;

    /**
     * The diagnosis (disease) that this rule concludes
     * When conditions are met, this disease is suggested
     */
    private Disease conclusion;

    /**
     * Confidence level (0-100) showing how reliable this rule is
     * Higher percentage = stronger diagnostic evidence
     * Example: 90% = very confident, 60% = somewhat confident
     */
    private int confidence;

    // ===== CONSTRUCTOR =====

    /**
     * Constructor - Creates a new Rule
     *
     * @param name The rule name (e.g., "Flu Diagnosis 1")
     * @param conclusion The disease diagnosed if rule fires
     * @param confidence How confident we are in this rule (0-100)
     *
     * Example:
     * Rule fluRule = new Rule("Flu Diagnosis", fluDisease, 90);
     */
    public Rule(String name, Disease conclusion, int confidence) {
        this.name = name;
        this.conclusion = conclusion;
        this.confidence = confidence;
        this.conditions = new ArrayList<>();  // Empty list - we'll add conditions later
    }

    // ===== ADD CONDITION METHOD =====

    /**
     * Adds a symptom to the rule's conditions
     * This is like adding "AND" conditions to the IF statement
     *
     * @param symptom The symptom to add as a condition
     *
     * Example:
     * fluRule.addCondition(fever);
     * fluRule.addCondition(cough);
     * // Now rule means: IF fever AND cough THEN flu
     */
    public void addCondition(Symptom symptom) {
        this.conditions.add(symptom);
    }

    // ===== CORE LOGIC METHOD =====

    /**
     * Checks if this rule APPLIES to the observed symptoms
     * This is the FORWARD CHAINING logic!
     *
     * @param observedSymptoms List of symptoms the user has
     * @return true if ALL conditions are present in observed symptoms
     *
     * How it works:
     * - Takes the list of symptoms the user has
     * - Checks if it contains ALL conditions needed by this rule
     * - If yes, rule fires (returns true)
     * - If no, rule doesn't apply (returns false)
     *
     * Example:
     * Rule: needs [Fever, Cough]
     * User has: [Fever, Cough, Headache]
     * Result: TRUE because ALL conditions are present
     *
     * User has: [Fever, Headache]
     * Result: FALSE because Cough is missing
     */
    public boolean isApplicable(List<Symptom> observedSymptoms) {
        // Check if observed symptoms contains ALL required conditions
        // This is AND logic - ALL conditions must be true
        return observedSymptoms.containsAll(conditions);
    }

    // ===== GETTER METHODS =====
    // These allow other classes to READ the rule's data

    /** Gets the rule name for identification */
    public String getName() {
        return name;
    }

    /** Gets all conditions (symptoms) required for this rule */
    public List<Symptom> getConditions() {
        return conditions;
    }

    /** Gets the disease diagnosed by this rule */
    public Disease getConclusion() {
        return conclusion;
    }

    /** Gets the confidence level of this rule */
    public int getConfidence() {
        return confidence;
    }

    // ===== OVERRIDDEN METHODS =====

    /**
     * Returns string representation of the rule
     * Useful for debugging and showing reasoning
     *
     * Example output: "Cold Diagnosis 1 (Confidence: 85%)"
     */
    @Override
    public String toString() {
        return name + " (Confidence: " + confidence + "%)";
    }
}