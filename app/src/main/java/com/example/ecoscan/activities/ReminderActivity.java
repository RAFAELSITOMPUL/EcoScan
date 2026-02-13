package com.example.ecoscan.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import com.example.ecoscan.R;

public class ReminderActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reminder);

        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }

        // Inisialisasi View
        CardView cardJadwal = findViewById(R.id.card_jadwal);
        Button btnLihatSemua = findViewById(R.id.btn_lihat_semua);

        // Klik pada Card Jadwal
        if (cardJadwal != null) {
            cardJadwal.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(ReminderActivity.this, "Detail Jadwal akan segera hadir!", Toast.LENGTH_SHORT).show();
                }
            });
        }

        // Klik pada tombol Lihat Semua
        if (btnLihatSemua != null) {
            btnLihatSemua.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(ReminderActivity.this, "Fitur Tips Lengkap sedang dikembangkan!", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}