package com.example.hospital;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;

public class MyAppointmentsActivity extends AppCompatActivity {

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
        setContentView(R.layout.activity_my_appointments);

        // Устанавливаем начальный фрагмент (например, с прошлыми записями)
        replaceFragment(new HistoryOfAppointmentsFragment());

        // Обработчики для кнопок
        findViewById(R.id.buttonHistoryOfAppointments).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                replaceFragment(new HistoryOfAppointmentsFragment());
            }
        });

        findViewById(R.id.buttonUpcomingAppointments).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                replaceFragment(new UpcomingAppointmentsFragment());
            }
        });
    }

    /**
     * Метод для замены фрагмента в контейнере.
     * @param fragment Фрагмент, который нужно показать.
     */
    private void replaceFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
    public static Intent newIntent(Context context) {
        return new Intent(context, MyAppointmentsActivity.class);
    }

}