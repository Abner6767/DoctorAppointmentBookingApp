package com.example.slotify;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DoctorsRecyclerAdapter extends RecyclerView.Adapter<DoctorsRecyclerAdapter.ViewHolder> {

    Context context;
    List<Doctor> doctors;
    OnDoctorClickListener listener;

    public interface OnDoctorClickListener {
        void onDoctorClick(Doctor doctor);
    }
    public void updateList(List<Doctor> newList) {
        this.doctors.clear();
        this.doctors.addAll(newList);
        notifyDataSetChanged();
    }
    public DoctorsRecyclerAdapter(Context context, List<Doctor> doctors, OnDoctorClickListener listener) {
        this.context = context;
        this.doctors = doctors;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.doctor_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Doctor doctor = doctors.get(position);

        holder.name.setText(doctor.getName());
        holder.specialty.setText(doctor.getSpecialty());
        holder.location.setText(doctor.getLocation());
        holder.image.setImageResource(doctor.getImageRes());

        DatabaseHelper db = new DatabaseHelper(holder.itemView.getContext());

        db.insertFakeReviewsIfEmpty(doctor.getName());

        float avg = db.getAverageRating(doctor.getName());

        if (avg == 0) {
            holder.rating.setText("⭐ New");
        } else {
            holder.rating.setText("⭐ " + String.format("%.1f", avg));
        }

        // CLICK → OPEN DETAILS
        holder.itemView.setOnClickListener(v -> listener.onDoctorClick(doctor));

        // CLICK LOCATION → OPEN MAP
        holder.location.setOnClickListener(v -> {
            try {
                Uri uri = Uri.parse("geo:0,0?q=" + Uri.encode(doctor.getLocation()));
                Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                intent.setPackage("com.google.android.apps.maps");

                if (intent.resolveActivity(context.getPackageManager()) != null) {
                    context.startActivity(intent);
                } else {
                    context.startActivity(new Intent(Intent.ACTION_VIEW, uri));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    @Override
    public int getItemCount() {
        return doctors.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView image;
        TextView name, specialty, rating, location;



        ViewHolder(View itemView) {
            super(itemView);


            image = itemView.findViewById(R.id.imgDoctor);
            name = itemView.findViewById(R.id.doctorName);
            specialty = itemView.findViewById(R.id.doctorSpecialty);
            rating = itemView.findViewById(R.id.doctorRating);
            location = itemView.findViewById(R.id.locationLink);
        }
    }
}