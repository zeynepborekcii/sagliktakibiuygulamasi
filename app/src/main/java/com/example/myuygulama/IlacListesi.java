package com.example.myuygulama;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton; // Eklendi
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class IlacListesi extends AppCompatActivity {

    private RecyclerView recyclerView;
    private IlacAdapter adapter;
    private ArrayList<Ilac> ilacListesi;
    private FloatingActionButton fabIlacEkle; // FAB tanımı eklendi

    private FirebaseAuth mAuth;
    private DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ilac_listesi);

        mAuth = FirebaseAuth.getInstance();
        String uid = mAuth.getCurrentUser().getUid();
        dbRef = FirebaseDatabase.getInstance().getReference("users").child(uid).child("ilaclar");

        recyclerView = findViewById(R.id.recyclerViewIlaclar);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ilacListesi = new ArrayList<>();
        adapter = new IlacAdapter(ilacListesi, this);
        recyclerView.setAdapter(adapter);

        // FAB bağlantısı ve tıklama
        fabIlacEkle = findViewById(R.id.fabIlacEkle);
        fabIlacEkle.setOnClickListener(view -> {
            startActivity(new Intent(IlacListesi.this, IlacEkle.class));
        });

        verileriGetir();
    }

    private void verileriGetir() {
        dbRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                ilacListesi.clear();
                for (DataSnapshot ds : snapshot.getChildren()) {
                    Ilac ilac = ds.getValue(Ilac.class);
                    ilacListesi.add(ilac);
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(IlacListesi.this, "Veriler alınamadı!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
