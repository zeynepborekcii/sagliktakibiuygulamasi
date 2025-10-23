package com.example.myuygulama;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Calendar;

public class RandevuEkle extends AppCompatActivity {

    EditText editTextHospital, editTextDepartment, editTextDoctor, editTextNotes;
    TextView textViewDate;
    Button buttonSave;
    String secilenTarih = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_randevu_ekle);

        editTextHospital = findViewById(R.id.editTextHospital);
        editTextDepartment = findViewById(R.id.editTextDepartment);
        editTextDoctor = findViewById(R.id.editTextDoctor);
        editTextNotes = findViewById(R.id.editTextNotes);
        textViewDate = findViewById(R.id.textViewDate);
        buttonSave = findViewById(R.id.buttonSave);

        // Tarih seçimi
        textViewDate.setOnClickListener(view -> {
            Calendar calendar = Calendar.getInstance();
            int yil = calendar.get(Calendar.YEAR);
            int ay = calendar.get(Calendar.MONTH);
            int gun = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dpd = new DatePickerDialog(RandevuEkle.this, (view1, year, month, dayOfMonth) -> {
                secilenTarih = dayOfMonth + "/" + (month + 1) + "/" + year;
                textViewDate.setText(secilenTarih);
            }, yil, ay, gun);
            dpd.show();
        });

        // Kaydetme
        buttonSave.setOnClickListener(v -> {
            String hastane = editTextHospital.getText().toString().trim();
            String bolum = editTextDepartment.getText().toString().trim();
            String doktor = editTextDoctor.getText().toString().trim();
            String not = editTextNotes.getText().toString().trim();

            if (hastane.isEmpty() || bolum.isEmpty() || doktor.isEmpty() || secilenTarih.isEmpty()) {
                Toast.makeText(this, "Lütfen tüm bilgileri giriniz.", Toast.LENGTH_SHORT).show();
                return;
            }

            FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
            if (user != null) {
                String uid = user.getUid();
                DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Randevular").child(uid);
                String randevuId = ref.push().getKey();

                // Sıra: bolum, doktor, hastane, not, tarih
                RandevuModel randevu = new RandevuModel(bolum, doktor, hastane, not, secilenTarih);

                if (randevuId != null) {
                    ref.child(randevuId).setValue(randevu)
                            .addOnSuccessListener(unused -> Toast.makeText(this, "Randevu kaydedildi!", Toast.LENGTH_SHORT).show())
                            .addOnFailureListener(e -> Toast.makeText(this, "Hata: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                }
            }
        });
    }
}
