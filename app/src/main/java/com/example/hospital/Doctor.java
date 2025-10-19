package com.example.hospital;

public class Doctor {
    private String name;
    private String specialty;
    private String degree;
    private int experience;
    private int photoResId;

    public Doctor(String name, String specialty, String degree, int experience, int photoResId) {
        this.name = name;
        this.specialty = specialty;
        this.degree = degree;
        this.experience = experience;
        this.photoResId = photoResId;
    }

    public String getName() {
        return name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public String getDegree() {
        return degree;
    }

    public int getExperience() {
        return experience;
    }

    public int getPhotoResId() {
        return photoResId;
    }
}
