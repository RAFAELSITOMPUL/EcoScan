package com.example.ecoscan.activities;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.ecoscan.R;
import com.example.ecoscan.database.DBHelper;
import com.example.ecoscan.database.SampahModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class InputActivity extends AppCompatActivity {

    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private EditText etBerat;
    private AutoCompleteTextView autoJenis;
    private Button btnInputData, btnAddPhoto;
    private ImageView ivPhoto;
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input);

        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("Input Sampah");
            }
        }

        dbHelper = new DBHelper(this);

        etBerat = findViewById(R.id.et_berat);
        autoJenis = findViewById(R.id.auto_jenis);
        btnInputData = findViewById(R.id.btn_input_data);
        btnAddPhoto = findViewById(R.id.btn_add_photo);
        ivPhoto = findViewById(R.id.iv_photo);

        // Setup Dropdown (Spinner/AutoComplete)
        String[] jenisSampah = {"Botol Plastik", "Kertas/Kardus", "Kaleng Logam", "Botol Kaca", "Sampah Organik", "Elektronik", "Lainnya"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, jenisSampah);
        if (autoJenis != null) {
            autoJenis.setAdapter(adapter);
        }

        if (btnAddPhoto != null) {
            btnAddPhoto.setOnClickListener(v -> dispatchTakePictureIntent());
        }

        if (btnInputData != null) {
            btnInputData.setOnClickListener(v -> saveData());
        }

        // Cek jika ada data dari Scanner
        String qrData = getIntent().getStringExtra("QR_DATA_EXTRA");
        if (qrData != null && autoJenis != null) {
            autoJenis.setText(qrData, false);
        }
    }

    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        } else {
            Toast.makeText(this, "Tidak ada aplikasi kamera", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK && data != null) {
            Bundle extras = data.getExtras();
            Bitmap imageBitmap = (Bitmap) extras.get("data");
            if (ivPhoto != null) {
                ivPhoto.setImageBitmap(imageBitmap);
            }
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

    private void saveData() {
        if (etBerat == null || autoJenis == null) return;

        String beratStr = etBerat.getText().toString().trim();
        String jenis = autoJenis.getText().toString().trim();

        if (beratStr.isEmpty() || jenis.isEmpty()) {
            Toast.makeText(this, "Harap isi semua data", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double berat = Double.parseDouble(beratStr);
            String tanggal = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

            SampahModel sampah = new SampahModel("Plastik", berat, jenis, tanggal, "");
            long id = dbHelper.addSampah(sampah);

            if (id > 0) {
                Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Gagal menyimpan data", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Format berat tidak valid", Toast.LENGTH_SHORT).show();
        }
    }
}