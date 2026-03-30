package com.medicalexpert.engine;

import com.medicalexpert.model.*;

import java.util.*;

public class InferenceEngine {
    private KnowledgeBase knowledgeBase;
    private Set<Symptom> observedSymptoms;
    private Map<Disease, Integer> diagnosisScores;
    private Map<Disease, List<Symptom>> matchedSymptomsMap;
    private Map<Disease, List<Rule>> appliedRulesMap;

    public InferenceEngine(KnowledgeBase knowledgeBase) {
        this.knowledgeBase = knowledgeBase;
        this.observedSymptoms = new HashSet<>();
        this.diagnosisScores = new HashMap<>();
        this.matchedSymptomsMap = new HashMap<>();
        this.appliedRulesMap = new HashMap<>();
    }

    public void addSymptom(Symptom symptom) {
        observedSymptoms.add(symptom);
    }

    public void clearSymptoms() {
        observedSymptoms.clear();
        diagnosisScores.clear();
        matchedSymptomsMap.clear();
        appliedRulesMap.clear();
    }

    /**
     * Main diagnosis method using forward chaining
     * Now handles 1, 2, and 3+ symptom rules properly
     */
    public Map<Disease, Integer> diagnose() {
        diagnosisScores.clear();
        matchedSymptomsMap.clear();
        appliedRulesMap.clear();

        // Convert observed symptoms to list for rule checking
        List<Symptom> observedList = new ArrayList<>(observedSymptoms);

        // Forward chaining: apply all rules
        for (Rule rule : knowledgeBase.getAllRules()) {
            if (rule.isApplicable(observedList)) {
                Disease disease = rule.getConclusion();
                int currentScore = diagnosisScores.getOrDefault(disease, 0);
                int newScore = currentScore + rule.getConfidence();
                diagnosisScores.put(disease, newScore);

                // Track which symptoms matched for this disease
                List<Symptom> matchedSymptoms = matchedSymptomsMap.getOrDefault(disease, new ArrayList<>());
                for (Symptom condition : rule.getConditions()) {
                    if (observedSymptoms.contains(condition) && !matchedSymptoms.contains(condition)) {
                        matchedSymptoms.add(condition);
                    }
                }
                matchedSymptomsMap.put(disease, matchedSymptoms);

                // Track which rules applied for this disease
                List<Rule> appliedRules = appliedRulesMap.getOrDefault(disease, new ArrayList<>());
                if (!appliedRules.contains(rule)) {
                    appliedRules.add(rule);
                }
                appliedRulesMap.put(disease, appliedRules);
            }
        }

        // Sort by confidence score (highest first)
        return sortByConfidence(diagnosisScores);
    }

    /**
     * Get diagnosis with detailed information including matched symptoms
     */
    public Map<Disease, DiagnosisDetails> getDetailedDiagnosis() {
        // First run diagnosis to update all maps
        diagnose();

        Map<Disease, DiagnosisDetails> detailedResults = new LinkedHashMap<>();

        for (Map.Entry<Disease, Integer> entry : sortByConfidence(diagnosisScores).entrySet()) {
            Disease disease = entry.getKey();
            int totalConfidence = entry.getValue();

            // Calculate average confidence if multiple rules matched
            List<Rule> appliedRules = appliedRulesMap.getOrDefault(disease, new ArrayList<>());
            int averageConfidence = appliedRules.isEmpty() ? totalConfidence :
                    totalConfidence / appliedRules.size();

            // Ensure confidence doesn't exceed 100%
            averageConfidence = Math.min(averageConfidence, 100);

            DiagnosisDetails details = new DiagnosisDetails(
                    disease,
                    averageConfidence,
                    matchedSymptomsMap.getOrDefault(disease, new ArrayList<>()),
                    appliedRules
            );
            detailedResults.put(disease, details);
        }

        return detailedResults;
    }

    /**
     * Get diagnosis with confidence scores (maintains original method signature)
     */
    private Map<Disease, Integer> sortByConfidence(Map<Disease, Integer> unsortedMap) {
        List<Map.Entry<Disease, Integer>> list = new ArrayList<>(unsortedMap.entrySet());
        list.sort((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue()));

        Map<Disease, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<Disease, Integer> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        return sortedMap;
    }

