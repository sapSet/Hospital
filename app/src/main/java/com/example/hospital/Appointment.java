package com.example.hospital;

public class Appointment {
    private int date;
    private int time;
    private String doctorName;
    private String patientName;

    // Конструктор и геттеры/сеттеры
    public Appointment(int date, int time, String doctorName, String patientName) {
        this.date = date;
        this.time = time;
        this.doctorName = doctorName;
        this.patientName = patientName;
    }

    public int getDate() {
        return date;
    }

    public int getTime() {
        return time;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getPatientName() {
        return patientName;
    }
}
