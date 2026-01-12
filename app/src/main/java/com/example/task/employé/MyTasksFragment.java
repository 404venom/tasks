package com.example.task.employé;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task.R;
import com.example.task.model.Task;
import com.example.task.adapter.TaskAdapter;

import java.util.ArrayList;
import java.util.List;

public class MyTasksFragment extends Fragment {

    private RecyclerView rvMyTasks;
    private Spinner spStatusFilter;
    private TaskAdapter taskAdapter;
    private List<Task> taskList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_my_tasks, container, false);

        // Initialisation des vues
        rvMyTasks = view.findViewById(R.id.rv_my_tasks);
        spStatusFilter = view.findViewById(R.id.sp_status_filter);

        // Configuration du RecyclerView
        rvMyTasks.setLayoutManager(new LinearLayoutManager(getContext()));
        taskList = new ArrayList<>();
        taskAdapter = new TaskAdapter(taskList);
        rvMyTasks.setAdapter(taskAdapter);

        // Configuration du filtre par statut
        setupStatusFilter();

        // Charger les tâches (exemple)
        loadMyTasks();

        return view;
    }

    private void setupStatusFilter() {
        List<String> statusList = new ArrayList<>();
        statusList.add("Tous");
        statusList.add("En attente");
        statusList.add("En cours");
        statusList.add("Terminé");
        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, statusList);
        statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatusFilter.setAdapter(statusAdapter);
    }

    private void loadMyTasks() {
        // Exemple de données statiques
        taskList.add(new Task("Tâche 1", "Sierra", "En cours", "01/01/2026"));
        taskList.add(new Task("Tâche 2", "Sierra", "Terminé", "02/01/2026"));
        taskList.add(new Task("Tâche 3", "Sierra", "En attente", "03/01/2026"));
        taskAdapter.notifyDataSetChanged();
    }
}
