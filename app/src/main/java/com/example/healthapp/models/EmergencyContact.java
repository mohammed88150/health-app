package com.example.healthapp.models;

public class EmergencyContact {

    private int id;
    private String name;
    private String phone;
    private String relationship;
    private int userId;

    public EmergencyContact() {}
    public EmergencyContact(String name, String phone, String relationship, int userId) {
        this.name = name;
        this.phone = phone;
        this.relationship = relationship;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRelationship() {
        return relationship;
    }

    public void setRelationship(String relationship) {
        this.relationship = relationship;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
