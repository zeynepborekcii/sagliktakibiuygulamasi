package com.example.myuygulama;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;

public class Login extends AppCompatActivity {

    private TextInputEditText editEmail, editPassword;
    private CheckBox checkBoxRemember;
    private Button btnLogin, btnGoToRegister;

    private FirebaseAuth mAuth;
    private SharedPreferences sharedPreferences;

    private static final String PREF_NAME = "MyPrefs";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_REMEMBER = "remember";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mAuth = FirebaseAuth.getInstance();
        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        // 🟢 Güncel XML ID’lerine uygun eşlemeler
        editEmail = findViewById(R.id.edit_email);
        editPassword = findViewById(R.id.edit_password);
        checkBoxRemember = findViewById(R.id.checkbox_remember);
        btnLogin = findViewById(R.id.button_login);
        btnGoToRegister = findViewById(R.id.button_register);

        // 🟢 SharedPreferences'den verileri yükle
        String savedEmail = sharedPreferences.getString(KEY_EMAIL, "");
        String savedPassword = sharedPreferences.getString(KEY_PASSWORD, "");
        boolean remember = sharedPreferences.getBoolean(KEY_REMEMBER, false);

        editEmail.setText(savedEmail);
        editPassword.setText(savedPassword);
        checkBoxRemember.setChecked(remember);

        // 🟢 Giriş butonuna tıklama
        btnLogin.setOnClickListener(v -> {
            String email = editEmail.getText().toString().trim();
            String password = editPassword.getText().toString().trim();

            mAuth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            if (checkBoxRemember.isChecked()) {
                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                editor.putString(KEY_EMAIL, email);
                                editor.putString(KEY_PASSWORD, password);
                                editor.putBoolean(KEY_REMEMBER, true);
                                editor.apply();
                            } else {
                                sharedPreferences.edit().clear().apply();
                            }

                            Toast.makeText(Login.this, "Giriş başarılı!", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(Login.this, MainActivity.class));
                            finish();
                        } else {
                            Toast.makeText(Login.this, "Giriş başarısız: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    });
        });

        // 🟢 Üye ol butonu
        btnGoToRegister.setOnClickListener(v -> {
            startActivity(new Intent(Login.this, KayitOl.class));
        });
    }
}
