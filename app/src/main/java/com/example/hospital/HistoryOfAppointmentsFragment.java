package com.example.hospital;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link HistoryOfAppointmentsFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class HistoryOfAppointmentsFragment extends Fragment {

        private static final String ARG_PARAM1 = "param1";
        private static final String ARG_PARAM2 = "param2";

        private String mParam1;
        private String mParam2;

        private DatabaseManager dbManager;

        public HistoryOfAppointmentsFragment() {
            // Required empty public constructor
        }

        public static HistoryOfAppointmentsFragment newInstance(String param1, String param2) {
            HistoryOfAppointmentsFragment fragment = new HistoryOfAppointmentsFragment();
            Bundle args = new Bundle();
            args.putString(ARG_PARAM1, param1);
            args.putString(ARG_PARAM2, param2);
            fragment.setArguments(args);
            return fragment;
        }

        @Override
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            if (getArguments() != null) {
                mParam1 = getArguments().getString(ARG_PARAM1);
                mParam2 = getArguments().getString(ARG_PARAM2);
            }
            dbManager = new DatabaseManager(requireContext());
        }

        @Override
        public View onCreateView(LayoutInflater inflater, ViewGroup container,
                                 Bundle savedInstanceState) {
            View view = inflater.inflate(R.layout.fragment_history_of_appointments, container, false);

            // Найдите RecyclerView
            RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

            // Получите данные о прошлых записях
            List<Appointment> pastAppointments = dbManager.getPastAppointments();

            // Установите адаптер
            AppointmentAdapter adapter = new AppointmentAdapter(pastAppointments, false);
            recyclerView.setAdapter(adapter);

            return view;
        }
    }