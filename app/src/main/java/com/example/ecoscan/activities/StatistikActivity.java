package com.example.ecoscan.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.ecoscan.R;
import com.example.ecoscan.adapter.SampahAdapter;
import com.example.ecoscan.database.DBHelper;
import com.example.ecoscan.database.SampahModel;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.utils.ColorTemplate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class StatistikActivity extends AppCompatActivity {

    private TextView tvTotalSampah, tvRecycled, tvCo2;
    private BarChart barChart;
    private RecyclerView rvSampah;
    private SampahAdapter adapter;
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistik);

        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }

        dbHelper = new DBHelper(this);

        tvTotalSampah = findViewById(R.id.tv_total_sampah);
        tvRecycled = findViewById(R.id.tv_recycled);
        tvCo2 = findViewById(R.id.tv_co2);
        barChart = findViewById(R.id.barChart);
        rvSampah = findViewById(R.id.rv_sampah);

        if (rvSampah != null) {
            rvSampah.setLayoutManager(new LinearLayoutManager(this));
            rvSampah.setNestedScrollingEnabled(false);
        }

        setupChart();
        displayData();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void setupChart() {
        if (barChart == null) return;
        
        List<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0, 5f)); 
        entries.add(new BarEntry(1, 3f)); 
        entries.add(new BarEntry(2, 2f)); 
        entries.add(new BarEntry(3, 1f)); 

        BarDataSet dataSet = new BarDataSet(entries, "Sampah (kg)");
        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);
        
        BarData barData = new BarData(dataSet);
        barChart.setData(barData);
        barChart.getDescription().setEnabled(false);
        barChart.animateY(1000);
        barChart.invalidate();
    }

    private void displayData() {
        if (dbHelper == null) return;
        
        List<SampahModel> list = dbHelper.getAllSampah();
        
        // Setup Adapter
        if (rvSampah != null) {
            adapter = new SampahAdapter(list);
            rvSampah.setAdapter(adapter);
        }

        // Calculate Stats
        double total = 0;
        if (list != null) {
            for (SampahModel s : list) {
                total += s.getBerat();
            }
        }

        double recycled = total * 0.55; 
        double co2 = total * 0.4; 

        if (tvTotalSampah != null) tvTotalSampah.setText(String.format(Locale.getDefault(), "%.1f kg", total));
        if (tvRecycled != null) tvRecycled.setText(String.format(Locale.getDefault(), "%.1f kg", recycled));
        if (tvCo2 != null) tvCo2.setText(String.format(Locale.getDefault(), "%.1f kg", co2));
    }
}