    /**
     * Get diagnosis with confidence as percentage (0-100)
     */
    public Map<Disease, Double> getDiagnosisWithPercentages() {
        Map<Disease, Integer> rawResults = diagnose();
        Map<Disease, Double> percentageResults = new LinkedHashMap<>();

        int maxScore = 0;
        for (int score : rawResults.values()) {
            maxScore = Math.max(maxScore, score);
        }

        for (Map.Entry<Disease, Integer> entry : rawResults.entrySet()) {
            double percentage = maxScore > 0 ? (entry.getValue() * 100.0) / maxScore : 0;
            percentage = Math.min(percentage, 100.0); // Cap at 100%
            percentageResults.put(entry.getKey(), percentage);
        }

        return percentageResults;
    }

    /**
     * Get the best diagnosis (highest confidence)
     */
    public DiagnosisDetails getBestDiagnosis() {
        Map<Disease, DiagnosisDetails> detailedResults = getDetailedDiagnosis();

        if (detailedResults.isEmpty()) {
            return null;
        }

        // Return the first (highest confidence) diagnosis
        return detailedResults.values().iterator().next();
    }

    /**
     * Get explanation for a specific diagnosis
     */
    public String getExplanation(Disease disease) {
        Map<Disease, DiagnosisDetails> detailedResults = getDetailedDiagnosis();
        DiagnosisDetails details = detailedResults.get(disease);

        if (details == null) {
            return "No diagnosis found for " + disease.getName();
        }

        StringBuilder explanation = new StringBuilder();
        explanation.append("=".repeat(50)).append("\n");
        explanation.append("DIAGNOSIS DETAILS\n");
        explanation.append("=".repeat(50)).append("\n\n");

        explanation.append("DISEASE: ").append(details.getDisease().getName()).append("\n");
        explanation.append("DESCRIPTION: ").append(details.getDisease().getDescription()).append("\n\n");

        explanation.append("CONFIDENCE: ").append(details.getConfidence()).append("%\n");
        explanation.append(getConfidenceBar(details.getConfidence())).append("\n\n");

        explanation.append("MATCHED SYMPTOMS:\n");
        for (Symptom symptom : details.getMatchedSymptoms()) {
            explanation.append("   - ").append(symptom.getName()).append("\n");
        }
        explanation.append("\n");

        explanation.append("APPLIED RULES:\n");
        for (Rule rule : details.getAppliedRules()) {
            explanation.append("   * ").append(rule.getName())
                    .append(" (Confidence: ").append(rule.getConfidence()).append("%)\n");
            explanation.append("     Conditions: ");
            List<Symptom> conditions = rule.getConditions();
            for (int i = 0; i < conditions.size(); i++) {
                explanation.append(conditions.get(i).getName());
                if (i < conditions.size() - 1) {
                    explanation.append(", ");
                }
            }
            explanation.append("\n");
        }
        explanation.append("\n");

        explanation.append("RECOMMENDATIONS:\n");
        for (String recommendation : details.getDisease().getRecommendations()) {
            explanation.append("   - ").append(recommendation).append("\n");
        }
        explanation.append("\n");

        explanation.append("DISCLAIMER: This is for educational purposes only.\n");
        explanation.append("Please consult a healthcare professional for medical advice.\n");
        explanation.append("=".repeat(50)).append("\n");

        return explanation.toString();
    }

