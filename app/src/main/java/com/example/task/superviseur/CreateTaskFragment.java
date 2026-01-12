package com.example.task.superviseur;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.task.R;

import java.util.ArrayList;
import java.util.List;

public class CreateTaskFragment extends Fragment {

    private EditText etTaskTitle, etTaskDescription, etDueDate;
    private Spinner spAssignedTo, spStatus;
    private Button btnSaveTask;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_create_task, container, false);

        // Initialisation des vues
        etTaskTitle = view.findViewById(R.id.et_task_title);
        etTaskDescription = view.findViewById(R.id.et_task_description);
        etDueDate = view.findViewById(R.id.et_due_date);
        spAssignedTo = view.findViewById(R.id.sp_assigned_to);
        spStatus = view.findViewById(R.id.sp_status);
        btnSaveTask = view.findViewById(R.id.btn_save_task);

        // Exemple de données pour les Spinner
        setupSpinners();

        // Bouton Enregistrer
        btnSaveTask.setOnClickListener(v -> saveTask());

        return view;
    }

    private void setupSpinners() {
        // Statuts
        List<String> statusList = new ArrayList<>();
        statusList.add("En attente");
        statusList.add("En cours");
        statusList.add("Terminé");
        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, statusList);
        statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(statusAdapter);

        // Employés (à remplir avec tes données réelles)
        List<String> employeeList = new ArrayList<>();
        employeeList.add("Employé 1");
        employeeList.add("Employé 2");
        ArrayAdapter<String> employeeAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, employeeList);
        employeeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spAssignedTo.setAdapter(employeeAdapter);
    }

    private void saveTask() {
        String title = etTaskTitle.getText().toString().trim();
        String description = etTaskDescription.getText().toString().trim();
        String dueDate = etDueDate.getText().toString().trim();
        String assignedTo = spAssignedTo.getSelectedItem().toString();
        String status = spStatus.getSelectedItem().toString();

        // Ici, tu peux enregistrer la tâche dans ta base de données ou API
        Toast.makeText(getContext(), "Tâche enregistrée", Toast.LENGTH_SHORT).show();
    }
}