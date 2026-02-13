package com.example.ecoscan.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.ecoscan.R;
import com.example.ecoscan.adapter.SampahAdapter;
import com.example.ecoscan.database.DBHelper;
import com.example.ecoscan.database.SampahModel;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private RecyclerView rvHistory;
    private SampahAdapter adapter;
    private DBHelper dbHelper;
    private TextView tvEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        ImageButton btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        dbHelper = new DBHelper(this);
        rvHistory = findViewById(R.id.rv_history);
        tvEmpty = findViewById(R.id.tv_empty);

        rvHistory.setLayoutManager(new LinearLayoutManager(this));
        
        loadData();
    }

    private void loadData() {
        List<SampahModel> list = dbHelper.getAllSampah();
        if (list.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvHistory.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rvHistory.setVisibility(View.VISIBLE);
            adapter = new SampahAdapter(list);
            rvHistory.setAdapter(adapter);
        }
    }
}