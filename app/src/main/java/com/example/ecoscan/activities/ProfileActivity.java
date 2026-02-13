package com.example.ecoscan.activities;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import com.example.ecoscan.R;
import com.example.ecoscan.utils.QRUtils;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class ProfileActivity extends AppCompatActivity {

    private ImageView ivQRCode;
    private TextView tvName, tvEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }

        ivQRCode = findViewById(R.id.iv_qrcode);
        tvName = findViewById(R.id.tv_profile_name);
        tvEmail = findViewById(R.id.tv_profile_email);
        CardView cvHistory = findViewById(R.id.cv_history);
        CardView btnLogout = findViewById(R.id.btn_logout);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        String userId;
        
        if (user != null) {
            userId = user.getUid();
            tvEmail.setText(user.getEmail());
            tvName.setText(user.getDisplayName() != null && !user.getDisplayName().isEmpty() ? user.getDisplayName() : "User EcoScan");
            if (btnLogout != null) btnLogout.setVisibility(View.VISIBLE);
        } else {
            userId = "DEVELOPER_MODE_BYPASS";
            tvName.setText("Developer");
            tvEmail.setText("Mode Bypass Aktif");
            if (btnLogout != null) btnLogout.setVisibility(View.GONE);
        }

        Bitmap qrBitmap = QRUtils.generateQRCode(userId, 500, 500);
        if (ivQRCode != null && qrBitmap != null) {
            ivQRCode.setImageBitmap(qrBitmap);
        }

        if (cvHistory != null) {
            cvHistory.setOnClickListener(v -> {
                Intent intent = new Intent(ProfileActivity.this, HistoryActivity.class);
                startActivity(intent);
            });
        }
        
        if (user != null && btnLogout != null) {
             btnLogout.setOnClickListener(v -> {
                FirebaseAuth.getInstance().signOut();
                Toast.makeText(this, "Berhasil Keluar", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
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