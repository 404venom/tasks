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

    private String userRole; // 🔹 declare once at class level

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // 🔹 get role ONCE
        userRole = getIntent().getStringExtra("USER_ROLE");

        if (userRole != null) {
            if (userRole.equals("superviseur")) {
                loadFragment(new TaskListFragment());
            } else if (userRole.equals("employe")) {
                loadFragment(new MyTasksFragment());
            }
        } else {
            loadFragment(new HomeFragment());
        }

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {

            Fragment selectedFragment = null;

            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                selectedFragment = new HomeFragment();

            } else if (itemId == R.id.nav_tasks) {
                // 🔹 reuse userRole (NO redeclaration)
                if ("superviseur".equals(userRole)) {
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

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }
}
