package com.medicalexpert.model;


public class Symptom {
    private String id;
    private String name;
    private String question;

    public Symptom(String id, String name, String question) {
        this.id = id;
        this.name = name;
        this.question = question;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getQuestion() { return question; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Symptom symptom = (Symptom) obj;
        return id.equals(symptom.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return name;
    }
}
