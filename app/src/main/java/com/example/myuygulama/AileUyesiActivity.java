package com.example.myuygulama;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AileUyesiActivity extends AppCompatActivity {

    EditText Ad, Soyad, Telefon, Eposta;
    Spinner Akrabalik_durumu;
    Button btnKaydet;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aile_uyesi);

        // XML'deki bileşenleri bağla
        Ad = findViewById(R.id.Ad);
        Soyad = findViewById(R.id.Soyad);
        Telefon = findViewById(R.id.Telefon);
        Eposta = findViewById(R.id.Eposta);
        Akrabalik_durumu = findViewById(R.id.Akrabalik_durumu);
        btnKaydet = findViewById(R.id.btnKaydet);

        // Spinner için örnek veri
        String[] akrabalikListesi = {"Anne", "Baba", "Kardeş", "Dede", "Babaanne", "Diğer"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, akrabalikListesi);
        Akrabalik_durumu.setAdapter(adapter);

        // Kaydet butonuna basılınca
        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ad = Ad.getText().toString().trim();
                String soyad = Soyad.getText().toString().trim();
                String telefon = Telefon.getText().toString().trim();
                String eposta = Eposta.getText().toString().trim();
                String akraba = Akrabalik_durumu.getSelectedItem().toString();

                // Örnek uyarı
                Toast.makeText(AileUyesiActivity.this, "Kayıt alındı: " + ad + " " + soyad + " (" + akraba + ")", Toast.LENGTH_SHORT).show();

                // Buraya Firebase'e ekleme veya başka işlemler yazabilirsin
            }
        });
    }
}
