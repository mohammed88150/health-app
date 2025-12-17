package com.example.healthapp.database;

public class DatabaseContract {
    // Database Information
    public static final String DATABASE_NAME = "HealthApp.db";
    public static final int DATABASE_VERSION = 1;

    // User Table
    public static class UserTable {
        public static final String CREATE_TABLE = "CREATE TABLE users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "email TEXT UNIQUE NOT NULL, " +
                "password TEXT NOT NULL)";

        public static final String DROP_TABLE = "DROP TABLE IF EXISTS users";
    }

    // Medication Table
    public static class MedicationTable {
        public static final String CREATE_TABLE = "CREATE TABLE medications (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "dosage TEXT NOT NULL, " +
                "frequency TEXT NOT NULL, " +
                "time TEXT NOT NULL, " +
                "user_id INTEGER, " +
                "FOREIGN KEY(user_id) REFERENCES users(id))";

        public static final String DROP_TABLE = "DROP TABLE IF EXISTS medications";
    }

    // Appointment Table
    public static class AppointmentTable {
        public static final String CREATE_TABLE = "CREATE TABLE appointments (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "doctor_name TEXT NOT NULL, " +
                "date TEXT NOT NULL, " +
                "time TEXT NOT NULL, " +
                "purpose TEXT NOT NULL, " +
                "user_id INTEGER, " +
                "FOREIGN KEY(user_id) REFERENCES users (id))";

        public static final String DROP_TABLE = "DROP TABLE IF EXISTS appointments";
    }

    // Emergency Contact Table
    public static class EmergencyContactTable {

        public static final String CREATE_TABLE = "CREATE TABLE emergency_contacts (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "phone TEXT NOT NULL, " +
                "relationship TEXT NOT NULL, " +
                "user_id INTEGER, " +
                "FOREIGN KEY(user_id) REFERENCES users(id))";

        public static final String DROP_TABLE = "DROP TABLE IF EXISTS emergency_contacts";
    }
}
