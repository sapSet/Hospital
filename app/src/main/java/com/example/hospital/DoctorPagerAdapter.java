package com.example.hospital;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DoctorPagerAdapter extends RecyclerView.Adapter<DoctorPagerAdapter.ViewHolder> {

    private final List<Doctor> doctors;

    public DoctorPagerAdapter(List<Doctor> doctors) {
        this.doctors = doctors;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_doctor, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Doctor doctor = doctors.get(position);
        holder.photoImageView.setImageResource(doctor.getPhotoResId());
        holder.nameTextView.setText(doctor.getName());
        holder.specialtyTextView.setText("Специальность: " + doctor.getSpecialty());
        holder.degreeTextView.setText("Научная степень: " + doctor.getDegree());
        holder.experienceTextView.setText("Стаж работы: " + doctor.getExperience() + " лет");
    }

    @Override
    public int getItemCount() {
        return doctors.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView photoImageView;
        TextView nameTextView, specialtyTextView, degreeTextView, experienceTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            photoImageView = itemView.findViewById(R.id.doctor_photo);
            nameTextView = itemView.findViewById(R.id.doctor_name);
            specialtyTextView = itemView.findViewById(R.id.doctor_specialty);
            degreeTextView = itemView.findViewById(R.id.doctor_degree);
            experienceTextView = itemView.findViewById(R.id.doctor_experience);
        }
    }
}
