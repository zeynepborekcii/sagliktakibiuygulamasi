package com.example.myuygulama;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class deneme extends AppCompatActivity {
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deneme);

        btn = findViewById(R.id.button);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FirebaseDatabase database = FirebaseDatabase.getInstance();
                DatabaseReference myRef = database.getReference("mesaj");

                // Her seferinde farklı veri gönder
                long timestamp = System.currentTimeMillis();
                String mesaj = "Firebase mesajı - " + timestamp;

                myRef.setValue(mesaj);

                // Logcat'te yazdır
                Log.d("FirebaseLog", "Veri gönderildi: " + mesaj);
            }
        });
    }
}