    /**
     * Get summary of all diagnoses
     */
    public String getDiagnosisSummary() {
        Map<Disease, DiagnosisDetails> detailedResults = getDetailedDiagnosis();

        if (detailedResults.isEmpty()) {
            return "[X] No matching diagnosis found.\n\n" +
                    "Possible reasons:\n" +
                    "* Symptoms may not match our knowledge base\n" +
                    "* You may have a condition not in our system\n\n" +
                    "[+] Tip: Try selecting more symptoms to improve diagnosis accuracy.\n\n" +
                    "[!] Please consult a healthcare professional for medical advice.";
        }

        StringBuilder summary = new StringBuilder();
        summary.append("=".repeat(50)).append("\n");
        summary.append("DIAGNOSIS RESULTS\n");
        summary.append("=".repeat(50)).append("\n\n");

        summary.append("[*] Your symptoms: ");
        List<Symptom> symptoms = new ArrayList<>(observedSymptoms);
        for (int i = 0; i < symptoms.size(); i++) {
            summary.append(symptoms.get(i).getName());
            if (i < symptoms.size() - 1) {
                summary.append(", ");
            }
        }
        summary.append("\n\n");

        summary.append("[+] Possible diagnoses (").append(detailedResults.size()).append(" found):\n\n");

        int rank = 1;
        for (Map.Entry<Disease, DiagnosisDetails> entry : detailedResults.entrySet()) {
            DiagnosisDetails details = entry.getValue();
            summary.append(rank++).append(". ");
            summary.append(details.getDisease().getName());
            summary.append(" - ").append(details.getConfidence()).append("% confidence\n");
            summary.append("   Based on: ");

            List<Symptom> matchedSymptoms = details.getMatchedSymptoms();
            for (int i = 0; i < matchedSymptoms.size(); i++) {
                summary.append(matchedSymptoms.get(i).getName());
                if (i < matchedSymptoms.size() - 1) {
                    summary.append(", ");
                }
            }
            summary.append("\n\n");
        }

        summary.append("-".repeat(50)).append("\n");
        summary.append("[!] Remember: This is for educational purposes only!\n");

        return summary.toString();
    }

    /**
     * Create a visual confidence bar
     */
    private String getConfidenceBar(double confidence) {
        int barLength = 20;
        int filledLength = (int) (confidence / 100 * barLength);

        StringBuilder bar = new StringBuilder("Confidence: [");
        for (int i = 0; i < barLength; i++) {
            if (i < filledLength) {
                bar.append("#");
            } else {
                bar.append(".");
            }
        }
        bar.append("] ").append(String.format("%.0f", confidence)).append("%");

        return bar.toString();
    }

    /**
     * Suggest additional symptoms that could help improve diagnosis
     */
    public List<Symptom> suggestAdditionalSymptoms(int maxSuggestions) {
        if (observedSymptoms.isEmpty()) {
            // Return most common symptoms if no symptoms selected
            List<Symptom> allSymptoms = knowledgeBase.getAllSymptoms();
            return allSymptoms.subList(0, Math.min(maxSuggestions, allSymptoms.size()));
        }

        Set<String> observedSymptomIds = new HashSet<>();
        for (Symptom s : observedSymptoms) {
            observedSymptomIds.add(s.getId());
        }

        Map<Symptom, Integer> symptomScores = new HashMap<>();

        for (Rule rule : knowledgeBase.getAllRules()) {
            List<Symptom> conditions = rule.getConditions();
            List<Symptom> missingConditions = new ArrayList<>();
            int matchedCount = 0;

            for (Symptom condition : conditions) {
                if (observedSymptomIds.contains(condition.getId())) {
                    matchedCount++;
                } else {
                    missingConditions.add(condition);
                }
            }

            // If we have at least one symptom matched and missing 1-2 symptoms
            if (matchedCount > 0 && missingConditions.size() <= 2) {
                for (Symptom missing : missingConditions) {
                    int score = symptomScores.getOrDefault(missing, 0);
                    // Higher score for rules with higher confidence and fewer missing symptoms
                    int addScore = rule.getConfidence() / Math.max(1, missingConditions.size());
                    symptomScores.put(missing, score + addScore);
                }
            }
        }

        // Sort by score and return top suggestions
        List<Map.Entry<Symptom, Integer>> sorted = new ArrayList<>(symptomScores.entrySet());
        sorted.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        List<Symptom> suggestions = new ArrayList<>();
        for (int i = 0; i < Math.min(maxSuggestions, sorted.size()); i++) {
            suggestions.add(sorted.get(i).getKey());
        }

        return suggestions;
    }

