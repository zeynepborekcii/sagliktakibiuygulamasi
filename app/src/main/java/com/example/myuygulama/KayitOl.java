package com.example.myuygulama;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class KayitOl extends AppCompatActivity {

    private EditText editAd, editSoyad, editEposta, editSifre;
    private Button btnKaydet;

    private FirebaseAuth mAuth;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kayit_ol);

        // Firebase başlat
        mAuth = FirebaseAuth.getInstance();
        databaseReference = FirebaseDatabase.getInstance().getReference("Kullanicilar");

        // XML'deki view'leri bağla
        editAd = findViewById(R.id.editAd);
        editSoyad = findViewById(R.id.editSoyad);
        editEposta = findViewById(R.id.editEposta);
        editSifre = findViewById(R.id.editSifre);
        btnKaydet = findViewById(R.id.btnKaydet);

        // Tüm alanlar doluysa butonu aktif et
        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String ad = editAd.getText().toString().trim();
                String soyad = editSoyad.getText().toString().trim();
                String eposta = editEposta.getText().toString().trim();
                String sifre = editSifre.getText().toString().trim();

                btnKaydet.setEnabled(!ad.isEmpty() && !soyad.isEmpty() && !eposta.isEmpty() && !sifre.isEmpty());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        editAd.addTextChangedListener(textWatcher);
        editSoyad.addTextChangedListener(textWatcher);
        editEposta.addTextChangedListener(textWatcher);
        editSifre.addTextChangedListener(textWatcher);

        // Kayıt butonu tıklama işlemi
        btnKaydet.setOnClickListener(v -> {
            String ad = editAd.getText().toString().trim();
            String soyad = editSoyad.getText().toString().trim();
            String eposta = editEposta.getText().toString().trim();
            String sifre = editSifre.getText().toString().trim();

            mAuth.createUserWithEmailAndPassword(eposta, sifre)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            String uid = mAuth.getCurrentUser().getUid();

                            Map<String, String> kullanici = new HashMap<>();
                            kullanici.put("ad", ad);
                            kullanici.put("soyad", soyad);
                            kullanici.put("eposta", eposta);

                            databaseReference.child(uid).setValue(kullanici);

                            Toast.makeText(KayitOl.this, "Kayıt Başarılı!", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(KayitOl.this, MainActivity.class));
                            finish();
                        } else {
                            Toast.makeText( KayitOl.this, "Kayıt başarısız: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    });
        });
    }
}
