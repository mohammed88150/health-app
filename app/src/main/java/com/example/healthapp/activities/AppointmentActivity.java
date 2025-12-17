package com.example.healthapp.activities;

import android.content.DialogInterface;
import android.icu.util.Calendar;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.healthapp.R;
import com.example.healthapp.adapters.AppointmentAdapter;
import com.example.healthapp.database.DatabaseHelper;
import com.example.healthapp.models.Appointment;
import com.example.healthapp.utils.SharedPrefManager;
import java.util.ArrayList;

public class AppointmentActivity extends AppCompatActivity {

    private RecyclerView rvAppointments;
    private TableLayout tblLSchedule;
    private Button btnAddAppointment;
    private AppointmentAdapter adapter;
    private ArrayList<Appointment> appointmentList;
    private DatabaseHelper databaseHelper;
    private SharedPrefManager prefManager;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointment);

        databaseHelper = new DatabaseHelper(this);
        prefManager = SharedPrefManager.getInstance(this);
        userId = prefManager.getUser().getId();

        rvAppointments = findViewById(R.id.recyclerViewAppointments);
        tblLSchedule = findViewById(R.id.tableLayoutSchedule);
        btnAddAppointment = findViewById(R.id.buttonAddAppointment);

        // Setup RecyclerView
        appointmentList = new ArrayList<>();
        adapter = new AppointmentAdapter(appointmentList, new AppointmentAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Appointment appointment) {
                showAppointmentDetails(appointment);
            }

            @Override
            public void onDeleteClick(int position) {
                showDeleteDialog(position);
            }
        });

        rvAppointments.setLayoutManager(new LinearLayoutManager(this));
        rvAppointments.setAdapter(adapter);

        loadAppointments();
        updateScheduleTable();

        btnAddAppointment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddDialog();
            }
        });
    }

    private void loadAppointments() {
        appointmentList.clear();
        appointmentList.addAll(databaseHelper.getAllAppointments(userId));
        adapter.notifyDataSetChanged();
    }

    private void updateScheduleTable() {
        tblLSchedule.removeAllViews();

        // Add header row
        TableRow headerRow = new TableRow(this);
        headerRow.setBackgroundColor(getResources().getColor(R.color.primary_light));

        TextView header1 = new TextView(this);
        header1.setText("Time");
        header1.setPadding(16, 16, 16, 16);
        header1.setTextColor(getResources().getColor(R.color.text_primary));
        headerRow.addView(header1);

        TextView header2 = new TextView(this);
        header2.setText("Doctor");
        header2.setPadding(16, 16, 16, 16);
        header2.setTextColor(getResources().getColor(R.color.text_primary));
        headerRow.addView(header2);

        TextView header3 = new TextView(this);
        header3.setText("Purpose");
        header3.setPadding(16, 16, 16, 16);
        header3.setTextColor(getResources().getColor(R.color.text_primary));
        headerRow.addView(header3);

        tblLSchedule.addView(headerRow);

        Calendar calendar = Calendar.getInstance();
        String today = String.format("%02d/%02d/%04d",
                calendar.get(Calendar.DAY_OF_MONTH),
                calendar.get(Calendar.MONTH) + 1,
                calendar.get(Calendar.YEAR));

        for (Appointment appointment : appointmentList) {
            if (appointment.getDate().equals(today)) {
                TableRow row = getTableRow(appointment);

                tblLSchedule.addView(row);
            }
        }
    }

    @NonNull
    private TableRow getTableRow(Appointment appointment) {
        TableRow row = new TableRow(this);
        row.setPadding(0, 8, 0, 8);

        TextView timeCell = new TextView(this);
        timeCell.setText(appointment.getTime());
        timeCell.setPadding(16, 16, 16, 16);
        row.addView(timeCell);

        TextView doctorCell = new TextView(this);
        doctorCell.setText(appointment.getDoctorName());
        doctorCell.setPadding(16, 16, 16, 16);
        row.addView(doctorCell);

        TextView purposeCell = new TextView(this);
        purposeCell.setText(appointment.getPurpose());
        purposeCell.setPadding(16, 16, 16, 16);
        row.addView(purposeCell);
        return row;
    }

    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Schedule Appointment");

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_appointment, null);
        builder.setView(view);

        EditText etDoctorName = view.findViewById(R.id.editTextDoctorName);
        EditText etDate = view.findViewById(R.id.editTextDate);
        EditText etTime = view.findViewById(R.id.editTextTime);
        EditText etPurpose = view.findViewById(R.id.editTextPurpose);

        Calendar calendar = Calendar.getInstance();
        String today = String.format("%02d/%02d/%04d",
                calendar.get(Calendar.DAY_OF_MONTH),
                calendar.get(Calendar.MONTH) + 1,
                calendar.get(Calendar.YEAR));
        etDate.setText(today);

        builder.setPositiveButton("Schedule", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String doctorName = etDoctorName.getText().toString().trim();
                String date = etDate.getText().toString().trim();
                String time = etTime.getText().toString().trim();
                String purpose = etPurpose.getText().toString().trim();

                if (doctorName.isEmpty() || date.isEmpty() || time.isEmpty() || purpose.isEmpty()) {
                    Toast.makeText(AppointmentActivity.this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
                    return;
                }

                Appointment appointment = new Appointment(doctorName, date, time, purpose, userId);
                long result = databaseHelper.addAppointment(appointment);

                if (result != -1) {
                    Toast.makeText(AppointmentActivity.this, "Appointment scheduled!", Toast.LENGTH_SHORT).show();
                    loadAppointments();
                    updateScheduleTable();
                } else {
                    Toast.makeText(AppointmentActivity.this, "Failed to schedule appointment!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showAppointmentDetails(Appointment appointment) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Appointment Details");

        String details = "Doctor: " + appointment.getDoctorName() + "\n" +
                "Date: " + appointment.getDate() + "\n" +
                "Time: " + appointment.getTime() + "\n" +
                "Purpose: " + appointment.getPurpose();

        builder.setMessage(details);
        builder.setPositiveButton("OK", null);
        builder.show();
    }

    private void showDeleteDialog(int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Cancel Appointment");
        builder.setMessage("Are you sure you want to cancel this appointment?");

        builder.setPositiveButton("Cancel Appointment", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Appointment appointment = appointmentList.get(position);
                int result = databaseHelper.deleteAppointment(appointment.getId());

                if (result > 0) {
                    Toast.makeText(AppointmentActivity.this, "Appointment cancelled!", Toast.LENGTH_SHORT).show();
                    appointmentList.remove(position);
                    adapter.notifyItemRemoved(position);
                    updateScheduleTable();
                } else {
                    Toast.makeText(AppointmentActivity.this, "Failed to cancel appointment!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        builder.setNegativeButton("Keep", null);
        builder.show();
    }
}