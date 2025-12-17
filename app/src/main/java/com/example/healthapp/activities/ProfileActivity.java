package com.example.healthapp.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.healthapp.R;
import com.example.healthapp.database.DatabaseHelper;
import com.example.healthapp.models.User;
import com.example.healthapp.utils.SharedPrefManager;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvEmail;
    private EditText etName, etPhone, etAddress, etBloodType, etAllergies, etMedicalConditions;
    private Button btnSave, btnBack;
    private SharedPrefManager prefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        prefManager = SharedPrefManager.getInstance(this);

        tvEmail = findViewById(R.id.textViewEmail);
        etName = findViewById(R.id.editTextName);
        etPhone = findViewById(R.id.editTextPhone);
        etAddress = findViewById(R.id.editTextAddress);
        etBloodType = findViewById(R.id.editTextBloodType);
        etAllergies = findViewById(R.id.editTextAllergies);
        etMedicalConditions = findViewById(R.id.editTextMedicalConditions);
        btnSave = findViewById(R.id.buttonSave);
        btnBack = findViewById(R.id.buttonBack);

        // Load current user data
        loadUserData();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveProfile();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void loadUserData() {
        User user = prefManager.getUser();
        tvEmail.setText("Email: " + user.getEmail());
        etName.setText(user.getName());
        etPhone.setText("+1234567890");
        etAddress.setText("123 Main Street, City");
        etBloodType.setText("O+");
        etAllergies.setText("Peanuts, Penicillin");
        etMedicalConditions.setText("Asthma, Hypertension");
    }

    private void saveProfile() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String bloodType = etBloodType.getText().toString().trim();
        String allergies = etAllergies.getText().toString().trim();
        String medicalConditions = etMedicalConditions.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Name cannot be empty!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Update user in database
        User user = prefManager.getUser();
        user.setName(name);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        int result = dbHelper.updateUser(user);

        if (result > 0) {
            // Update shared preferences
            SharedPrefManager.getInstance(this).userLogin(user);

            Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to update profile!", Toast.LENGTH_SHORT).show();
        }
    }
}