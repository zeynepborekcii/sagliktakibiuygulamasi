package com.example.myuygulama;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnIlacEkle, btnAilem, btnRandevular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Butonları XML ile eşleştir
        btnIlacEkle = findViewById(R.id.btnIlacEkle);
        btnAilem = findViewById(R.id.btnAilem);
        btnRandevular = findViewById(R.id.btnRandevular);

        // "İlaç Ekle" butonuna tıklanınca ilacEkle aktivitesi açılsın
        btnIlacEkle.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, IlacListesi.class);
            startActivity(intent);
        });

        // "Ailem" butonuna tıklanınca AileUyesiModel aktivitesi açılsın
        btnAilem.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AileUyesiModel.class);
            startActivity(intent);
        });

        // "Randevular" butonuna tıklanınca randevular aktivitesi açılsın
        btnRandevular.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Randevular.class);
            startActivity(intent);
        });
    }
}
