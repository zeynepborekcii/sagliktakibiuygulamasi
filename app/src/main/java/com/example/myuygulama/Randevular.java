package com.example.myuygulama;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.*;

import java.util.ArrayList;

public class Randevular extends AppCompatActivity {

    RecyclerView recyclerView;
    RandevuAdapter adapter;
    ArrayList<RandevuModel> randevuListesi;
    FloatingActionButton fabRandevuEkle;
    TextView textBosListe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_randevular);

        recyclerView = findViewById(R.id.randevuRecyclerView);
        fabRandevuEkle = findViewById(R.id.fabRandevuEkle);
        textBosListe = findViewById(R.id.textBosListe);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        randevuListesi = new ArrayList<>();
        adapter = new RandevuAdapter(randevuListesi);
        recyclerView.setAdapter(adapter);

        fabRandevuEkle.setOnClickListener(view -> {
            startActivity(new Intent(Randevular.this, RandevuEkle.class));
        });

        // Kullanıcı giriş yapmış mı kontrol et
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            String uid = user.getUid();
            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Randevular").child(uid);

            ref.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    randevuListesi.clear();
                    for (DataSnapshot data : snapshot.getChildren()) {
                        RandevuModel r = data.getValue(RandevuModel.class);
                        if (r != null) {
                            randevuListesi.add(r);
                        }
                    }

                    if (randevuListesi.isEmpty()) {
                        textBosListe.setVisibility(View.VISIBLE);
                        recyclerView.setVisibility(View.GONE);
                    } else {
                        textBosListe.setVisibility(View.GONE);
                        recyclerView.setVisibility(View.VISIBLE);
                    }

                    adapter.notifyDataSetChanged();
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    // Hata yönetimi
                }
            });
        }

    }
}
