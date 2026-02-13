package com.example.ecoscan.activities;

import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.KeyEvent;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.ecoscan.R;
import com.journeyapps.barcodescanner.BarcodeCallback;
import com.journeyapps.barcodescanner.BarcodeResult;
import com.journeyapps.barcodescanner.CaptureManager;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;

import java.util.List;
import java.util.Locale;

public class ScanActivity extends AppCompatActivity implements TextToSpeech.OnInitListener {

    private CaptureManager capture;
    private DecoratedBarcodeView barcodeScannerView;
    private TextToSpeech tts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scan);

        // Initialize TTS
        tts = new TextToSpeech(this, this);

        ImageButton btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        barcodeScannerView = findViewById(R.id.zxing_barcode_scanner);

        if (barcodeScannerView != null) {
            capture = new CaptureManager(this, barcodeScannerView);
            capture.initializeFromIntent(getIntent(), savedInstanceState);
            
            // Tambahkan Callback untuk menangani hasil scan
            barcodeScannerView.decodeContinuous(new BarcodeCallback() {
                @Override
                public void barcodeResult(BarcodeResult result) {
                    if (result.getText() != null) {
                        // QR Code terbaca!
                        handleScanResult(result.getText());
                    }
                }

                @Override
                public void possibleResultPoints(List<com.google.zxing.ResultPoint> resultPoints) {}
            });
        }

        // Setup Category Click Listeners
        setupCategoryButton(R.id.btn_organic, "Organic");
        setupCategoryButton(R.id.btn_plastic, "Plastic");
        setupCategoryButton(R.id.btn_paper, "Paper");
        setupCategoryButton(R.id.btn_other, "Other");
    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            int result = tts.setLanguage(new Locale("id", "ID"));
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Toast.makeText(this, "Bahasa Indonesia tidak didukung TTS", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void speak(String text) {
        if (tts != null) {
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
        }
    }

    private void handleScanResult(String qrData) {
        // Beri tahu user kalau berhasil via Suara
        speak("Sampah berhasil dideteksi. " + qrData);
        
        Toast.makeText(this, "Berhasil Scan: " + qrData, Toast.LENGTH_SHORT).show();
        
        // Pindah ke InputActivity dengan membawa data QR
        Intent intent = new Intent(this, InputActivity.class);
        intent.putExtra("QR_DATA_EXTRA", qrData);
        startActivity(intent);
        finish(); 
    }

    private void setupCategoryButton(int viewId, String categoryName) {
        LinearLayout btn = findViewById(viewId);
        if (btn != null) {
            btn.setOnClickListener(v -> {
                speak("Kategori dipilih. " + categoryName);
                Intent intent = new Intent(this, InputActivity.class);
                intent.putExtra("CATEGORY_EXTRA", categoryName);
                startActivity(intent);
            });
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (capture != null) {
            capture.onResume();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (capture != null) {
            capture.onPause();
        }
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
        if (capture != null) {
            capture.onDestroy();
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        if (capture != null) {
            capture.onSaveInstanceState(outState);
        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        return (barcodeScannerView != null && barcodeScannerView.onKeyDown(keyCode, event)) || super.onKeyDown(keyCode, event);
    }
}