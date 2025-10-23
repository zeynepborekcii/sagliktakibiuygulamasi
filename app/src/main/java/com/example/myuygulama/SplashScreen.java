package com.example.myuygulama;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.FirebaseApp;

public class SplashScreen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 🔧 Firebase'i başlat (çökme ihtimalini önlemek için)
        FirebaseApp.initializeApp(this);

        setContentView(R.layout.activity_splash_screen);

        new Handler().postDelayed(() -> {
            Intent intent = new Intent(SplashScreen.this, Login.class);
            startActivity(intent);
            finish(); // splash ekranı geri gelmesin
        }, 3000); // 3 saniye sonra login ekranına geç
    }
}
