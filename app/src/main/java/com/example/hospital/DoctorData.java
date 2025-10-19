package com.example.hospital;

import java.util.ArrayList;
import java.util.List;

public class DoctorData {
    private static List<Doctor> doctors;

    public static List<Doctor> getDoctors() {
        if (doctors == null) {
            doctors = new ArrayList<>();
            doctors.add(new Doctor("Татьяна Александровна Ермолова", "Терапевт", "Кандидат медицинских наук", 15, R.drawable.doctor1));
            doctors.add(new Doctor("Анастасия Григорьевна Добролюбова", "Педиатр", "Кандидат медицинских наук", 10, R.drawable.doctor2));
            doctors.add(new Doctor("Марина Николаевна Соколова", "Кардиолог", "Доктор медицинских наук", 20, R.drawable.doctor3));
            doctors.add(new Doctor("Наталья Юрьевна Романова", "Невролог", "Кандидат медицинских наук", 12, R.drawable.doctor4));
            doctors.add(new Doctor("Елена Александровна Иванова", "Гастроэнтеролог", "Кандидат медицинских наук", 8, R.drawable.doctor5));
            doctors.add(new Doctor("Ирина Павловна Кузнецова", "Эндокринолог", "Доктор медицинских наук", 18, R.drawable.doctor6));
            doctors.add(new Doctor("Михаил Евгеньевич Иванов", "Хирург", "Доктор медицинских наук", 20, R.drawable.doctor7));
            doctors.add(new Doctor("Евгений Михайлович Лобов", "Ортопед", "Кандидат медицинских наук", 14, R.drawable.doctor8));
            doctors.add(new Doctor("Аркадий Владимирович Шольц", "Дерматолог", "Кандидат медицинских наук", 11, R.drawable.doctor9));
            doctors.add(new Doctor("Алексей Викторович Смирнов", "Уролог", "Доктор медицинских наук", 25, R.drawable.doctor10));
            doctors.add(new Doctor("Максим Сергеевич Волков", "Офтальмолог", "Кандидат медицинских наук", 9, R.drawable.doctor11));
            doctors.add(new Doctor("Дмитрий Владимирович Федоров", "Оториноларинголог", "Доктор медицинских наук", 12, R.drawable.doctor12));
            doctors.add(new Doctor("Андрей Борисович Беляев", "Ревматолог", "Кандидат медицинских наук", 13, R.drawable.doctor13));
            doctors.add(new Doctor("Виктор Дмитриевич Петров", "Гинеколог", "Доктор медицинских наук", 17, R.drawable.doctor14));
        }
        return doctors;
    }
}
