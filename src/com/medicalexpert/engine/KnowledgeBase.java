package com.medicalexpert.engine;

import com.medicalexpert.model.*;

import java.util.*;

public class KnowledgeBase {
    private List<Symptom> allSymptoms;
    private List<Disease> allDiseases;
    private List<Rule> rules;

    public KnowledgeBase() {
        allSymptoms = new ArrayList<>();
        allDiseases = new ArrayList<>();
        rules = new ArrayList<>();
        initializeKnowledge();
    }

    private void initializeKnowledge() {
        initializeSymptoms();
        initializeDiseases();
        initializeRules();
    }

    private void initializeSymptoms() {
        allSymptoms.add(new Symptom("S1", "Fever", "Do you have fever?"));
        allSymptoms.add(new Symptom("S2", "Cough", "Do you have cough?"));
        allSymptoms.add(new Symptom("S3", "Sore Throat", "Do you have sore throat?"));
        allSymptoms.add(new Symptom("S4", "Sneezing", "Are you sneezing frequently?"));
        allSymptoms.add(new Symptom("S5", "Body Ache", "Do you have body aches?"));
        allSymptoms.add(new Symptom("S6", "Fatigue", "Do you feel fatigued?"));
        allSymptoms.add(new Symptom("S7", "Headache", "Do you have headache?"));
        allSymptoms.add(new Symptom("S8", "Runny Nose", "Do you have runny nose?"));
        allSymptoms.add(new Symptom("S9", "Shortness of Breath", "Do you have shortness of breath?"));
        allSymptoms.add(new Symptom("S10", "Chest Pain", "Do you have chest pain?"));
        allSymptoms.add(new Symptom("S11", "Nausea", "Do you feel nauseous?"));
        allSymptoms.add(new Symptom("S12", "High Fever", "Do you have high fever (above 101°F)?"));
    }

    private void initializeDiseases() {
        Disease commonCold = new Disease("Common Cold",
                "A viral infection of the upper respiratory tract",
                "Rest, stay hydrated, and over-the-counter cold medications");
        commonCold.addRecommendation("Get plenty of rest");
        commonCold.addRecommendation("Drink warm fluids like tea or soup");
        commonCold.addRecommendation("Use saline nasal spray for congestion");
        commonCold.addRecommendation("Consider over-the-counter cold medications");
        allDiseases.add(commonCold);

        Disease flu = new Disease("Influenza (Flu)",
                "A viral infection affecting the respiratory system",
                "Antiviral medications, rest, and fluids");
        flu.addRecommendation("Get medical attention if symptoms are severe");
        flu.addRecommendation("Take antiviral medication as prescribed");
        flu.addRecommendation("Stay home to prevent spreading to others");
        flu.addRecommendation("Rest and stay hydrated");
        allDiseases.add(flu);

        Disease allergies = new Disease("Allergies",
                "Immune system reaction to foreign substances like pollen or dust",
                "Antihistamines, avoiding allergens");
        allergies.addRecommendation("Identify and avoid triggers");
        allergies.addRecommendation("Use air purifiers at home");
        allergies.addRecommendation("Take antihistamines as needed");
        allergies.addRecommendation("Consider allergy testing");
        allDiseases.add(allergies);

        Disease bronchitis = new Disease("Bronchitis",
                "Inflammation of the bronchial tubes",
                "Rest, fluids, and possibly bronchodilators");
        bronchitis.addRecommendation("Avoid smoke and irritants");
        bronchitis.addRecommendation("Use a humidifier");
        bronchitis.addRecommendation("Complete prescribed medications");
        bronchitis.addRecommendation("Practice deep breathing exercises");
        allDiseases.add(bronchitis);

        Disease sinusitis = new Disease("Sinusitis",
                "Inflammation of the sinuses",
                "Nasal decongestants, steam inhalation");
        sinusitis.addRecommendation("Apply warm compresses to face");
        sinusitis.addRecommendation("Use saline nasal spray");
        sinusitis.addRecommendation("Stay hydrated");
        sinusitis.addRecommendation("Use a humidifier");
        allDiseases.add(sinusitis);

        Disease strepThroat = new Disease("Strep Throat",
                "Bacterial infection of the throat",
                "Antibiotics, pain relievers");
        strepThroat.addRecommendation("Complete full course of antibiotics");
        strepThroat.addRecommendation("Gargle with warm salt water");
        strepThroat.addRecommendation("Replace toothbrush after treatment");
        strepThroat.addRecommendation("Rest your voice");
        allDiseases.add(strepThroat);

        Disease pneumonia = new Disease("Pneumonia",
                "Infection that inflames air sacs in one or both lungs",
                "Antibiotics, rest, and medical supervision");
        pneumonia.addRecommendation("Seek immediate medical attention");
        pneumonia.addRecommendation("Complete full course of antibiotics");
        pneumonia.addRecommendation("Get plenty of rest");
        pneumonia.addRecommendation("Stay hydrated");
        allDiseases.add(pneumonia);

        Disease covid19 = new Disease("Possible COVID-19",
                "Viral respiratory illness caused by coronavirus",
                "Isolate, rest, and consult healthcare provider");
        covid19.addRecommendation("Get tested for COVID-19");
        covid19.addRecommendation("Isolate to prevent spread");
        covid19.addRecommendation("Monitor oxygen levels");
        covid19.addRecommendation("Seek emergency care for breathing difficulties");
        allDiseases.add(covid19);

        Disease asthma = new Disease("Asthma",
                "Chronic lung disease causing breathing difficulties",
                "Use prescribed inhalers, avoid triggers");
        asthma.addRecommendation("Use rescue inhaler as prescribed");
        asthma.addRecommendation("Identify and avoid triggers");
        asthma.addRecommendation("Follow asthma action plan");
        asthma.addRecommendation("Regular check-ups with pulmonologist");
        allDiseases.add(asthma);

        Disease fatigue = new Disease("Chronic Fatigue",
                "Persistent tiredness affecting daily activities",
                "Rest, stress management, healthy diet");
        fatigue.addRecommendation("Establish regular sleep schedule");
        fatigue.addRecommendation("Exercise moderately");
        fatigue.addRecommendation("Reduce stress");
        fatigue.addRecommendation("Consult doctor if persistent");
        allDiseases.add(fatigue);
    }

