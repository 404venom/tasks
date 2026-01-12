package com.example.task.superviseur;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import com.example.task.R;
import com.example.task.adapter.TaskAdapter;

import java.util.ArrayList;
import java.util.List;

import kotlinx.coroutines.scheduling.Task;

public class TaskListFragment extends Fragment {

    private RecyclerView rvTasks;
    private Spinner spStatus, spEmployee, spDate;
    private TaskAdapter taskAdapter;
    private List<Task> taskList;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_task_list, container, false);

        // Initialisation des vues
        rvTasks = view.findViewById(R.id.rv_tasks);
        spStatus = view.findViewById(R.id.sp_status);
        spEmployee = view.findViewById(R.id.sp_employee);
        spDate = view.findViewById(R.id.sp_date);

        // Configuration du RecyclerView
        rvTasks.setLayoutManager(new LinearLayoutManager(getContext()));
        taskList = new ArrayList<>();
        taskAdapter = new TaskAdapter(taskList);
        rvTasks.setAdapter(taskAdapter);

        // Exemple de données pour les filtres
        setupFilters();

        // Charger les tâches (à remplacer par tes données réelles)
        loadTasks();

        return view;
    }
    private void setupFilters() {
        // Filtre par statut
        List<String> statusList = new ArrayList<>();
        statusList.add("Tous");
        statusList.add("En attente");
        statusList.add("En cours");
        statusList.add("Terminé");
        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, statusList);
        statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(statusAdapter);

        // Filtre par employé (à remplir avec tes données)
        List<String> employeeList = new ArrayList<>();
        employeeList.add("Tous");
        employeeList.add("Employé 1");
        employeeList.add("Employé 2");
        ArrayAdapter<String> employeeAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, employeeList);
        employeeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEmployee.setAdapter(employeeAdapter);

        // Filtre par date (à personnaliser)
        List<String> dateList = new ArrayList<>();
        dateList.add("Cette semaine");
        dateList.add("Ce mois");
        dateList.add("Toutes");
        ArrayAdapter<String> dateAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, dateList);
        dateAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spDate.setAdapter(dateAdapter);
    }

    private void loadTasks() {
        // Exemple de données statiques
        taskList.add(new Task("Tâche 1", "Employé 1", "En cours", "01/01/2026"));
        taskList.add(new Task("Tâche 2", "Employé 2", "Terminé", "02/01/2026"));
        taskAdapter.notifyDataSetChanged();
    }
}