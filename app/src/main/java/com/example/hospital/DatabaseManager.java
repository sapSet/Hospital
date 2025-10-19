package com.example.hospital;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

// Класс DatabaseManager отвечает за управление базой данных приложений.
// Он включает методы для добавления, получения и удаления записей,
// а также вычисление текущей даты в формате YYYYMMDD.
public class DatabaseManager {

    // Помощник для работы с SQLite базой данных.
    private DatabaseHelper dbHelper;

    // Конструктор класса. Принимает Context для инициализации помощника базы данных.
    public DatabaseManager(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    /**
     * Добавляет новую запись о приёме в базу данных.
     *
     * @param date       Дата приёма в формате YYYYMMDD.
     * @param time       Время приёма в формате HHMM.
     * @param doctorName Имя врача.
     * @param patientName ФИО пациента.
     * @param snils      СНИЛС пациента.
     */
    public void insertAppointment(int date, int time, String doctorName, String patientName, String snils) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_DATE, date);
        values.put(DatabaseHelper.COLUMN_TIME, time);
        values.put(DatabaseHelper.COLUMN_DOCTOR_NAME, doctorName);
        values.put(DatabaseHelper.COLUMN_PATIENT_NAME, patientName);
        values.put(DatabaseHelper.COLUMN_SNILS, snils);

        // Вставляем данные в таблицу базы данных.
        db.insert(DatabaseHelper.TABLE_NAME, null, values);
        db.close(); // Закрываем соединение с базой данных.
    }

    /**
     * Получает список прошлых записей (до текущей даты).
     *
     * @return Список объектов Appointment, представляющих записи.
     */
    public List<Appointment> getPastAppointments() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        // SQL-запрос для получения записей с датой меньше текущей.
        String query = "SELECT date, time, doctor_name, patient_name FROM appointments WHERE date < ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(getTodayDate())});

        List<Appointment> appointments = new ArrayList<>();
        // Обходим курсор и создаём объекты Appointment.
        while (cursor.moveToNext()) {
            int date = cursor.getInt(0);
            int time = cursor.getInt(1);
            String doctorName = cursor.getString(2);
            String patientName = cursor.getString(3);
            appointments.add(new Appointment(date, time, doctorName, patientName));
        }
        cursor.close(); // Закрываем курсор.
        db.close(); // Закрываем соединение с базой данных.
        return appointments;
    }

    /**
     * Получает список запланированных записей (на текущую или более позднюю дату).
     *
     * @return Список объектов Appointment, представляющих записи.
     */
    public List<Appointment> getUpcomingAppointments() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        // SQL-запрос для получения записей с датой больше или равной текущей.
        String query = "SELECT date, time, doctor_name, patient_name FROM appointments WHERE date >= ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(getTodayDate())});

        List<Appointment> appointments = new ArrayList<>();
        // Обходим курсор и создаём объекты Appointment.
        while (cursor.moveToNext()) {
            int date = cursor.getInt(0);
            int time = cursor.getInt(1);
            String doctorName = cursor.getString(2);
            String patientName = cursor.getString(3);
            appointments.add(new Appointment(date, time, doctorName, patientName));
        }
        cursor.close(); // Закрываем курсор.
        db.close(); // Закрываем соединение с базой данных.
        return appointments;
    }

    /**
     * Удаляет запись о приёме из базы данных.
     * @param date       Дата приёма в формате YYYYMMDD.
     * @param time       Время приёма в формате HHMM.
     * @param doctorName Имя врача.
     * @param patientName ФИО пациента.
     */
    public void deleteAppointment(int date, int time, String doctorName, String patientName) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // Условие для удаления записи.
        String whereClause = "date = ? AND time = ? AND doctor_name = ? AND patient_name = ?";
        String[] whereArgs = {String.valueOf(date), String.valueOf(time), doctorName, patientName};

        // Удаляем запись.
        db.delete(DatabaseHelper.TABLE_NAME, whereClause, whereArgs);
        db.close(); // Закрываем соединение с базой данных.
    }

    /**
     * Вычисляет текущую дату в формате YYYYMMDD.
     *
     * @return Текущая дата в виде целого числа.
     */
    private int getTodayDate() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH) + 1; // Месяцы начинаются с 0, поэтому добавляем 1.
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        return year * 10000 + month * 100 + day; // Преобразуем дату в формат YYYYMMDD.
    }
}

