package com.example.hospital;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.Toolbar;


public class MainActivity extends AppCompatActivity {

    private Button buttonMakeAnAppointment;
    private Button buttonHistoryOfAppointments;
    private Button buttonOurSpecialists;


    //метод для инициализации переменных при помощи поиска по id на View
    private void init(){
        buttonMakeAnAppointment = findViewById(R.id.buttonMakeAnAppointment);
        buttonHistoryOfAppointments = findViewById(R.id.buttonMyAppointments);
        buttonOurSpecialists = findViewById(R.id.buttonOurSpecialists);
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
                return true;
            case R.id.menu_specialists:
                // Переход в активность "Наши специалисты"
                startActivity(new Intent(this, OurSpecialistsActivity.class));
                return true;
            case R.id.menu_my_appointments:
                // Переход в активность "Мои записи"
                startActivity(new Intent(this, MyAppointmentsActivity.class));
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        init();

        buttonMakeAnAppointment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = MakeAnAppointmentActivity.newIntent(MainActivity.this);
                startActivity(intent);
            }
        });
        buttonHistoryOfAppointments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = MyAppointmentsActivity.newIntent(MainActivity.this);
                startActivity(intent);
            }
        });
        buttonOurSpecialists.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = OurSpecialistsActivity.newIntent(MainActivity.this);
                startActivity(intent);
            }
        });

    }

}