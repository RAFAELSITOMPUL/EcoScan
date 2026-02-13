package com.example.ecoscan.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.ecoscan.R;
import com.example.ecoscan.database.SampahModel;
import java.util.List;
import java.util.Locale;

public class SampahAdapter extends RecyclerView.Adapter<SampahAdapter.ViewHolder> {

    private List<SampahModel> sampahList;

    public SampahAdapter(List<SampahModel> sampahList) {
        this.sampahList = sampahList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sampah, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SampahModel sampah = sampahList.get(position);
        
        if (sampah != null) {
            holder.tvJenis.setText(sampah.getJenis() != null ? sampah.getJenis() : "Tanpa Jenis");
            holder.tvKategori.setText(String.format("Kategori: %s", sampah.getKategori() != null ? sampah.getKategori() : "-"));
            holder.tvBerat.setText(String.format(Locale.getDefault(), "%.1f kg", sampah.getBerat()));
            holder.tvTanggal.setText(sampah.getTanggal() != null ? sampah.getTanggal() : "-");
        }
    }

    @Override
    public int getItemCount() {
        return sampahList != null ? sampahList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJenis, tvKategori, tvBerat, tvTanggal;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvJenis = itemView.findViewById(R.id.tv_item_jenis);
            tvKategori = itemView.findViewById(R.id.tv_item_kategori);
            tvBerat = itemView.findViewById(R.id.tv_item_berat);
            tvTanggal = itemView.findViewById(R.id.tv_item_tanggal);
        }
    }
}