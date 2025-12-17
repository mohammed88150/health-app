package com.example.healthapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.healthapp.R;
import com.example.healthapp.models.Medication;
import java.util.ArrayList;

public class MedicationAdapter extends RecyclerView.Adapter<MedicationAdapter.ViewHolder> {

    private ArrayList<Medication> medicationList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Medication medication);
        void onDeleteClick(int position);
    }

    public MedicationAdapter(ArrayList<Medication> medicationList, OnItemClickListener listener) {
        this.medicationList = medicationList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_medication, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Medication medication = medicationList.get(position);

        holder.tvName.setText(medication.getName());
        holder.tvDosage.setText("Dosage: " + medication.getDosage());
        holder.tvFrequency.setText("Frequency: " + medication.getFrequency());
        holder.tvTime.setText("Time: " + medication.getTime());

        holder.buttonEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onItemClick(medication);
            }
        });

        holder.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onDeleteClick(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return medicationList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDosage, tvFrequency, tvTime;
        Button buttonEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.textViewMedicationName);
            tvDosage = itemView.findViewById(R.id.textViewDosage);
            tvFrequency = itemView.findViewById(R.id.textViewFrequency);
            tvTime = itemView.findViewById(R.id.textViewTime);
            buttonEdit = itemView.findViewById(R.id.buttonEdit);
            btnDelete = itemView.findViewById(R.id.buttonDelete);
        }
    }
}