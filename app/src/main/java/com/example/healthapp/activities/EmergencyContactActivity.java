package com.example.healthapp.activities;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.healthapp.R;
import com.example.healthapp.adapters.EmergencyContactAdapter;
import com.example.healthapp.database.DatabaseHelper;
import com.example.healthapp.models.EmergencyContact;
import com.example.healthapp.utils.SharedPrefManager;

import java.util.ArrayList;

public class EmergencyContactActivity extends AppCompatActivity {

    private RecyclerView rvEmergencyContacts;
    private TextView tvNoContacts;
    private Button buttonAddContact;
    private EmergencyContactAdapter adapter;
    private ArrayList<EmergencyContact> contactList;
    private DatabaseHelper databaseHelper;
    private SharedPrefManager prefManager;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_contact);

        databaseHelper = new DatabaseHelper(this);
        prefManager = SharedPrefManager.getInstance(this);
        userId = prefManager.getUser().getId();

        rvEmergencyContacts = findViewById(R.id.recyclerViewContacts);
        tvNoContacts = findViewById(R.id.textViewNoContacts);
        buttonAddContact = findViewById(R.id.buttonAddContact);

        contactList = new ArrayList<>();
        adapter = new EmergencyContactAdapter(contactList, new EmergencyContactAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(EmergencyContact contact) {
                showContactDetails(contact);
            }

            @Override
            public void onDeleteClick(int position) {
                showDeleteDialog(position);
            }

            @Override
            public void onCallClick(EmergencyContact contact) {
                showCallDialog(contact);
            }
        });

        rvEmergencyContacts.setLayoutManager(new LinearLayoutManager(this));
        rvEmergencyContacts.setAdapter(adapter);

        loadContacts();

        buttonAddContact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddDialog();
            }
        });
    }

    private void loadContacts() {
        contactList.clear();
        contactList.addAll(databaseHelper.getAllEmergencyContacts(userId));
        adapter.notifyDataSetChanged();

        // Show/hide empty state message
        if (contactList.isEmpty()) {
            tvNoContacts.setVisibility(View.VISIBLE);
            rvEmergencyContacts.setVisibility(View.GONE);
        } else {
            tvNoContacts.setVisibility(View.GONE);
            rvEmergencyContacts.setVisibility(View.VISIBLE);
        }
    }

    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add Emergency Contact");

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_contact, null);
        builder.setView(view);

        EditText etName = view.findViewById(R.id.editTextContactName);
        EditText etPhone = view.findViewById(R.id.editTextContactPhone);
        EditText etRelationship = view.findViewById(R.id.editTextRelationship);

        builder.setPositiveButton("Add", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String name = etName.getText().toString().trim();
                String phone = etPhone.getText().toString().trim();
                String relationship = etRelationship.getText().toString().trim();

                if (name.isEmpty() || phone.isEmpty() || relationship.isEmpty()) {
                    Toast.makeText(EmergencyContactActivity.this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (phone.length() < 10) {
                    Toast.makeText(EmergencyContactActivity.this, "Please enter a valid phone number!", Toast.LENGTH_SHORT).show();
                    return;
                }

                EmergencyContact contact = new EmergencyContact(name, phone, relationship, userId);
                long result = databaseHelper.addEmergencyContact(contact);

                if (result != -1) {
                    Toast.makeText(EmergencyContactActivity.this, "Emergency contact added!", Toast.LENGTH_SHORT).show();
                    loadContacts();
                } else {
                    Toast.makeText(EmergencyContactActivity.this, "Failed to add contact!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showContactDetails(EmergencyContact contact) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Contact Details");

        String details = "Name: " + contact.getName() + "\n" +
                "Phone: " + contact.getPhone() + "\n" +
                "Relationship: " + contact.getRelationship();

        builder.setMessage(details);
        builder.setPositiveButton("OK", null);
        builder.show();
    }

    private void showDeleteDialog(int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Delete Contact");
        builder.setMessage("Are you sure you want to delete this emergency contact?");

        builder.setPositiveButton("Delete", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                EmergencyContact contact = contactList.get(position);
                int result = databaseHelper.deleteEmergencyContact(contact.getId());

                if (result > 0) {
                    contactList.remove(position);
                    adapter.notifyItemRemoved(position);
                    Toast.makeText(EmergencyContactActivity.this, "Contact deleted!", Toast.LENGTH_SHORT).show();

                    // Update empty state
                    if (contactList.isEmpty()) {
                        tvNoContacts.setVisibility(View.VISIBLE);
                        rvEmergencyContacts.setVisibility(View.GONE);
                    }
                } else {
                    Toast.makeText(EmergencyContactActivity.this, "Failed to delete contact!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showCallDialog(EmergencyContact contact) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Call Emergency Contact");
        builder.setMessage("Call " + contact.getName() + " at " + contact.getPhone() + "?");

        builder.setPositiveButton("Call", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(EmergencyContactActivity.this, "Calling " + contact.getName() + "...", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}