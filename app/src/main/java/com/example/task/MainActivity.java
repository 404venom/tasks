package com.example.task;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.task.employé.MyTasksFragment;
import com.example.task.superviseur.TaskListFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Récupérer le rôle de l'utilisateur (ex: depuis les préférences ou Intent)
        String userRole = getIntent().getStringExtra("USER_ROLES");

        if (userRole != null) {
            if (userRole.equals("superviseur")) {
                loadFragment(new TaskListFragment());
            } else if (userRole.equals("employe")) {
                loadFragment(new MyTasksFragment());
            }
        } else {
            // Par défaut, charger HomeFragment
            loadFragment(new HomeFragment());
        }
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                selectedFragment = new HomeFragment();
            } else if (itemId == R.id.nav_tasks) {
                // Charger TaskListFragment ou MyTasksFragment selon le rôle
                String userRole = getIntent().getStringExtra("USER_ROLE");
                if (userRole.equals("superviseur")) {
                    selectedFragment = new TaskListFragment();
                } else {
                    selectedFragment = new MyTasksFragment();
                }
            } else if (itemId == R.id.nav_profile) {
                selectedFragment = new ProfileFragment();
            }
            if (selectedFragment != null) {
                loadFragment(selectedFragment);
            }
            return true;
        });

    }

    private void loadFragment(Fragment fragment){
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }
}