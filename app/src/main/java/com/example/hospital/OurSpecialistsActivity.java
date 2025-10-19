package com.example.hospital;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class OurSpecialistsActivity extends AppCompatActivity {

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
        setContentView(R.layout.activity_our_specialists);

        ViewPager2 viewPager = findViewById(R.id.viewPager);

        // Получаем список врачей
        List<Doctor> doctors = DoctorData.getDoctors();

        // Устанавливаем адаптер
        DoctorPagerAdapter adapter = new DoctorPagerAdapter(doctors);
        viewPager.setAdapter(adapter);
    }

    public static Intent newIntent(Context context) {
        return new Intent(context, OurSpecialistsActivity.class);
    }

}