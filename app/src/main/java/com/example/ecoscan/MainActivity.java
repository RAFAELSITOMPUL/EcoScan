package com.example.ecoscan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ecoscan.activities.InputActivity;
import com.example.ecoscan.activities.MapActivity;
import com.example.ecoscan.activities.ProfileActivity;
import com.example.ecoscan.activities.ReminderActivity;
import com.example.ecoscan.activities.ScanActivity;
import com.example.ecoscan.activities.StatistikActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // Inisialisasi tombol-tombol di dashboard tengah
        setupDashboardButton(R.id.btn_scan, ScanActivity.class);
        setupDashboardButton(R.id.btn_input, InputActivity.class);
        setupDashboardButton(R.id.btn_stats, StatistikActivity.class);
        setupDashboardButton(R.id.btn_map, MapActivity.class);
        setupDashboardButton(R.id.btn_profile, ProfileActivity.class);
        setupDashboardButton(R.id.btn_reminder, ReminderActivity.class);

        // Tombol Keluar
        View btnExit = findViewById(R.id.btn_exit);
        if (btnExit != null) {
            btnExit.setOnClickListener(v -> finishAffinity());
        }

        // Logika Bottom Navigation (Footer)
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        if (bottomNav != null) {
            bottomNav.setOnItemSelectedListener(item -> {
                int id = item.getItemId();
                
                if (id == R.id.nav_home) {
                    return true;
                } else if (id == R.id.nav_scan) {
                    startActivity(new Intent(this, ScanActivity.class));
                    return true;
                } else if (id == R.id.nav_input) {
                    // Ini tombol "Add" di footer yang kamu maksud
                    Toast.makeText(this, "Membuka Form Input...", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(this, InputActivity.class));
                    return true;
                } else if (id == R.id.nav_statistik) {
                    startActivity(new Intent(this, StatistikActivity.class));
                    return true;
                } else if (id == R.id.nav_profile) {
                    startActivity(new Intent(this, ProfileActivity.class));
                    return true;
                }
                return false;
            });
            
            // Set Home sebagai menu aktif pertama
            bottomNav.setSelectedItemId(R.id.nav_home);
        }
    }

    private void setupDashboardButton(int viewId, Class<?> activityClass) {
        View view = findViewById(viewId);
        if (view != null) {
            view.setOnClickListener(v -> startActivity(new Intent(this, activityClass)));
        }
    }
}