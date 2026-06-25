package com.example.slotify;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class DoctorsAdapter extends ArrayAdapter<String> {

    Activity context;
    String[] names;
    String[] specialties;
    String[] ratings;
    int[] images;

    public DoctorsAdapter(Activity context, String[] names, String[] specialties, String[] ratings, int[] images) {
        super(context, R.layout.doctor_item, names);
        this.context = context;
        this.names = names;
        this.specialties = specialties;
        this.ratings = ratings;
        this.images = images;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = context.getLayoutInflater();
            convertView = inflater.inflate(R.layout.doctor_item, parent, false);
        }

        ImageView img = convertView.findViewById(R.id.imgDoctor);
        TextView name = convertView.findViewById(R.id.doctorName);
        TextView specialty = convertView.findViewById(R.id.doctorSpecialty);
        TextView ratingTv = convertView.findViewById(R.id.doctorRating);

        DatabaseHelper db = new DatabaseHelper(context);
        float liveRating = db.getAverageRating(names[position]);

        img.setImageResource(images[position]);
        name.setText(names[position]);
        specialty.setText(specialties[position]);

        if (liveRating > 0) {
            ratingTv.setText("⭐ " + String.format("%.1f", liveRating));
        } else {
            ratingTv.setText(ratings[position]);
        }

        convertView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DoctorDetailsActivity.class);
            intent.putExtra("name", names[position]);
            intent.putExtra("specialty", specialties[position]);
            intent.putExtra("location", "Mumbai");
            intent.putExtra("image", images[position]);
            context.startActivity(intent);
        });

        return convertView;
    }
}