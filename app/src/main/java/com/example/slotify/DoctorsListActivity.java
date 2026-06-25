package com.example.slotify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DoctorsListActivity extends AppCompatActivity {

    RecyclerView recycler;
    TextView backBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctors_list);

        recycler = findViewById(R.id.recyclerDoctors);
        backBtn = findViewById(R.id.backBtn);

        List<Doctor> list = DoctorRepository.getAllDoctors();

        recycler.setLayoutManager(new LinearLayoutManager(this));

        recycler.setAdapter(new DoctorsRecyclerAdapter(this, list, doctor -> {
            Intent i = new Intent(this, DoctorDetailsActivity.class);

            i.putExtra("name", doctor.getName());
            i.putExtra("specialty", doctor.getSpecialty());
            i.putExtra("location", doctor.getLocation());
            i.putExtra("image", doctor.getImageRes());

            startActivity(i);
        }));

        backBtn.setOnClickListener(v -> finish());
    }
}