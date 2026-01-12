package com.example.task;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


public class HomeFragment extends Fragment {

    private TextView tvTotalTasks, tvCompletedTasks, tvPendingTasks;
    private CardView cvTotal, cvCompleted, cvPending;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        // Initialisation des vues
        tvTotalTasks = view.findViewById(R.id.tv_total_tasks);
        tvCompletedTasks = view.findViewById(R.id.tv_completed_tasks);
        tvPendingTasks = view.findViewById(R.id.tv_pending_tasks);
        cvTotal = view.findViewById(R.id.cv_total);
        cvCompleted = view.findViewById(R.id.cv_completed);
        cvPending = view.findViewById(R.id.cv_pending);

        // Charger les données (exemple : à remplacer par tes données réelles)
        loadDashboardData();
        return view;
    }
    private void loadDashboardData() {
        // Ici, tu peux récupérer les données depuis une base de données, ViewModel, ou API
        // Pour l'exemple, on utilise des valeurs statiques
        int totalTasks = 24;
        int completedTasks = 12;
        int pendingTasks = totalTasks - completedTasks;

        tvTotalTasks.setText(String.valueOf(totalTasks));
        tvCompletedTasks.setText(String.valueOf(completedTasks));
        tvPendingTasks.setText(String.valueOf(pendingTasks));
    }
}