package com.example.hospital;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class MakeAnAppointmentActivity extends AppCompatActivity {

    private Button buttonChooseDate;
    private Button buttonChooseTime;
    private Button buttonMakeAnAppointment;

    private EditText editTextTextPersonName;
    private EditText editTextTextPersonSNILS;

    private Spinner spinnerChooseDoctor;
    private ImageView imageDoctor;

    private List<String> doctors = new ArrayList<>();
    private DatabaseManager dbManager = new DatabaseManager(this);

    private int selectedDateInt;
    private int selectedTimeInt;

    //метод для инициализации переменных при помощи поиска по id на View
    private void init() {
        buttonChooseDate = findViewById(R.id.buttonChooseDate);
        buttonChooseTime = findViewById(R.id.buttonChooseTime);
        buttonMakeAnAppointment = findViewById(R.id.buttonMakeAnAppointment);

        editTextTextPersonName = findViewById(R.id.editTextTextPersonName);
        editTextTextPersonSNILS = findViewById(R.id.editTextTextPersonSNILS);

        spinnerChooseDoctor = findViewById(R.id.spinner);

        setChooseDoctorSpinner();


    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Подключаем файл меню
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        // Обрабатываем нажатия на пункты меню
        switch (item.getItemId()) {
            case R.id.menu_make_appointment:
                // Переход в активность "Записаться к врачу"
                startActivity(new Intent(this, MakeAnAppointmentActivity.class));
                finish();
                return true;
            case R.id.menu_specialists:
                // Переход в активность "Наши специалисты"
                startActivity(new Intent(this, OurSpecialistsActivity.class));
                finish();
                return true;
            case R.id.menu_my_appointments:
                // Переход в активность "Мои записи"
                startActivity(new Intent(this, MyAppointmentsActivity.class));
                finish();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_make_an_appointment);
        init();

        // Lambda выражение, которое является обработчиком события нажатия при выборе даты
        buttonChooseDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            // Создание DatePickerDialog и обработка выбора даты
            DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, selectedYear, selectedMonth, selectedDay) -> {
                Calendar selectedDate = Calendar.getInstance();
                selectedDate.set(selectedYear, selectedMonth, selectedDay);
                Calendar currentDate = Calendar.getInstance();

                //проверка, что дата не находится в прошлом
                if (selectedDate.before(currentDate)) {
                    Toast.makeText(this, R.string.error_date_before_current, Toast.LENGTH_SHORT).show();
                } else {
                    String selectedDateString = getString(R.string.chosen_date) +" "+ selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                    buttonChooseDate.setText(selectedDateString); // Установить дату как текст кнопки
                    selectedDateInt = selectedYear * 10000 + (selectedMonth + 1) * 100 + selectedDay;
                }
            }, year, month, day);
            datePickerDialog.show(); //отобразить календарь для выбора даты

        });
        // Lambda выражение, которое является обработчиком события нажатия при выборе времени посещения
        buttonChooseTime.setOnClickListener(v -> {
            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    MakeAnAppointmentActivity.this, (view, hourOfDay, minute) -> {
                if (hourOfDay < 9 || hourOfDay > 21) {
                    Toast.makeText(MakeAnAppointmentActivity.this, R.string.select_correct_time, Toast.LENGTH_SHORT).show();
                } else {
                    // Форматируем время и устанавливаем текст кнопки
                    String time = getString(R.string.chosen_time) + " " + formatTime(hourOfDay, minute);
                    selectedTimeInt = hourOfDay * 100 + minute;
                    buttonChooseTime.setText(time);
                }
            }, 12, 0, true // Начальное время 12:00 и 24-часовой формат
            );
            timePickerDialog.show();
        });


        buttonMakeAnAppointment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int spinnerPos = spinnerChooseDoctor.getSelectedItemPosition();
                String dateText = buttonChooseDate.getText().toString();
                String timeText = buttonChooseTime.getText().toString();
                String personSnils = editTextTextPersonSNILS.getText().toString();
                String personName = editTextTextPersonName.getText().toString();

                // Проверяем, выбран ли реальный врач (подсказка находится на позиции 0)
                if (spinnerPos == 0) {
                    Toast.makeText(MakeAnAppointmentActivity.this, "Выберите врача", Toast.LENGTH_SHORT).show();
                    return;
                }
                // проверка на заполненность всех полей
                if (personName != null && personSnils != null && !dateText.equals(getString(R.string.buttonText_choose_date)) &&
                        !timeText.equals(getString(R.string.buttonText_choose_time)) && spinnerPos != 0) {

                    // Формируем строку с данными для отображения в AlertDialog
                    String doctorName = spinnerChooseDoctor.getSelectedItem().toString();
                    String formattedTime = formatTime(selectedTimeInt / 100, selectedTimeInt % 100);
                    String appointmentDetails = "Доктор: " + doctorName + "\n" +
                            "Дата приёма: " + dateText + "\n" +
                            "Время приёма: " + formattedTime;

                    // Создаем AlertDialog для отображения выбранной записи
                    new AlertDialog.Builder(MakeAnAppointmentActivity.this)
                            .setTitle(R.string.apply_appointment)
                            .setMessage(appointmentDetails)
                            .setPositiveButton("ОК", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialogInterface, int i) {
                                    finish();
                                }
                            })
                            .create()
                            .show();
                    dbManager.insertAppointment(selectedDateInt,selectedTimeInt,doctorName,personName,personSnils);
                } else Toast.makeText(MakeAnAppointmentActivity.this, R.string.fill_all_fields, Toast.LENGTH_SHORT).show();

            }
        });

    }

    private String formatTime(int hourOfDay, int minute) {
        return String.format("%02d:%02d", hourOfDay, minute); // Форматирует в HH:MM с ведущими нулями
    }

    private void setChooseDoctorSpinner() {
        // Получаем список врачей из DoctorData
        List<Doctor> doctors = DoctorData.getDoctors();

        // Создаём отдельный список для отображения в Spinner
        List<String> doctorNames = new ArrayList<>();
        doctorNames.add("Выберите лечащего врача"); // Подсказка
        for (Doctor doctor : doctors) {
            doctorNames.add(doctor.getName());
        }

        // Настраиваем адаптер для Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, doctorNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerChooseDoctor.setAdapter(adapter);

        // Настройка обработки выбора
        spinnerChooseDoctor.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    // Меняем цвет текста подсказки
                    ((TextView) parent.getChildAt(0)).setTextColor(Color.GRAY);
                } else {
                    // Восстанавливаем стандартный цвет текста
                    ((TextView) parent.getChildAt(0)).setTextColor(Color.BLACK);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Ничего не делаем
            }
        });
    }



    public static Intent newIntent(Context context) {
        return new Intent(context, MakeAnAppointmentActivity.class);
    }


}