package com.medicalexpert.model;

import java.util.List;

public class DiagnosisDetails {
    private Disease disease;
    private int confidence;
    private List<Symptom> matchedSymptoms;
    private List<Rule> appliedRules;

    public DiagnosisDetails(Disease disease, int confidence,
                            List<Symptom> matchedSymptoms, List<Rule> appliedRules) {
        this.disease = disease;
        this.confidence = confidence;
        this.matchedSymptoms = matchedSymptoms;
        this.appliedRules = appliedRules;
    }

    public Disease getDisease() {
        return disease;
    }

    public void setDisease(Disease disease) {
        this.disease = disease;
    }

    public int getConfidence() {
        return confidence;
    }

    public void setConfidence(int confidence) {
        this.confidence = confidence;
    }

    public List<Symptom> getMatchedSymptoms() {
        return matchedSymptoms;
    }

    public void setMatchedSymptoms(List<Symptom> matchedSymptoms) {
        this.matchedSymptoms = matchedSymptoms;
    }

    public List<Rule> getAppliedRules() {
        return appliedRules;
    }

    public void setAppliedRules(List<Rule> appliedRules) {
        this.appliedRules = appliedRules;
    }
}