package com.example.healthapp.models;

public class Appointment {

    private int id;
    private String doctorName;
    private String date;
    private String time;
    private String purpose;
    private int userId;

    public Appointment() {}

    public Appointment(String doctorName, String date, String time, String purpose, int userId) {
        this.doctorName = doctorName;
        this.date = date;
        this.time = time;
        this.purpose = purpose;
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
