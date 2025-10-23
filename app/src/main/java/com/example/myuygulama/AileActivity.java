package com.example.myuygulama;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;

import java.util.ArrayList;
import java.util.List;

public class AileActivity extends AppCompatActivity {

    private FloatingActionButton fabAileEkle;
    private RecyclerView recyclerView;
    private AileAdapter adapter;
    private List<AileUyesiModel> aileList;
    private List<String> aileKeys;

    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aile);
        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            finish();  // AileActivity kapanır, önceki ekrana döner
        });

        mAuth = FirebaseAuth.getInstance();

        fabAileEkle = findViewById(R.id.fabAileEkle);
        recyclerView = findViewById(R.id.aileRecyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        aileList = new ArrayList<>();
        aileKeys = new ArrayList<>();

        adapter = new AileAdapter(aileList, aileKeys, new AileAdapter.AileClickListener() {
            @Override
            public void onGirisYap(AileUyesiModel uye) {
                // Seçilen aile üyesi ile giriş yap
                girisYap(uye.getEposta(), uye.getSifre());
            }

            @Override
            public void onCikisYap(String key, int position) {
                // Silme işlemi
                String userId = mAuth.getCurrentUser().getUid();
                DatabaseReference ref = FirebaseDatabase.getInstance()
                        .getReference("users")
                        .child(userId)
                        .child("aileUyeleri")
                        .child(key);

                ref.removeValue()
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(AileActivity.this, "Aile üyesi silindi", Toast.LENGTH_SHORT).show();

                            // Listeden kaldır ve adapteri güncelle
                            aileKeys.remove(position);
                            aileList.remove(position);
                            adapter.notifyItemRemoved(position);
                        })
                        .addOnFailureListener(e -> Toast.makeText(AileActivity.this, "Silme işlemi başarısız: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });

        recyclerView.setAdapter(adapter);

        fabAileEkle.setOnClickListener(v -> {
            startActivity(new Intent(AileActivity.this, AileEkle.class));
        });

        loadAileUyeleri();
    }

    private void loadAileUyeleri() {
        String userId = mAuth.getCurrentUser().getUid();
        DatabaseReference dbRef = FirebaseDatabase.getInstance()
                .getReference("users")
                .child(userId)
                .child("aileUyeleri");

        dbRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                aileList.clear();
                aileKeys.clear();

                for (DataSnapshot ds : snapshot.getChildren()) {
                    AileUyesiModel uye = ds.getValue(AileUyesiModel.class);
                    if (uye != null) {
                        aileList.add(uye);
                        aileKeys.add(ds.getKey());
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(AileActivity.this, "Veri alınamadı: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void girisYap(String email, String sifre) {
        mAuth.signInWithEmailAndPassword(email, sifre)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(AileActivity.this, "Giriş başarılı: " + email, Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(AileActivity.this, MainActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        finish();

                    } else {
                        Toast.makeText(AileActivity.this, "Giriş başarısız: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }
}