    /**
     * Get all possible diagnoses for a specific symptom
     */
    public List<Disease> getPossibleDiagnosesForSymptom(Symptom symptom) {
        Set<Disease> possibleDiseases = new HashSet<>();

        for (Rule rule : knowledgeBase.getAllRules()) {
            for (Symptom condition : rule.getConditions()) {
                if (condition.getId().equals(symptom.getId())) {
                    possibleDiseases.add(rule.getConclusion());
                    break;
                }
            }
        }

        List<Disease> result = new ArrayList<>(possibleDiseases);
        result.sort((d1, d2) -> d1.getName().compareTo(d2.getName()));

        return result;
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

    /**
     * Enhanced reasoning string that only shows symptoms you actually selected
     */
    public String getReasoning() {
        if (observedSymptoms.isEmpty()) {
            return "No symptoms entered. Please select at least one symptom to get a diagnosis.";
        }

        Map<Disease, DiagnosisDetails> detailedResults = getDetailedDiagnosis();

        StringBuilder reasoning = new StringBuilder();
        reasoning.append("=".repeat(50)).append("\n");
        reasoning.append("DIAGNOSTIC REASONING\n");
        reasoning.append("=".repeat(50)).append("\n\n");

        // ONLY show symptoms that were actually selected by the user
        reasoning.append("OBSERVED SYMPTOMS (Selected by user):\n");
        for (Symptom symptom : observedSymptoms) {
            reasoning.append("   - ").append(symptom.getName()).append("\n");
        }
        reasoning.append("\n");

        reasoning.append("APPLIED RULES:\n");
        boolean hasRules = false;

        for (Map.Entry<Disease, DiagnosisDetails> entry : detailedResults.entrySet()) {
            DiagnosisDetails details = entry.getValue();
            if (!details.getAppliedRules().isEmpty()) {
                hasRules = true;
                reasoning.append("\n   ").append(entry.getKey().getName()).append(":\n");
                for (Rule rule : details.getAppliedRules()) {
                    List<Symptom> conditions = rule.getConditions();

                    // Check which conditions are present in observed symptoms
                    List<String> presentConditions = new ArrayList<>();
                    List<String> missingConditions = new ArrayList<>();

                    for (Symptom condition : conditions) {
                        if (observedSymptoms.contains(condition)) {
                            presentConditions.add(condition.getName());
                        } else {
                            missingConditions.add(condition.getName());
                        }
                    }

                    // Only show if at least one condition matches
                    if (!presentConditions.isEmpty()) {
                        reasoning.append("      - ").append(rule.getName())
                                .append(" (Confidence: ").append(rule.getConfidence()).append("%)\n");
                        reasoning.append("        Required symptoms: ");
                        List<String> conditionNames = new ArrayList<>();
                        for (Symptom c : conditions) {
                            conditionNames.add(c.getName());
                        }
                        reasoning.append(String.join(", ", conditionNames)).append("\n");
                        reasoning.append("        Present: ").append(String.join(", ", presentConditions)).append("\n");
                        if (!missingConditions.isEmpty()) {
                            reasoning.append("        Missing: ").append(String.join(", ", missingConditions)).append("\n");
                        }
                    }
                }
            }
        }

        if (!hasRules) {
            reasoning.append("\n   No rules matched any of your selected symptoms.\n");
            reasoning.append("   Try adding more symptoms for a more accurate diagnosis.\n");
        }

        reasoning.append("\n").append("=".repeat(50)).append("\n");
        reasoning.append("FORWARD CHAINING EXPLANATION:\n");
        reasoning.append("- The system starts with your selected symptoms\n");
        reasoning.append("- It finds all rules that match at least one symptom\n");
        reasoning.append("- Each matching rule contributes to a diagnosis\n");
        reasoning.append("- Diagnoses are ranked by total confidence score\n");
        reasoning.append("=".repeat(50)).append("\n");

        return reasoning.toString();
    }

    public boolean hasSymptoms() {
        return !observedSymptoms.isEmpty();
    }

    public Set<Symptom> getObservedSymptoms() {
        return observedSymptoms;
    }

    public Map<Disease, List<Symptom>> getMatchedSymptomsMap() {
        return matchedSymptomsMap;
    }

    public Map<Disease, List<Rule>> getAppliedRulesMap() {
        return appliedRulesMap;
    }
}