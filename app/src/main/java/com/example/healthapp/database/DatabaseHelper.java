package com.example.healthapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.healthapp.models.Appointment;
import com.example.healthapp.models.EmergencyContact;
import com.example.healthapp.models.Medication;
import com.example.healthapp.models.User;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, DatabaseContract.DATABASE_NAME, null, DatabaseContract.DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        try {
            db.execSQL(DatabaseContract.UserTable.CREATE_TABLE);
            db.execSQL(DatabaseContract.MedicationTable.CREATE_TABLE);
            db.execSQL(DatabaseContract.AppointmentTable.CREATE_TABLE);
            db.execSQL(DatabaseContract.EmergencyContactTable.CREATE_TABLE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL(DatabaseContract.UserTable.DROP_TABLE);
        db.execSQL(DatabaseContract.MedicationTable.DROP_TABLE);
        db.execSQL(DatabaseContract.AppointmentTable.DROP_TABLE);
        db.execSQL(DatabaseContract.EmergencyContactTable.DROP_TABLE);
        onCreate(db);
    }

    // User Operations
    public long addUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", user.getName());
        values.put("email", user.getEmail());
        values.put("password", user.getPassword());

        long id = db.insert("users", null, values);
        db.close();
        return id;
    }

    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {"id"};
        String selection = "email = ? AND password = ?";
        String[] selectionArgs = {email, password};

        Cursor cursor = db.query("users", columns,
                selection, selectionArgs, null, null, null);

        int count = cursor.getCount();
        cursor.close();
        db.close();

        return count > 0;
    }

    public User getUser(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        User user = null;

        String selection = "email = ?";
        String[] selectionArgs = {email};

        Cursor cursor = db.query("users",
                null, selection, selectionArgs, null, null, null);

        if (cursor.moveToFirst()) {
            user = new User();
            user.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
            user.setName(cursor.getString(cursor.getColumnIndexOrThrow("name")));
            user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow("email")));
            user.setPassword(cursor.getString(cursor.getColumnIndexOrThrow("password")));
        }

        cursor.close();
        db.close();
        return user;
    }

    // Update User
    public int updateUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", user.getName());

        int result = db.update("users",
                values,
                "id = ?",
                new String[]{String.valueOf(user.getId())});
        db.close();
        return result;
    }

    // Medication Operations
    public long addMedication(Medication medication) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", medication.getName());
        values.put("dosage", medication.getDosage());
        values.put("frequency", medication.getFrequency());
        values.put("time", medication.getTime());
        values.put("user_id", medication.getUserId());

        long id = db.insert("medications", null, values);
        db.close();
        return id;
    }

    public ArrayList<Medication> getAllMedications(int userId) {
        ArrayList<Medication> medications = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String selection = "user_id = ?";
        String[] selectionArgs = {String.valueOf(userId)};

        Cursor cursor = db.query("medications",
                null, selection, selectionArgs, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                Medication medication = new Medication();
                medication.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                medication.setName(cursor.getString(cursor.getColumnIndexOrThrow("name")));
                medication.setDosage(cursor.getString(cursor.getColumnIndexOrThrow("dosage")));
                medication.setFrequency(cursor.getString(cursor.getColumnIndexOrThrow("frequency")));
                medication.setTime(cursor.getString(cursor.getColumnIndexOrThrow("time")));
                medication.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow("user_id")));

                medications.add(medication);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return medications;
    }

    public int deleteMedication(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete("medications",
                "id = ?",
                new String[]{String.valueOf(id)});
        db.close();
        return result;
    }

    // Appointment Operations
    public long addAppointment(Appointment appointment) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("doctor_name", appointment.getDoctorName());
        values.put("date", appointment.getDate());
        values.put("time", appointment.getTime());
        values.put("purpose", appointment.getPurpose());
        values.put("user_id", appointment.getUserId());

        long id = db.insert("appointments", null, values);
        db.close();
        return id;
    }

    public ArrayList<Appointment> getAllAppointments(int userId) {
        ArrayList<Appointment> appointments = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String selection = "user_id" + " = ?";
        String[] selectionArgs = {String.valueOf(userId)};

        Cursor cursor = db.query("appointments",
                null, selection, selectionArgs, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                Appointment appointment = new Appointment();
                appointment.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                appointment.setDoctorName(cursor.getString(cursor.getColumnIndexOrThrow("doctor_name")));
                appointment.setDate(cursor.getString(cursor.getColumnIndexOrThrow("date")));
                appointment.setTime(cursor.getString(cursor.getColumnIndexOrThrow("time")));
                appointment.setPurpose(cursor.getString(cursor.getColumnIndexOrThrow("purpose")));
                appointment.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow("user_id")));

                appointments.add(appointment);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return appointments;
    }

    // Delete Appointment
    public int deleteAppointment(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete("appointments",
                "id = ?",
                new String[]{String.valueOf(id)});
        db.close();
        return result;
    }

    // Emergency Contact Operations
    public long addEmergencyContact(EmergencyContact contact) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", contact.getName());
        values.put("phone", contact.getPhone());
        values.put("relationship", contact.getRelationship());
        values.put("user_id", contact.getUserId());

        long id = db.insert("emergency_contacts", null, values);
        db.close();
        return id;
    }

    public ArrayList<EmergencyContact> getAllEmergencyContacts(int userId) {
        ArrayList<EmergencyContact> contacts = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String selection = "user_id" + " = ?";
        String[] selectionArgs = {String.valueOf(userId)};

        Cursor cursor = db.query("emergency_contacts",
                null, selection, selectionArgs, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                EmergencyContact contact = new EmergencyContact();
                contact.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                contact.setName(cursor.getString(cursor.getColumnIndexOrThrow("name")));
                contact.setPhone(cursor.getString(cursor.getColumnIndexOrThrow("phone")));
                contact.setRelationship(cursor.getString(cursor.getColumnIndexOrThrow("relationship")));
                contact.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow("user_id")));

                contacts.add(contact);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return contacts;
    }

    public int deleteEmergencyContact(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete("emergency_contacts",
                "id = ?",
                new String[]{String.valueOf(id)});
        db.close();
        return result;
    }
}