package com.example.slotify;

import java.util.ArrayList;
import java.util.List;

public class DoctorRepository {

    public static List<Doctor> getAllDoctors() {
        List<Doctor> list = new ArrayList<>();
        list.add(new Doctor("Dr. Esther Black", "Dentist", "⭐ 4.6",
                "Smile Care Dental, Bandra, Mumbai", "Mon–Sat | 10:00 AM – 6:00 PM",
                "Dr. Esther Black is a highly experienced dentist specializing in cosmetic and restorative dentistry with over 10 years of practice.",
                R.drawable.doctor1, 19.0596, 72.8295));
        list.add(new Doctor("Dr. Andrew Jackson", "Cardiologist", "⭐ 5.0",
                "VM Neuro Clinic, Andheri, Mumbai", "Mon–Fri | 9:00 AM – 5:00 PM",
                "Dr. Andrew Jackson is a renowned cardiologist and heart surgeon with 15+ years of experience treating complex cardiac conditions.",
                R.drawable.doctor3, 19.1136, 72.8697));
        list.add(new Doctor("Dr. Pradeepgiri Patil", "Neurologist", "⭐ 4.8",
                "NeuroLife Hospital, Dadar, Mumbai", "Tue–Sun | 11:00 AM – 7:00 PM",
                "Dr. Pradeepgiri Patil is a specialist in neurology and spine disorders, known for accurate diagnosis and compassionate care.",
                R.drawable.doctor2, 19.0178, 72.8478));
        list.add(new Doctor("Dr. Sarah Wilson", "Dermatologist", "⭐ 4.7",
                "SkinGlow Clinic, Juhu, Mumbai", "Mon–Sat | 10:00 AM – 4:00 PM",
                "Dr. Sarah Wilson is a board-certified dermatologist specializing in skin care, acne treatment, and cosmetic dermatology.",
                R.drawable.doctor1, 19.1075, 72.8263));
        list.add(new Doctor("Dr. Michael Brown", "Cardiologist", "⭐ 4.9",
                "Heart Care Center, Worli, Mumbai", "Mon–Fri | 8:00 AM – 3:00 PM",
                "Dr. Michael Brown is an interventional cardiologist with expertise in minimally invasive heart procedures.",
                R.drawable.doctor3, 19.0130, 72.8153));
        list.add(new Doctor("Dr. Priya Sharma", "General Physician", "⭐ 4.5",
                "HealthFirst Clinic, Borivali, Mumbai", "Mon–Sat | 9:00 AM – 6:00 PM",
                "Dr. Priya Sharma provides comprehensive primary care services with a focus on preventive medicine and patient education.",
                R.drawable.doctor2, 19.2308, 72.8567));
        list.add(new Doctor("Dr. David Miller", "Orthopedic", "⭐ 4.8",
                "BoneJoint Hospital, Thane", "Mon–Sat | 10:00 AM – 5:00 PM",
                "Dr. David Miller is an orthopedic surgeon specializing in joint replacement, sports injuries, and spine surgery.",
                R.drawable.doctor1, 19.2183, 72.9781));
        list.add(new Doctor("Dr. Emily Davis", "Pediatrician", "⭐ 4.7",
                "KidsCare Clinic, Powai, Mumbai", "Mon–Fri | 9:00 AM – 4:00 PM",
                "Dr. Emily Davis is a caring pediatrician dedicated to the health and development of children from birth through adolescence.",
                R.drawable.doctor3, 19.1176, 72.9060));
        list.add(new Doctor("Dr. John Anderson", "Gynecologist", "⭐ 4.6",
                "WomenWell Hospital, Malad, Mumbai", "Mon–Sat | 10:00 AM – 6:00 PM",
                "Dr. John Anderson specializes in women's reproductive health, pregnancy care, and minimally invasive gynecological procedures.",
                R.drawable.doctor2, 19.1874, 72.8487));
        list.add(new Doctor("Dr. Robert Taylor", "Psychiatrist", "⭐ 4.9",
                "MindCare Center, Colaba, Mumbai", "Mon–Fri | 10:00 AM – 5:00 PM",
                "Dr. Robert Taylor is a compassionate psychiatrist offering evidence-based mental health treatment and therapy.",
                R.drawable.doctor1, 18.9067, 72.8147));
        return list;
    }

    public static List<String> getCategories() {
        List<String> cats = new ArrayList<>();
        cats.add("All");
        cats.add("Dentist");
        cats.add("Cardiologist");
        cats.add("Neurologist");
        cats.add("Dermatologist");
        cats.add("General Physician");
        cats.add("Orthopedic");
        cats.add("Pediatrician");
        cats.add("Gynecologist");
        cats.add("Psychiatrist");
        return cats;
    }
    public static List<Doctor> getTopDoctors() {
        List<Doctor> all = getAllDoctors();
        return all.subList(0, Math.min(3, all.size()));
    }
}