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
        allSymptoms.add(new Symptom("S13", "Itchy Eyes", "Do you have itchy or watery eyes?"));
        allSymptoms.add(new Symptom("S14", "Chills", "Do you have chills?"));
        allSymptoms.add(new Symptom("S15", "Loss of Appetite", "Do you have loss of appetite?"));
        allSymptoms.add(new Symptom("S16", "Swollen Lymph Nodes", "Do you have swollen lymph nodes?"));
    }

    private void initializeDiseases() {
        // Common Cold
        Disease commonCold = new Disease("Common Cold",
                "A viral infection of the upper respiratory tract",
                "Rest, stay hydrated, and over-the-counter cold medications");
        commonCold.addRecommendation("Get plenty of rest");
        commonCold.addRecommendation("Drink warm fluids like tea or soup");
        commonCold.addRecommendation("Use saline nasal spray for congestion");
        commonCold.addRecommendation("Consider over-the-counter cold medications");
        allDiseases.add(commonCold);

        // Influenza (Flu)
        Disease flu = new Disease("Influenza (Flu)",
                "A viral infection affecting the respiratory system",
                "Antiviral medications, rest, and fluids");
        flu.addRecommendation("Get medical attention if symptoms are severe");
        flu.addRecommendation("Take antiviral medication as prescribed");
        flu.addRecommendation("Stay home to prevent spreading to others");
        flu.addRecommendation("Rest and stay hydrated");
        allDiseases.add(flu);

        // Allergies
        Disease allergies = new Disease("Allergies",
                "Immune system reaction to foreign substances like pollen or dust",
                "Antihistamines, avoiding allergens");
        allergies.addRecommendation("Identify and avoid triggers");
        allergies.addRecommendation("Use air purifiers at home");
        allergies.addRecommendation("Take antihistamines as needed");
        allergies.addRecommendation("Consider allergy testing");
        allDiseases.add(allergies);

        // Bronchitis
        Disease bronchitis = new Disease("Bronchitis",
                "Inflammation of the bronchial tubes",
                "Rest, fluids, and possibly bronchodilators");
        bronchitis.addRecommendation("Avoid smoke and irritants");
        bronchitis.addRecommendation("Use a humidifier");
        bronchitis.addRecommendation("Complete prescribed medications");
        bronchitis.addRecommendation("Practice deep breathing exercises");
        allDiseases.add(bronchitis);

        // Sinusitis
        Disease sinusitis = new Disease("Sinusitis",
                "Inflammation of the sinuses",
                "Nasal decongestants, steam inhalation");
        sinusitis.addRecommendation("Apply warm compresses to face");
        sinusitis.addRecommendation("Use saline nasal spray");
        sinusitis.addRecommendation("Stay hydrated");
        sinusitis.addRecommendation("Use a humidifier");
        allDiseases.add(sinusitis);

        // Strep Throat
        Disease strepThroat = new Disease("Strep Throat",
                "Bacterial infection of the throat",
                "Antibiotics, pain relievers");
        strepThroat.addRecommendation("Complete full course of antibiotics");
        strepThroat.addRecommendation("Gargle with warm salt water");
        strepThroat.addRecommendation("Replace toothbrush after treatment");
        strepThroat.addRecommendation("Rest your voice");
        allDiseases.add(strepThroat);

        // Pneumonia
        Disease pneumonia = new Disease("Pneumonia",
                "Infection that inflames air sacs in one or both lungs",
                "Antibiotics, rest, and medical supervision");
        pneumonia.addRecommendation("Seek immediate medical attention");
        pneumonia.addRecommendation("Complete full course of antibiotics");
        pneumonia.addRecommendation("Get plenty of rest");
        pneumonia.addRecommendation("Stay hydrated");
        allDiseases.add(pneumonia);

        // Possible COVID-19
        Disease covid19 = new Disease("Possible COVID-19",
                "Viral respiratory illness caused by coronavirus",
                "Isolate, rest, and consult healthcare provider");
        covid19.addRecommendation("Get tested for COVID-19");
        covid19.addRecommendation("Isolate to prevent spread");
        covid19.addRecommendation("Monitor oxygen levels");
        covid19.addRecommendation("Seek emergency care for breathing difficulties");
        allDiseases.add(covid19);

        // Asthma
        Disease asthma = new Disease("Asthma",
                "Chronic lung disease causing breathing difficulties",
                "Use prescribed inhalers, avoid triggers");
        asthma.addRecommendation("Use rescue inhaler as prescribed");
        asthma.addRecommendation("Identify and avoid triggers");
        asthma.addRecommendation("Follow asthma action plan");
        asthma.addRecommendation("Regular check-ups with pulmonologist");
        allDiseases.add(asthma);

        // Chronic Fatigue
        Disease fatigue = new Disease("Chronic Fatigue",
                "Persistent tiredness affecting daily activities",
                "Rest, stress management, healthy diet");
        fatigue.addRecommendation("Establish regular sleep schedule");
        fatigue.addRecommendation("Exercise moderately");
        fatigue.addRecommendation("Reduce stress");
        fatigue.addRecommendation("Consult doctor if persistent");
        allDiseases.add(fatigue);

        // Viral Infection
        Disease viralInfection = new Disease("Possible Viral Infection",
                "A viral illness affecting the body",
                "Rest, fluids, and monitor symptoms");
        viralInfection.addRecommendation("Get plenty of rest");
        viralInfection.addRecommendation("Stay hydrated");
        viralInfection.addRecommendation("Monitor fever");
        viralInfection.addRecommendation("Consult doctor if symptoms worsen");
        allDiseases.add(viralInfection);

        // Upper Respiratory Infection
        Disease respiratoryInfection = new Disease("Upper Respiratory Infection",
                "Infection of the upper respiratory tract",
                "Rest, fluids, and over-the-counter medications");
        respiratoryInfection.addRecommendation("Rest your voice");
        respiratoryInfection.addRecommendation("Use humidifier");
        respiratoryInfection.addRecommendation("Gargle with salt water");
        respiratoryInfection.addRecommendation("Avoid smoking");
        allDiseases.add(respiratoryInfection);

        // Tension Headache
        Disease tensionHeadache = new Disease("Tension Headache",
                "Common headache from stress or muscle tension",
                "Rest, hydration, and over-the-counter pain relievers");
        tensionHeadache.addRecommendation("Take a break from screens");
        tensionHeadache.addRecommendation("Apply cold or warm compress");
        tensionHeadache.addRecommendation("Stay hydrated");
        tensionHeadache.addRecommendation("Practice relaxation techniques");
        allDiseases.add(tensionHeadache);

        // Throat Irritation
        Disease throatIrritation = new Disease("Possible Throat Irritation",
                "Throat discomfort from various causes",
                "Rest, warm fluids, and throat lozenges");
        throatIrritation.addRecommendation("Drink warm tea with honey");
        throatIrritation.addRecommendation("Gargle with salt water");
        throatIrritation.addRecommendation("Use throat lozenges");
        throatIrritation.addRecommendation("Avoid irritants like smoke");
        allDiseases.add(throatIrritation);

        // Stomach Issue
        Disease stomachIssue = new Disease("Possible Stomach Issue",
                "Digestive discomfort",
                "Rest, light foods, and stay hydrated");
        stomachIssue.addRecommendation("Eat bland foods like crackers");
        stomachIssue.addRecommendation("Avoid spicy or heavy foods");
        stomachIssue.addRecommendation("Stay hydrated with clear fluids");
        stomachIssue.addRecommendation("Rest your digestive system");
        allDiseases.add(stomachIssue);

        // Respiratory Issue
        Disease respiratoryIssue = new Disease("Possible Respiratory Issue",
                "Breathing difficulty of unknown cause",
                "Monitor symptoms and consult doctor if persistent");
        respiratoryIssue.addRecommendation("Practice deep breathing");
        respiratoryIssue.addRecommendation("Avoid triggers like smoke");
        respiratoryIssue.addRecommendation("Use a humidifier");
        respiratoryIssue.addRecommendation("Seek medical attention if worsens");
        allDiseases.add(respiratoryIssue);

        // Dehydration
        Disease dehydration = new Disease("Possible Dehydration",
                "Body lacks enough fluids to function properly",
                "Increase fluid intake, rest");
        dehydration.addRecommendation("Drink water or electrolyte drinks");
        dehydration.addRecommendation("Avoid caffeine and alcohol");
        dehydration.addRecommendation("Rest in a cool environment");
        dehydration.addRecommendation("Seek medical help if severe");
        allDiseases.add(dehydration);

        // Migraine
        Disease migraine = new Disease("Possible Migraine",
                "Intense headache often with nausea and sensitivity to light",
                "Rest in dark room, hydration, pain relief");
        migraine.addRecommendation("Lie down in a dark, quiet room");
        migraine.addRecommendation("Apply cold compress to forehead");
        migraine.addRecommendation("Stay hydrated");
        migraine.addRecommendation("Avoid triggers like bright lights");
        allDiseases.add(migraine);
    }

    private void initializeRules() {
        // ============ 3+ SYMPTOM RULES (High Confidence) ============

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
        allergyRule1.addCondition(getSymptomById("S13")); // Itchy Eyes
        rules.add(allergyRule1);

        Rule allergyRule2 = new Rule("Allergy Diagnosis 2", getDiseaseByName("Allergies"), 70);
        allergyRule2.addCondition(getSymptomById("S4")); // Sneezing
        allergyRule2.addCondition(getSymptomById("S8")); // Runny Nose
        allergyRule2.addCondition(getSymptomById("S3")); // Sore Throat
        rules.add(allergyRule2);

        // Bronchitis Rules
        Rule bronchitisRule1 = new Rule("Bronchitis Diagnosis 1", getDiseaseByName("Bronchitis"), 80);
        bronchitisRule1.addCondition(getSymptomById("S2")); // Cough
        bronchitisRule1.addCondition(getSymptomById("S9")); // Shortness of Breath
        bronchitisRule1.addCondition(getSymptomById("S10")); // Chest Pain
        rules.add(bronchitisRule1);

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
        strepRule1.addCondition(getSymptomById("S16")); // Swollen Lymph Nodes
        rules.add(strepRule1);

        // Pneumonia Rules
        Rule pneumoniaRule1 = new Rule("Pneumonia Diagnosis", getDiseaseByName("Pneumonia"), 95);
        pneumoniaRule1.addCondition(getSymptomById("S2")); // Cough
        pneumoniaRule1.addCondition(getSymptomById("S9")); // Shortness of Breath
        pneumoniaRule1.addCondition(getSymptomById("S10")); // Chest Pain
        pneumoniaRule1.addCondition(getSymptomById("S1")); // Fever
        rules.add(pneumoniaRule1);

        // COVID-19 Rules
        Rule covidRule1 = new Rule("COVID-19 Suspicion", getDiseaseByName("Possible COVID-19"), 90);
        covidRule1.addCondition(getSymptomById("S2")); // Cough
        covidRule1.addCondition(getSymptomById("S9")); // Shortness of Breath
        covidRule1.addCondition(getSymptomById("S1")); // Fever
        covidRule1.addCondition(getSymptomById("S15")); // Loss of Appetite
        rules.add(covidRule1);

        // Asthma Rules
        Rule asthmaRule1 = new Rule("Asthma Attack", getDiseaseByName("Asthma"), 85);
        asthmaRule1.addCondition(getSymptomById("S9")); // Shortness of Breath
        asthmaRule1.addCondition(getSymptomById("S2")); // Cough
        asthmaRule1.addCondition(getSymptomById("S10")); // Chest Pain
        rules.add(asthmaRule1);

        // ============ 2 SYMPTOM RULES (Medium Confidence) ============

        // Fever combinations
        Rule feverCough = new Rule("Fever with Cough", getDiseaseByName("Upper Respiratory Infection"), 60);
        feverCough.addCondition(getSymptomById("S1")); // Fever
        feverCough.addCondition(getSymptomById("S2")); // Cough
        rules.add(feverCough);

        Rule feverFatigue = new Rule("Fever with Fatigue", getDiseaseByName("Influenza (Flu)"), 60);
        feverFatigue.addCondition(getSymptomById("S1")); // Fever
        feverFatigue.addCondition(getSymptomById("S6")); // Fatigue
        rules.add(feverFatigue);

        Rule feverBodyAche = new Rule("Fever with Body Ache", getDiseaseByName("Influenza (Flu)"), 65);
        feverBodyAche.addCondition(getSymptomById("S1")); // Fever
        feverBodyAche.addCondition(getSymptomById("S5")); // Body Ache
        rules.add(feverBodyAche);

        Rule feverHeadache = new Rule("Fever with Headache", getDiseaseByName("Possible Viral Infection"), 55);
        feverHeadache.addCondition(getSymptomById("S1")); // Fever
        feverHeadache.addCondition(getSymptomById("S7")); // Headache
        rules.add(feverHeadache);

        Rule feverSoreThroat = new Rule("Fever with Sore Throat", getDiseaseByName("Strep Throat"), 65);
        feverSoreThroat.addCondition(getSymptomById("S1")); // Fever
        feverSoreThroat.addCondition(getSymptomById("S3")); // Sore Throat
        rules.add(feverSoreThroat);

        Rule feverChills = new Rule("Fever with Chills", getDiseaseByName("Influenza (Flu)"), 70);
        feverChills.addCondition(getSymptomById("S1")); // Fever
        feverChills.addCondition(getSymptomById("S14")); // Chills
        rules.add(feverChills);

        // Cough combinations
        Rule coughFatigue = new Rule("Cough with Fatigue", getDiseaseByName("Upper Respiratory Infection"), 60);
        coughFatigue.addCondition(getSymptomById("S2")); // Cough
        coughFatigue.addCondition(getSymptomById("S6")); // Fatigue
        rules.add(coughFatigue);

        Rule coughChestPain = new Rule("Cough with Chest Pain", getDiseaseByName("Bronchitis"), 65);
        coughChestPain.addCondition(getSymptomById("S2")); // Cough
        coughChestPain.addCondition(getSymptomById("S10")); // Chest Pain
        rules.add(coughChestPain);

        Rule coughShortnessBreath = new Rule("Cough with Shortness of Breath", getDiseaseByName("Asthma"), 70);
        coughShortnessBreath.addCondition(getSymptomById("S2")); // Cough
        coughShortnessBreath.addCondition(getSymptomById("S9")); // Shortness of Breath
        rules.add(coughShortnessBreath);

        // Sore Throat combinations
        Rule soreThroatRunnyNose = new Rule("Sore Throat with Runny Nose", getDiseaseByName("Common Cold"), 60);
        soreThroatRunnyNose.addCondition(getSymptomById("S3")); // Sore Throat
        soreThroatRunnyNose.addCondition(getSymptomById("S8")); // Runny Nose
        rules.add(soreThroatRunnyNose);

        Rule soreThroatSwollenNodes = new Rule("Sore Throat with Swollen Nodes", getDiseaseByName("Strep Throat"), 70);
        soreThroatSwollenNodes.addCondition(getSymptomById("S3")); // Sore Throat
        soreThroatSwollenNodes.addCondition(getSymptomById("S16")); // Swollen Lymph Nodes
        rules.add(soreThroatSwollenNodes);

        // Headache combinations
        Rule headacheNausea = new Rule("Headache with Nausea", getDiseaseByName("Possible Migraine"), 60);
        headacheNausea.addCondition(getSymptomById("S7")); // Headache
        headacheNausea.addCondition(getSymptomById("S11")); // Nausea
        rules.add(headacheNausea);

        Rule headacheFatigue = new Rule("Headache with Fatigue", getDiseaseByName("Chronic Fatigue"), 65);
        headacheFatigue.addCondition(getSymptomById("S7")); // Headache
        headacheFatigue.addCondition(getSymptomById("S6")); // Fatigue
        rules.add(headacheFatigue);

        Rule headacheBodyAche = new Rule("Headache with Body Ache", getDiseaseByName("Influenza (Flu)"), 60);
        headacheBodyAche.addCondition(getSymptomById("S7")); // Headache
        headacheBodyAche.addCondition(getSymptomById("S5")); // Body Ache
        rules.add(headacheBodyAche);

        // Nausea combinations
        Rule nauseaFatigue = new Rule("Nausea with Fatigue", getDiseaseByName("Possible Viral Infection"), 55);
        nauseaFatigue.addCondition(getSymptomById("S11")); // Nausea
        nauseaFatigue.addCondition(getSymptomById("S6")); // Fatigue
        rules.add(nauseaFatigue);

        // Runny Nose combinations
        Rule runnyNoseSneezing = new Rule("Runny Nose with Sneezing", getDiseaseByName("Allergies"), 65);
        runnyNoseSneezing.addCondition(getSymptomById("S8")); // Runny Nose
        runnyNoseSneezing.addCondition(getSymptomById("S4")); // Sneezing
        rules.add(runnyNoseSneezing);

        Rule runnyNoseItchyEyes = new Rule("Runny Nose with Itchy Eyes", getDiseaseByName("Allergies"), 70);
        runnyNoseItchyEyes.addCondition(getSymptomById("S8")); // Runny Nose
        runnyNoseItchyEyes.addCondition(getSymptomById("S13")); // Itchy Eyes
        rules.add(runnyNoseItchyEyes);

        // Shortness of Breath combinations
        Rule sobChestPain = new Rule("Breathing Difficulty with Chest Pain", getDiseaseByName("Pneumonia"), 75);
        sobChestPain.addCondition(getSymptomById("S9")); // Shortness of Breath
        sobChestPain.addCondition(getSymptomById("S10")); // Chest Pain
        rules.add(sobChestPain);

        // Body Ache combinations
        Rule bodyAcheFatigue = new Rule("Body Ache with Fatigue", getDiseaseByName("Influenza (Flu)"), 65);
        bodyAcheFatigue.addCondition(getSymptomById("S5")); // Body Ache
        bodyAcheFatigue.addCondition(getSymptomById("S6")); // Fatigue
        rules.add(bodyAcheFatigue);

        // ============ 1 SYMPTOM RULES (Low Confidence) ============

        Rule feverOnly = new Rule("Fever Only", getDiseaseByName("Possible Viral Infection"), 35);
        feverOnly.addCondition(getSymptomById("S1")); // Fever
        rules.add(feverOnly);

        Rule coughOnly = new Rule("Cough Only", getDiseaseByName("Possible Respiratory Issue"), 30);
        coughOnly.addCondition(getSymptomById("S2")); // Cough
        rules.add(coughOnly);

        Rule soreThroatOnly = new Rule("Sore Throat Only", getDiseaseByName("Possible Throat Irritation"), 30);
        soreThroatOnly.addCondition(getSymptomById("S3")); // Sore Throat
        rules.add(soreThroatOnly);

        Rule sneezingOnly = new Rule("Sneezing Only", getDiseaseByName("Allergies"), 35);
        sneezingOnly.addCondition(getSymptomById("S4")); // Sneezing
        rules.add(sneezingOnly);

        Rule bodyAcheOnly = new Rule("Body Ache Only", getDiseaseByName("Possible Viral Infection"), 30);
        bodyAcheOnly.addCondition(getSymptomById("S5")); // Body Ache
        rules.add(bodyAcheOnly);

        Rule fatigueOnly = new Rule("Fatigue Only", getDiseaseByName("Chronic Fatigue"), 40);
        fatigueOnly.addCondition(getSymptomById("S6")); // Fatigue
        rules.add(fatigueOnly);

        Rule headacheOnly = new Rule("Headache Only", getDiseaseByName("Tension Headache"), 35);
        headacheOnly.addCondition(getSymptomById("S7")); // Headache
        rules.add(headacheOnly);

        Rule runnyNoseOnly = new Rule("Runny Nose Only", getDiseaseByName("Allergies"), 35);
        runnyNoseOnly.addCondition(getSymptomById("S8")); // Runny Nose
        rules.add(runnyNoseOnly);

        Rule shortnessBreathOnly = new Rule("Shortness of Breath Only", getDiseaseByName("Possible Respiratory Issue"), 40);
        shortnessBreathOnly.addCondition(getSymptomById("S9")); // Shortness of Breath
        rules.add(shortnessBreathOnly);

        Rule chestPainOnly = new Rule("Chest Pain Only", getDiseaseByName("Possible Respiratory Issue"), 35);
        chestPainOnly.addCondition(getSymptomById("S10")); // Chest Pain
        rules.add(chestPainOnly);

        Rule nauseaOnly = new Rule("Nausea Only", getDiseaseByName("Possible Stomach Issue"), 30);
        nauseaOnly.addCondition(getSymptomById("S11")); // Nausea
        rules.add(nauseaOnly);

        Rule itchyEyesOnly = new Rule("Itchy Eyes Only", getDiseaseByName("Allergies"), 40);
        itchyEyesOnly.addCondition(getSymptomById("S13")); // Itchy Eyes
        rules.add(itchyEyesOnly);

        Rule chillsOnly = new Rule("Chills Only", getDiseaseByName("Possible Viral Infection"), 35);
        chillsOnly.addCondition(getSymptomById("S14")); // Chills
        rules.add(chillsOnly);

        Rule lossAppetiteOnly = new Rule("Loss of Appetite Only", getDiseaseByName("Possible Viral Infection"), 30);
        lossAppetiteOnly.addCondition(getSymptomById("S15")); // Loss of Appetite
        rules.add(lossAppetiteOnly);

        Rule swollenNodesOnly = new Rule("Swollen Lymph Nodes Only", getDiseaseByName("Possible Infection"), 35);
        swollenNodesOnly.addCondition(getSymptomById("S16")); // Swollen Lymph Nodes
        rules.add(swollenNodesOnly);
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