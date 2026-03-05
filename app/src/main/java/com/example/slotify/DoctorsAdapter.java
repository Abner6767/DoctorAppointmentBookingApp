package com.example.slotify;

import android.app.Activity;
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

        ImageView img = convertView.findViewById(R.id.doctorImage);
        TextView name = convertView.findViewById(R.id.doctorName);
        TextView specialty = convertView.findViewById(R.id.doctorSpecialty);
        TextView rating = convertView.findViewById(R.id.doctorRating);

        img.setImageResource(images[position]);
        name.setText(names[position]);
        specialty.setText(specialties[position]);
        rating.setText(ratings[position]);

        return convertView;
    }
}