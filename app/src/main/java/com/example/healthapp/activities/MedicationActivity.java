package com.example.healthapp.activities;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.healthapp.R;
import com.example.healthapp.adapters.MedicationAdapter;
import com.example.healthapp.database.DatabaseHelper;
import com.example.healthapp.models.Medication;
import com.example.healthapp.utils.SharedPrefManager;
import java.util.ArrayList;

public class MedicationActivity extends AppCompatActivity {

    private RecyclerView rvMedications;
    private Button btnAddMedication;
    private MedicationAdapter adapter;
    private ArrayList<Medication> medicationList;
    private DatabaseHelper databaseHelper;
    private SharedPrefManager prefManager;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medication);

        databaseHelper = new DatabaseHelper(this);
        prefManager = SharedPrefManager.getInstance(this);
        userId = prefManager.getUser().getId();

        rvMedications = findViewById(R.id.recyclerViewMedications);
        btnAddMedication = findViewById(R.id.buttonAddMedication);

        medicationList = new ArrayList<>();
        adapter = new MedicationAdapter(medicationList, new MedicationAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Medication medication) {
                showEditDialog(medication);
            }

            @Override
            public void onDeleteClick(int position) {
                showDeleteDialog(position);
            }
        });

        rvMedications.setLayoutManager(new LinearLayoutManager(this));
        rvMedications.setAdapter(adapter);

        loadMedications();

        btnAddMedication.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddDialog();
            }
        });
    }

    private void loadMedications() {
        medicationList.clear();
        medicationList.addAll(databaseHelper.getAllMedications(userId));
        adapter.notifyDataSetChanged();
    }

    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add Medication");

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_medication, null);
        builder.setView(view);

        EditText editTextName = view.findViewById(R.id.editTextMedicationName);
        EditText editTextDosage = view.findViewById(R.id.editTextDosage);
        EditText editTextFrequency = view.findViewById(R.id.editTextFrequency);
        EditText editTextTime = view.findViewById(R.id.editTextTime);

        builder.setPositiveButton("Add", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String name = editTextName.getText().toString().trim();
                String dosage = editTextDosage.getText().toString().trim();
                String frequency = editTextFrequency.getText().toString().trim();
                String time = editTextTime.getText().toString().trim();

                if (name.isEmpty() || dosage.isEmpty() || frequency.isEmpty() || time.isEmpty()) {
                    Toast.makeText(MedicationActivity.this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
                    return;
                }

                Medication medication = new Medication(name, dosage, frequency, time, userId);
                long result = databaseHelper.addMedication(medication);

                if (result != -1) {
                    Toast.makeText(MedicationActivity.this, "Medication added successfully!", Toast.LENGTH_SHORT).show();
                    loadMedications();
                } else {
                    Toast.makeText(MedicationActivity.this, "Failed to add medication!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showEditDialog(Medication medication) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit Medication");

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_medication, null);
        builder.setView(view);

        EditText editTextName = view.findViewById(R.id.editTextMedicationName);
        EditText editTextDosage = view.findViewById(R.id.editTextDosage);
        EditText editTextFrequency = view.findViewById(R.id.editTextFrequency);
        EditText editTextTime = view.findViewById(R.id.editTextTime);

        // Pre-fill with existing data
        editTextName.setText(medication.getName());
        editTextDosage.setText(medication.getDosage());
        editTextFrequency.setText(medication.getFrequency());
        editTextTime.setText(medication.getTime());

        builder.setPositiveButton("Update", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String name = editTextName.getText().toString().trim();
                String dosage = editTextDosage.getText().toString().trim();
                String frequency = editTextFrequency.getText().toString().trim();
                String time = editTextTime.getText().toString().trim();

                if (name.isEmpty() || dosage.isEmpty() || frequency.isEmpty() || time.isEmpty()) {
                    Toast.makeText(MedicationActivity.this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Delete old and add new
                databaseHelper.deleteMedication(medication.getId());
                Medication newMedication = new Medication(name, dosage, frequency, time, userId);
                databaseHelper.addMedication(newMedication);

                Toast.makeText(MedicationActivity.this, "Medication updated!", Toast.LENGTH_SHORT).show();
                loadMedications();
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showDeleteDialog(int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Delete Medication");
        builder.setMessage("Are you sure you want to delete this medication?");

        builder.setPositiveButton("Delete", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Medication medication = medicationList.get(position);
                int result = databaseHelper.deleteMedication(medication.getId());

                if (result > 0) {
                    Toast.makeText(MedicationActivity.this, "Medication deleted!", Toast.LENGTH_SHORT).show();
                    medicationList.remove(position);
                    adapter.notifyItemRemoved(position);
                }
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}