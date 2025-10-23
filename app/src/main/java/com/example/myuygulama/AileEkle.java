package com.example.myuygulama;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class AileEkle extends AppCompatActivity {

    EditText editAd, editSoyad, editTelefon, editEposta;
    Spinner spinnerIliski;
    Button btnKaydet;

    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_aile_ekle);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🧩 XML'deki input alanlarını Java ile eşleştiriyoruz
        editAd = findViewById(R.id.Ad);
        editSoyad = findViewById(R.id.Soyad);
        editTelefon = findViewById(R.id.Telefon);
        editEposta = findViewById(R.id.Eposta);
        spinnerIliski = findViewById(R.id.Akrabalik_durumu);
        btnKaydet = findViewById(R.id.btnKaydet);

        // 🔁 Spinner verilerini yükle
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.iliski_tipleri,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerIliski.setAdapter(adapter);

        // 🔗 Firebase referansı (kullanıcıya özel)
        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        databaseReference = FirebaseDatabase.getInstance()
                .getReference("users")
                .child(userId)
                .child("aileUyeleri");

        // 🧷 Kaydet butonuna tıklama
        btnKaydet.setOnClickListener(v -> {
            String ad = editAd.getText().toString().trim();
            String soyad = editSoyad.getText().toString().trim();
            String telefon = editTelefon.getText().toString().trim();
            String eposta = editEposta.getText().toString().trim();
            String iliski = spinnerIliski.getSelectedItem().toString();

            if (ad.isEmpty() || soyad.isEmpty() || telefon.isEmpty() || eposta.isEmpty()) {
                Toast.makeText(this, "Lütfen tüm alanları doldurun!", Toast.LENGTH_SHORT).show();
                return;
            }

            // 🧱 Yeni bir aile üyesi nesnesi oluştur
            AileUyesiModel  yeniUye = new AileUyesiModel (ad, soyad, telefon, eposta, iliski);

            // 🔐 Firebase'e veri ekle
            databaseReference.push().setValue(yeniUye)
                    .addOnSuccessListener(aVoid -> Toast.makeText(this, "Kayıt eklendi!", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e -> Toast.makeText(this, "Hata: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });
    }
}