    private void initializeRules() {
        // Common Cold Rules
        Rule coldRule1 = new Rule("Cold Diagnosis 1", getDiseaseByName("Common Cold"), 85);
        coldRule1.addCondition(getSymptomById("S1")); // Fever
        coldRule1.addCondition(getSymptomById("S2")); // Cough
        coldRule1.addCondition(getSymptomById("S3")); // Sore Throat
        rules.add(coldRule1);

        Rule coldRule2 = new Rule("Cold Diagnosis 2", getDiseaseByName("Common Cold"), 70);
        coldRule2.addCondition(getSymptomById("S2")); // Cough
        coldRule2.addCondition(getSymptomById("S8")); // Runny Nose
        coldRule2.addCondition(getSymptomById("S3")); // Sore Throat
        rules.add(coldRule2);

        Rule coldRule3 = new Rule("Cold Diagnosis 3", getDiseaseByName("Common Cold"), 65);
        coldRule3.addCondition(getSymptomById("S4")); // Sneezing
        coldRule3.addCondition(getSymptomById("S8")); // Runny Nose
        rules.add(coldRule3);

        // Flu Rules
        Rule fluRule1 = new Rule("Flu Diagnosis 1", getDiseaseByName("Influenza (Flu)"), 90);
        fluRule1.addCondition(getSymptomById("S12")); // High Fever
        fluRule1.addCondition(getSymptomById("S2")); // Cough
        fluRule1.addCondition(getSymptomById("S5")); // Body Ache
        rules.add(fluRule1);

        Rule fluRule2 = new Rule("Flu Diagnosis 2", getDiseaseByName("Influenza (Flu)"), 85);
        fluRule2.addCondition(getSymptomById("S1")); // Fever
        fluRule2.addCondition(getSymptomById("S5")); // Body Ache
        fluRule2.addCondition(getSymptomById("S6")); // Fatigue
        rules.add(fluRule2);

        Rule fluRule3 = new Rule("Flu Diagnosis 3", getDiseaseByName("Influenza (Flu)"), 75);
        fluRule3.addCondition(getSymptomById("S1")); // Fever
        fluRule3.addCondition(getSymptomById("S2")); // Cough
        fluRule3.addCondition(getSymptomById("S6")); // Fatigue
        fluRule3.addCondition(getSymptomById("S7")); // Headache
        rules.add(fluRule3);

        // Allergies Rules
        Rule allergyRule1 = new Rule("Allergy Diagnosis 1", getDiseaseByName("Allergies"), 85);
        allergyRule1.addCondition(getSymptomById("S4")); // Sneezing
        allergyRule1.addCondition(getSymptomById("S8")); // Runny Nose
        allergyRule1.addCondition(getSymptomById("S3")); // Sore Throat
        rules.add(allergyRule1);

        Rule allergyRule2 = new Rule("Allergy Diagnosis 2", getDiseaseByName("Allergies"), 70);
        allergyRule2.addCondition(getSymptomById("S4")); // Sneezing
        allergyRule2.addCondition(getSymptomById("S8")); // Runny Nose
        rules.add(allergyRule2);

        // Bronchitis Rules
        Rule bronchitisRule1 = new Rule("Bronchitis Diagnosis", getDiseaseByName("Bronchitis"), 80);
        bronchitisRule1.addCondition(getSymptomById("S2")); // Cough
        bronchitisRule1.addCondition(getSymptomById("S9")); // Shortness of Breath
        rules.add(bronchitisRule1);

        Rule bronchitisRule2 = new Rule("Bronchitis with Fever", getDiseaseByName("Bronchitis"), 70);
        bronchitisRule2.addCondition(getSymptomById("S2")); // Cough
        bronchitisRule2.addCondition(getSymptomById("S1")); // Fever
        rules.add(bronchitisRule2);

        // Sinusitis Rules
        Rule sinusitisRule1 = new Rule("Sinusitis Diagnosis", getDiseaseByName("Sinusitis"), 75);
        sinusitisRule1.addCondition(getSymptomById("S7")); // Headache
        sinusitisRule1.addCondition(getSymptomById("S8")); // Runny Nose
        sinusitisRule1.addCondition(getSymptomById("S3")); // Sore Throat
        rules.add(sinusitisRule1);

        // Strep Throat Rules
        Rule strepRule1 = new Rule("Strep Throat Diagnosis", getDiseaseByName("Strep Throat"), 85);
        strepRule1.addCondition(getSymptomById("S3")); // Sore Throat
        strepRule1.addCondition(getSymptomById("S1")); // Fever
        rules.add(strepRule1);

        // Pneumonia Rules
        Rule pneumoniaRule1 = new Rule("Pneumonia Diagnosis", getDiseaseByName("Pneumonia"), 95);
        pneumoniaRule1.addCondition(getSymptomById("S2")); // Cough
        pneumoniaRule1.addCondition(getSymptomById("S9")); // Shortness of Breath
        pneumoniaRule1.addCondition(getSymptomById("S10")); // Chest Pain
        rules.add(pneumoniaRule1);

        Rule pneumoniaRule2 = new Rule("Pneumonia with Fever", getDiseaseByName("Pneumonia"), 85);
        pneumoniaRule2.addCondition(getSymptomById("S2")); // Cough
        pneumoniaRule2.addCondition(getSymptomById("S9")); // Shortness of Breath
        pneumoniaRule2.addCondition(getSymptomById("S1")); // Fever
        rules.add(pneumoniaRule2);

        // COVID-19 Rules
        Rule covidRule1 = new Rule("COVID-19 Suspicion", getDiseaseByName("Possible COVID-19"), 90);
        covidRule1.addCondition(getSymptomById("S2")); // Cough
        covidRule1.addCondition(getSymptomById("S9")); // Shortness of Breath
        covidRule1.addCondition(getSymptomById("S1")); // Fever
        rules.add(covidRule1);

        Rule covidRule2 = new Rule("COVID-19 with Fatigue", getDiseaseByName("Possible COVID-19"), 75);
        covidRule2.addCondition(getSymptomById("S2")); // Cough
        covidRule2.addCondition(getSymptomById("S6")); // Fatigue
        covidRule2.addCondition(getSymptomById("S1")); // Fever
        rules.add(covidRule2);

        // Asthma Rules
        Rule asthmaRule1 = new Rule("Asthma Attack", getDiseaseByName("Asthma"), 85);
        asthmaRule1.addCondition(getSymptomById("S9")); // Shortness of Breath
        asthmaRule1.addCondition(getSymptomById("S2")); // Cough
        rules.add(asthmaRule1);

        Rule asthmaRule2 = new Rule("Asthma with Chest Pain", getDiseaseByName("Asthma"), 70);
        asthmaRule2.addCondition(getSymptomById("S9")); // Shortness of Breath
        asthmaRule2.addCondition(getSymptomById("S10")); // Chest Pain
        rules.add(asthmaRule2);

        // Chronic Fatigue Rules
        Rule fatigueRule1 = new Rule("Chronic Fatigue", getDiseaseByName("Chronic Fatigue"), 70);
        fatigueRule1.addCondition(getSymptomById("S6")); // Fatigue
        fatigueRule1.addCondition(getSymptomById("S7")); // Headache
        rules.add(fatigueRule1);
    }

    private Symptom getSymptomById(String id) {
        return allSymptoms.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    private Disease getDiseaseByName(String name) {
        return allDiseases.stream()
                .filter(d -> d.getName().equals(name))
                .findFirst()
                .orElse(null);
    }

    public List<Symptom> getAllSymptoms() { return allSymptoms; }
    public List<Disease> getAllDiseases() { return allDiseases; }
    public List<Rule> getAllRules() { return rules; }
}