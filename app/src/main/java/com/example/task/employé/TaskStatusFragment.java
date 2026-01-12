package com.example.task.employé;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.task.R;

public class TaskStatusFragment extends Fragment {

    private TextView tvTaskTitle, tvAssignedTo, tvDueDate;
    private Spinner spStatus;
    private Button btnUpdateStatus;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_task_status, container, false);

        // Initialisation des vues
        tvTaskTitle = view.findViewById(R.id.tv_task_title);
        tvAssignedTo = view.findViewById(R.id.tv_assigned_to);
        tvDueDate = view.findViewById(R.id.tv_due_date);
        spStatus = view.findViewById(R.id.sp_status);
        btnUpdateStatus = view.findViewById(R.id.btn_update_status);

        // Exemple : Récupérer les données de la tâche depuis les arguments
        Bundle args = getArguments();
        if (args != null) {
            String title = args.getString("TASK_TITLE", "Tâche sans titre");
            String assignedTo = args.getString("ASSIGNED_TO", "Non assigné");
            String dueDate = args.getString("DUE_DATE", "Non définie");
            tvTaskTitle.setText(title);
            tvAssignedTo.setText(assignedTo);
            tvDueDate.setText(dueDate);
        }

        // Configuration du Spinner pour le statut
        setupStatusSpinner();

        // Bouton Mettre à jour
        btnUpdateStatus.setOnClickListener(v -> updateTaskStatus());

        return view;
    }

    private void setupStatusSpinner() {
        String[] statuses = {"En attente", "En cours", "Terminé"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, statuses);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(adapter);
    }

    private void updateTaskStatus() {
        String newStatus = spStatus.getSelectedItem().toString();
        // Ici, tu peux mettre à jour le statut de la tâche dans ta base de données ou API
        Toast.makeText(getContext(), "Statut mis à jour : " + newStatus, Toast.LENGTH_SHORT).show();
    }
}
