package com.example.healthapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.example.healthapp.R;
import com.example.healthapp.utils.SharedPrefManager;

public class DashboardActivity extends AppCompatActivity {

    private CardView cvMedications, cvAppointments, cvProfile, cvEmergencyContacts;
    private TextView tvUserName;
    private SharedPrefManager prefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        prefManager = SharedPrefManager.getInstance(this);

        tvUserName = findViewById(R.id.textViewUserName);
        cvMedications = findViewById(R.id.cardMedications);
        cvAppointments = findViewById(R.id.cardAppointments);
        cvProfile = findViewById(R.id.cardProfile);
        cvEmergencyContacts = findViewById(R.id.cardEmergencyContacts);

        String userName = prefManager.getUser().getName();
        tvUserName.setText("Welcome, " + userName + "!");

        cvMedications.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, MedicationActivity.class));
            }
        });

        cvAppointments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, AppointmentActivity.class));
            }
        });

        cvProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, ProfileActivity.class));
            }
        });

        cvEmergencyContacts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, EmergencyContactActivity.class));
            }
        });
    }

    @Override
    public void onBackPressed() {
        // Show confirmation dialog before logout
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("Logout");
        builder.setMessage("Are you sure you want to logout?");
        builder.setPositiveButton("Yes", (dialog, which) -> {
            prefManager.logout();
            startActivity(new Intent(DashboardActivity.this, LoginActivity.class));
            finish();
        });
        builder.setNegativeButton("No", (dialog, which) -> dialog.dismiss());
        builder.show();
    }
}