package com.example.myuygulama;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class IlacAdapter extends RecyclerView.Adapter<IlacAdapter.IlacViewHolder> {

    private ArrayList<Ilac> ilaclar;
    private Context context;

    public IlacAdapter(ArrayList<Ilac> ilaclar, Context context) {
        this.ilaclar = ilaclar;
        this.context = context;
    }

    @NonNull
    @Override
    public IlacViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_ilac, parent, false);
        return new IlacViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull IlacViewHolder holder, int position) {
        Ilac ilac = ilaclar.get(position);

        holder.tvIlacAdi.setText(ilac.getIlacAdi());
        holder.tvSaat.setText(ilac.getSaat());
        holder.tvSiklik.setText(ilac.getSiklik());
        holder.tvDepoAdet.setText(String.valueOf(ilac.getDepoAdet()));
        holder.tvTarih.setText(ilac.getTarih());

        holder.btnKullanildi.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            Ilac selectedIlac = ilaclar.get(pos);
            int depoAdet = selectedIlac.getDepoAdet();

            if (depoAdet > 0) {
                int yeniAdet = depoAdet - 1;
                selectedIlac.setDepoAdet(yeniAdet);

                DatabaseReference dbRef = FirebaseDatabase.getInstance()
                        .getReference("users")
                        .child(FirebaseAuth.getInstance().getCurrentUser().getUid())
                        .child("ilaclar")
                        .child(selectedIlac.getIlacId());

                dbRef.child("depoAdet").setValue(yeniAdet).addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        if (yeniAdet == 0) {
                            ilaclar.remove(pos);
                            notifyItemRemoved(pos);
                            notifyItemRangeChanged(pos, ilaclar.size());

                            dbRef.removeValue();
                            Toast.makeText(context, "İlaç tükendi ve kaldırıldı.", Toast.LENGTH_SHORT).show();
                        } else {
                            notifyItemChanged(pos);
                            Toast.makeText(context, "İlaç sayısı güncellendi.", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(context, "Güncelleme başarısız oldu.", Toast.LENGTH_SHORT).show();
                    }
                });
            } else {
                Toast.makeText(context, "İlaç kalmadı!", Toast.LENGTH_SHORT).show();
            }
        });


    }

    @Override
    public int getItemCount() {
        return ilaclar.size();
    }

    static class IlacViewHolder extends RecyclerView.ViewHolder {

        TextView tvIlacAdi, tvSaat, tvSiklik, tvDepoAdet, tvTarih;
        Button btnKullanildi;

        public IlacViewHolder(@NonNull View itemView) {
            super(itemView);
            tvIlacAdi = itemView.findViewById(R.id.tvIlacAdi);
            tvSaat = itemView.findViewById(R.id.tvSaat);
            tvSiklik = itemView.findViewById(R.id.tvSiklik);
            tvDepoAdet = itemView.findViewById(R.id.tvDepoAdet);
            tvTarih = itemView.findViewById(R.id.tvTarih);
            btnKullanildi = itemView.findViewById(R.id.btnKullanildi);
        }
    }
}
