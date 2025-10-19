package com.example.hospital;

import android.app.AlertDialog;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AppointmentAdapter extends RecyclerView.Adapter<AppointmentAdapter.ViewHolder> {

    private final List<Appointment> appointments;
    private final boolean isDeletable;

    public AppointmentAdapter(List<Appointment> appointments, boolean isDeletable) {
        this.appointments = appointments;
        this.isDeletable = isDeletable;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_appointment, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Appointment appointment = appointments.get(position);

        // Форматируем дату и время
        String formattedDate = formatDate(appointment.getDate());
        String formattedTime = formatTime(appointment.getTime());

        // Устанавливаем данные
        holder.dateTextView.setText(formattedDate);
        holder.timeTextView.setText(formattedTime);
        holder.doctorNameTextView.setText(appointment.getDoctorName());
        holder.patientNameTextView.setText(appointment.getPatientName());

        // Показываем или скрываем кнопку "Удалить"
        if (isDeletable) {
            holder.deleteButton.setVisibility(View.VISIBLE);
            holder.deleteButton.setOnClickListener(v -> {
                new AlertDialog.Builder(holder.itemView.getContext())
                        .setTitle(R.string.text_delete)
                        .setMessage(R.string.text_delete_sure)
                        .setPositiveButton(R.string.yes, (dialog, which) -> {
                            // Удаляем запись из базы данных
                            DatabaseManager dbManager = new DatabaseManager(holder.itemView.getContext());
                            dbManager.deleteAppointment(
                                    appointment.getDate(),
                                    appointment.getTime(),
                                    appointment.getDoctorName(),
                                    appointment.getPatientName()
                            );

                            // Удаляем запись из списка и обновляем RecyclerView
                            appointments.remove(position);
                            notifyItemRemoved(position);
                        })
                        .setNegativeButton(R.string.cancel, null)
                        .create()
                        .show();
            });
        } else {
            holder.deleteButton.setVisibility(View.GONE); // Скрываем кнопку для других записей
        }

    }


    @Override
    public int getItemCount() {
        return appointments.size();
    }

    private String formatDate(int date) {
        String dateString = String.valueOf(date);
        String year = dateString.substring(0, 4);
        String month = dateString.substring(4, 6);
        String day = dateString.substring(6, 8);
        return day + "/" + month + "/" + year;
    }

    private String formatTime(int time) {
        String timeString = String.valueOf(time);
        String hours = timeString.substring(0, 2);
        String minutes = timeString.substring(2, 4);
        return hours + ":" + minutes;
    }



    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView dateTextView, timeTextView, doctorNameTextView, patientNameTextView;
        Button deleteButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            dateTextView = itemView.findViewById(R.id.date);
            timeTextView = itemView.findViewById(R.id.time);
            doctorNameTextView = itemView.findViewById(R.id.doctor_name);
            patientNameTextView = itemView.findViewById(R.id.patient_name);
            deleteButton = itemView.findViewById(R.id.button_delete);
        }
    }
}

