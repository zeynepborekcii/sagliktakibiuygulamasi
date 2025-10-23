package com.example.myuygulama;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AileAdapter extends RecyclerView.Adapter<AileAdapter.AileViewHolder> {

    public interface AileClickListener {
        void onGirisYap(AileUyesiModel uye);
        void onCikisYap(String key, int position);  // Key ve pozisyon gönderilecek
    }

    private List<AileUyesiModel> aileList;
    private List<String> aileKeys;
    private AileClickListener listener;

    public AileAdapter(List<AileUyesiModel> aileList, List<String> aileKeys, AileClickListener listener) {
        this.aileList = aileList;
        this.aileKeys = aileKeys;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AileViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.aile_uyesi_item, parent, false);
        return new AileViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AileViewHolder holder, int position) {
        AileUyesiModel uye = aileList.get(position);
        String key = aileKeys.get(position);

        holder.tvAdSoyad.setText(uye.getAd() + " " + uye.getSoyad());
        holder.tvTelefon.setText(uye.getTelefon());
        holder.tvEposta.setText(uye.getEposta());
        holder.tvIliski.setText(uye.getIliski());

        holder.itemView.setOnClickListener(v -> listener.onGirisYap(uye));
        holder.btnLogout.setOnClickListener(v -> listener.onCikisYap(key, position));
    }

    @Override
    public int getItemCount() {
        return aileList.size();
    }

    static class AileViewHolder extends RecyclerView.ViewHolder {
        TextView tvAdSoyad, tvTelefon, tvEposta, tvIliski;
        ImageButton btnLogout;

        public AileViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAdSoyad = itemView.findViewById(R.id.tvAdSoyad);
            tvTelefon = itemView.findViewById(R.id.tvTelefon);
            tvEposta = itemView.findViewById(R.id.tvEposta);
            tvIliski = itemView.findViewById(R.id.tvIliski);
            btnLogout = itemView.findViewById(R.id.btnLogout);
        }
    }
}
