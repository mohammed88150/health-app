package com.example.healthapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.healthapp.R;
import com.example.healthapp.models.EmergencyContact;
import java.util.ArrayList;

public class EmergencyContactAdapter extends RecyclerView.Adapter<EmergencyContactAdapter.ViewHolder> {

    private ArrayList<EmergencyContact> contactList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(EmergencyContact contact);
        void onDeleteClick(int position);
        void onCallClick(EmergencyContact contact);
    }

    public EmergencyContactAdapter(ArrayList<EmergencyContact> contactList, OnItemClickListener listener) {
        this.contactList = contactList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_emergency_contact, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        EmergencyContact contact = contactList.get(position);

        holder.tvName.setText(contact.getName());
        holder.tvPhone.setText("Phone: " + contact.getPhone());
        holder.tvRelationship.setText("Relationship: " + contact.getRelationship());

        holder.btnDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onItemClick(contact);
            }
        });

        holder.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onDeleteClick(position);
            }
        });

        holder.btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onCallClick(contact);
            }
        });
    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPhone, tvRelationship;
        Button btnDetails, btnDelete, btnCall;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.textViewContactName);
            tvPhone = itemView.findViewById(R.id.textViewPhone);
            tvRelationship = itemView.findViewById(R.id.textViewRelationship);
            btnDetails = itemView.findViewById(R.id.buttonDetails);
            btnDelete = itemView.findViewById(R.id.buttonDelete);
            btnCall = itemView.findViewById(R.id.buttonCall);
        }
    }
}