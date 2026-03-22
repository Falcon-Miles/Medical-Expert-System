package com.medicalexpert.model;

import java.util.ArrayList;
import java.util.List;

public class Disease {
    private String name;
    private String description;
    private String treatment;
    private List<String> recommendations;

    public Disease(String name, String description, String treatment) {
        this.name = name;
        this.description = description;
        this.treatment = treatment;
        this.recommendations = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getTreatment() { return treatment; }
    public List<String> getRecommendations() { return recommendations; }

    public void addRecommendation(String recommendation) {
        this.recommendations.add(recommendation);
    }

    @Override
    public String toString() {
        return name;
    }
}