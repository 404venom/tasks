package com.example.task;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {

    private EditText etName, etEmail, etPhone;
    private Button btnSave, btnLogout;
    private TextView tvUserRole;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Initialisation des vues
        etName = view.findViewById(R.id.et_name);
        etEmail = view.findViewById(R.id.et_email);
        etPhone = view.findViewById(R.id.et_phone);
        tvUserRole = view.findViewById(R.id.tv_user_role);
        btnSave = view.findViewById(R.id.btn_save);
        btnLogout = view.findViewById(R.id.btn_logout);

        // Charger les données de l'utilisateur (exemple)
        loadUserData();

        // Bouton Enregistrer
        btnSave.setOnClickListener(v -> saveUserData());

        // Bouton Déconnexion
        btnLogout.setOnClickListener(v -> logout());

        return view;
    }

    private void loadUserData() {
        // Exemple : Remplace par tes données réelles (SharedPreferences, Room, Firebase, etc.)
        etName.setText("Nom Utilisateur");
        etEmail.setText("utilisateur@example.com");
        etPhone.setText("0612345678");
        tvUserRole.setText("Superviseur"); // À récupérer depuis la session
    }

    private void saveUserData() {
        // Enregistrer les modifications (exemple)
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();

        // Ici, tu peux mettre à jour les données dans ta base de données ou API
        Toast.makeText(getContext(), "Profil mis à jour", Toast.LENGTH_SHORT).show();
    }

    private void logout() {
        // Déconnexion : rediriger vers LoginActivity
        Intent intent = new Intent(getActivity(), LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        getActivity().finish();
    }
}