package com.example.myuygulama;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class RandevuAdapter extends RecyclerView.Adapter<RandevuAdapter.ViewHolder> {
    private List<RandevuModel> randevular;

    public RandevuAdapter(List<RandevuModel> randevular) {
        this.randevular = randevular;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView hastane, bolum, doktor, tarih, not;

        public ViewHolder(View itemView) {
            super(itemView);
            hastane = itemView.findViewById(R.id.txtHastane);
            bolum = itemView.findViewById(R.id.txtBolum);
            doktor = itemView.findViewById(R.id.txtDoktor);
            tarih = itemView.findViewById(R.id.txtTarih);
            not = itemView.findViewById(R.id.txtNot);
        }
    }

    @NonNull
    @Override
    public RandevuAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.randevu_item, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull RandevuAdapter.ViewHolder holder, int position) {
        RandevuModel r = randevular.get(position);
        holder.hastane.setText("Hastane: " + r.hastane);
        holder.bolum.setText("Bölüm: " + r.bolum);
        holder.doktor.setText("Doktor: " + r.doktor);
        holder.tarih.setText("Tarih: " + r.tarih);
        holder.not.setText("Not: " + r.not);

        try {
            // Tarih formatı dd/MM/yyyy olmalı (senin verine göre)
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            Date randevuZamani = sdf.parse(r.tarih);
            if (randevuZamani != null && randevuZamani.before(new Date())) {
                holder.itemView.setBackgroundColor(Color.parseColor("#EEEEEE")); // Gri arka plan
            } else {
                holder.itemView.setBackgroundColor(Color.WHITE); // Normal arka plan
            }
        } catch (Exception e) {
            e.printStackTrace();
            holder.itemView.setBackgroundColor(Color.WHITE); // Hata varsa normal renk
        }
    }

    @Override
    public int getItemCount() {
        return randevular.size();
    }
}
