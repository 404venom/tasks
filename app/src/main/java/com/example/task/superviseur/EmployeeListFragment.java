package com.example.task.superviseur;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task.model.Employee;
import com.example.task.adapter.EmployeeAdapter;
import com.example.task.R;

import java.util.ArrayList;
import java.util.List;

public class EmployeeListFragment extends Fragment {

    private RecyclerView rvEmployees;
    private EmployeeAdapter employeeAdapter;
    private List<Employee> employeeList;
    private Button btnAddEmployee;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_employee_list, container, false);

        // Initialisation des vues
        rvEmployees = view.findViewById(R.id.rv_employees);
        btnAddEmployee = view.findViewById(R.id.btn_add_employee);

        // Configuration du RecyclerView
        rvEmployees.setLayoutManager(new LinearLayoutManager(getContext()));
        employeeList = new ArrayList<>();
        employeeAdapter = new EmployeeAdapter(employeeList);
        rvEmployees.setAdapter(employeeAdapter);

        // Charger les employés (exemple)
        loadEmployees();

        // Bouton Ajouter un employé
        btnAddEmployee.setOnClickListener(v -> addEmployee());

        return view;
    }

    private void loadEmployees() {
        // Exemple de données statiques
        employeeList.add(new Employee("Employé 1", "employe1@example.com", "0612345678"));
        employeeList.add(new Employee("Employé 2", "employe2@example.com", "0687654321"));
        employeeAdapter.notifyDataSetChanged();
    }

    private void addEmployee() {
        // Logique pour ajouter un employé (exemple : ouvrir un dialogue)
        Toast.makeText(getContext(), "Ajouter un employé", Toast.LENGTH_SHORT).show();
    }
}
