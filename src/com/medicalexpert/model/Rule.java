package com.medicalexpert.model;

import java.util.ArrayList;
import java.util.List;

public class Rule {
    private String name;
    private List<Symptom> conditions;
    private Disease conclusion;
    private int confidence; // 0-100

    public Rule(String name, Disease conclusion, int confidence) {
        this.name = name;
        this.conditions = new ArrayList<>();
        this.conclusion = conclusion;
        this.confidence = confidence;
    }

    public void addCondition(Symptom symptom) {
        this.conditions.add(symptom);
    }

    public String getName() { return name; }
    public List<Symptom> getConditions() { return conditions; }
    public Disease getConclusion() { return conclusion; }
    public int getConfidence() { return confidence; }

    public boolean isApplicable(List<Symptom> observedSymptoms) {
        return observedSymptoms.containsAll(conditions);
    }

    @Override
    public String toString() {
        return name + " (Confidence: " + confidence + "%)";
    }
}