package com.example.healthapp.models;

public class Medication {

    private int id;
    private String name;
    private String dosage;
    private String frequency;
    private String time;
    private int userId;

    public Medication() {}

    public Medication(String name, String dosage, String frequency, String time, int userId) {
        this.name = name;
        this.dosage = dosage;
        this.frequency = frequency;
        this.time = time;
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
