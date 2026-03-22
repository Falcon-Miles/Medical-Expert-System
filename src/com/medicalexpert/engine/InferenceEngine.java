package com.medicalexpert.engine;

import com.medicalexpert.model.*;

import java.util.*;

public class InferenceEngine {
    private KnowledgeBase knowledgeBase;
    private Set<Symptom> observedSymptoms;
    private Map<Disease, Integer> diagnosisScores;

    public InferenceEngine(KnowledgeBase knowledgeBase) {
        this.knowledgeBase = knowledgeBase;
        this.observedSymptoms = new HashSet<>();
        this.diagnosisScores = new HashMap<>();
    }

    public void addSymptom(Symptom symptom) {
        observedSymptoms.add(symptom);
    }

    public void clearSymptoms() {
        observedSymptoms.clear();
        diagnosisScores.clear();
    }

    public Map<Disease, Integer> diagnose() {
        diagnosisScores.clear();

        // Forward chaining: apply all rules
        for (Rule rule : knowledgeBase.getAllRules()) {
            if (rule.isApplicable(new ArrayList<>(observedSymptoms))) {
                Disease disease = rule.getConclusion();
                int currentScore = diagnosisScores.getOrDefault(disease, 0);
                diagnosisScores.put(disease, currentScore + rule.getConfidence());
            }
        }

        // Sort by confidence score
        return sortByConfidence(diagnosisScores);
    }

    private Map<Disease, Integer> sortByConfidence(Map<Disease, Integer> unsortedMap) {
        List<Map.Entry<Disease, Integer>> list = new ArrayList<>(unsortedMap.entrySet());
        list.sort((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue()));

        Map<Disease, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<Disease, Integer> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        return sortedMap;
    }

    public List<Symptom> getRemainingSymptoms() {
        List<Symptom> remaining = new ArrayList<>();
        for (Symptom symptom : knowledgeBase.getAllSymptoms()) {
            if (!observedSymptoms.contains(symptom)) {
                remaining.add(symptom);
            }
        }
        return remaining;
    }

    public String getReasoning() {
        StringBuilder reasoning = new StringBuilder();
        reasoning.append("=== Diagnostic Reasoning ===\n\n");
        reasoning.append("Observed Symptoms:\n");
        for (Symptom symptom : observedSymptoms) {
            reasoning.append("  • ").append(symptom.getName()).append("\n");
        }

        reasoning.append("\nApplied Rules:\n");
        for (Rule rule : knowledgeBase.getAllRules()) {
            if (rule.isApplicable(new ArrayList<>(observedSymptoms))) {
                reasoning.append("  • ").append(rule.getName())
                        .append(" (Confidence: ").append(rule.getConfidence())
                        .append("%) → ").append(rule.getConclusion().getName()).append("\n");
            }
        }

        return reasoning.toString();
    }

    public boolean hasSymptoms() {
        return !observedSymptoms.isEmpty();
    }
}