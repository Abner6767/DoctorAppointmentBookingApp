package com.example.slotify;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    TextView userName, filterAll, filterCardio, filterDentist, filterNeuro, filterOrtho;
    EditText searchBar;
    RecyclerView recyclerDoctors;

    LinearLayout navHome, navChat, navBooking, navProfile;

    DoctorsRecyclerAdapter adapter;
    List<Doctor> doctorList;

    SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        session = new SessionManager(this);

        userName = findViewById(R.id.userName);
        searchBar = findViewById(R.id.searchBar);
        recyclerDoctors = findViewById(R.id.recyclerDoctors);

        filterAll = findViewById(R.id.filterAll);
        filterCardio = findViewById(R.id.filterCardio);
        filterDentist = findViewById(R.id.filterDentist);
        filterNeuro = findViewById(R.id.filterNeuro);
        filterOrtho = findViewById(R.id.filterOrtho);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        userName.setText("Hello, " + session.getName() + " 👋");

        doctorList = DoctorRepository.getAllDoctors();

        adapter = new DoctorsRecyclerAdapter(this, new ArrayList<>(), doctor -> {
            Intent i = new Intent(this, DoctorDetailsActivity.class);
            i.putExtra("name", doctor.getName());
            i.putExtra("specialty", doctor.getSpecialty());
            i.putExtra("location", doctor.getLocation());
            i.putExtra("image", doctor.getImageRes());
            startActivity(i);
        });

        recyclerDoctors.setLayoutManager(new LinearLayoutManager(this));
        recyclerDoctors.setAdapter(adapter);

        // ✅ LOAD DATA IMMEDIATELY (NO EMPTY SCREEN)
        adapter.updateList(doctorList);
        filterAll.setBackgroundResource(R.drawable.filter_selected_bg);

        setupFilters();
        setupSearch();
        setupNav();
    }

    private void setupFilters() {

        filterAll.setOnClickListener(v -> {
            resetFilters();
            filterAll.setBackgroundResource(R.drawable.filter_selected_bg);
            adapter.updateList(doctorList);
        });

        filterCardio.setOnClickListener(v -> {
            resetFilters();
            filterCardio.setBackgroundResource(R.drawable.filter_selected_bg);
            filterCategory("Cardio");
        });

        filterDentist.setOnClickListener(v -> {
            resetFilters();
            filterDentist.setBackgroundResource(R.drawable.filter_selected_bg);
            filterCategory("Dentist");
        });

        filterNeuro.setOnClickListener(v -> {
            resetFilters();
            filterNeuro.setBackgroundResource(R.drawable.filter_selected_bg);
            filterCategory("Neuro");
        });

        filterOrtho.setOnClickListener(v -> {
            resetFilters();
            filterOrtho.setBackgroundResource(R.drawable.filter_selected_bg);
            filterCategory("Ortho");
        });
    }

    private void resetFilters() {
        filterAll.setBackgroundResource(R.drawable.filter_bg);
        filterCardio.setBackgroundResource(R.drawable.filter_bg);
        filterDentist.setBackgroundResource(R.drawable.filter_bg);
        filterNeuro.setBackgroundResource(R.drawable.filter_bg);
        filterOrtho.setBackgroundResource(R.drawable.filter_bg);
    }

    private void filterCategory(String category) {
        List<Doctor> filtered = new ArrayList<>();
        for (Doctor d : doctorList) {
            if (d.getSpecialty().toLowerCase().contains(category.toLowerCase())) {
                filtered.add(d);
            }
        }
        adapter.updateList(filtered);
    }

    private void setupSearch() {
        searchBar.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            public void onTextChanged(CharSequence s, int start, int before, int count) {

                List<Doctor> filtered = new ArrayList<>();

                for (Doctor d : doctorList) {
                    if (d.getName().toLowerCase().contains(s.toString().toLowerCase()) ||
                            d.getSpecialty().toLowerCase().contains(s.toString().toLowerCase())) {

                        filtered.add(d);
                    }
                }

                adapter.updateList(filtered);
            }

            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupNav() {

        navHome.setOnClickListener(v -> {});

        navChat.setOnClickListener(v ->
                startActivity(new Intent(this, ChatActivity.class)));

        navBooking.setOnClickListener(v ->
                startActivity(new Intent(this, MyAppointmentsActivity.class)));

        navProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }
}