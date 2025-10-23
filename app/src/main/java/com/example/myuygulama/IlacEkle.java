package com.example.myuygulama;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Calendar;
import java.util.Locale;

public class IlacEkle extends AppCompatActivity {

    private TextInputEditText editIlacAdi, editSaat, editSiklik, editDepoAdet, editTarih;
    private Button btnKaydetIlac;
    private final String[] siklikSecenekleri = {"Günde 1", "Günde 2", "Haftada 1", "Haftada 2"};

    private FirebaseAuth mAuth;
    private DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ilac_ekle);

        // Firebase
        mAuth = FirebaseAuth.getInstance();
        String uid = mAuth.getCurrentUser().getUid();
        dbRef = FirebaseDatabase.getInstance().getReference("users").child(uid).child("ilaclar");

        // XML bileşenleri bağlama
        editIlacAdi = findViewById(R.id.editIlacAdi);
        editSaat = findViewById(R.id.editSaat);
        editSiklik = findViewById(R.id.editSiklik);
        editDepoAdet = findViewById(R.id.editDepoAdet);
        editTarih = findViewById(R.id.editTarih);
        btnKaydetIlac = findViewById(R.id.btnKaydetIlac);

        editSaat.setOnClickListener(v -> saatSec());

        editTarih.setOnClickListener(v -> tarihSec());

        editSiklik.setOnClickListener(v -> {
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
            builder.setTitle("Sıklık Seç");
            builder.setItems(siklikSecenekleri, (dialog, which) -> {
                editSiklik.setText(siklikSecenekleri[which]);
            });
            builder.show();
        });

        btnKaydetIlac.setOnClickListener(v -> kaydetIlac());
    }

    private void saatSec() {
        final Calendar takvim = Calendar.getInstance();
        int saat = takvim.get(Calendar.HOUR_OF_DAY);
        int dakika = takvim.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (TimePicker view, int selectedHour, int selectedMinute) -> {
                    String zaman = String.format(Locale.getDefault(), "%02d:%02d", selectedHour, selectedMinute);
                    editSaat.setText(zaman);
                }, saat, dakika, true);
        timePickerDialog.show();
    }

    private void tarihSec() {
        final Calendar takvim = Calendar.getInstance();
        int yil = takvim.get(Calendar.YEAR);
        int ay = takvim.get(Calendar.MONTH);
        int gun = takvim.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (DatePicker view, int selectedYear, int selectedMonth, int selectedDay) -> {
                    String tarih = String.format(Locale.getDefault(), "%02d/%02d/%04d", selectedDay, selectedMonth + 1, selectedYear);
                    editTarih.setText(tarih);
                }, yil, ay, gun);
        datePickerDialog.show();
    }

    private void kaydetIlac() {
        String ilacAdi = getTextFromField(editIlacAdi);
        String saat = getTextFromField(editSaat);
        String siklik = getTextFromField(editSiklik);
        String depoAdetStr = getTextFromField(editDepoAdet);
        String tarih = getTextFromField(editTarih);

        if (TextUtils.isEmpty(ilacAdi)) {
            editIlacAdi.setError("İlaç adı boş olamaz");
            editIlacAdi.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(saat)) {
            editSaat.setError("Saat seçiniz");
            editSaat.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(siklik)) {
            editSiklik.setError("Sıklık seçiniz");
            editSiklik.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(depoAdetStr)) {
            editDepoAdet.setError("İlaç adedi giriniz");
            editDepoAdet.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(tarih)) {
            editTarih.setError("Tarih seçiniz");
            editTarih.requestFocus();
            return;
        }

        int depoAdet;
        try {
            depoAdet = Integer.parseInt(depoAdetStr);
        } catch (NumberFormatException e) {
            editDepoAdet.setError("Geçerli bir sayı giriniz");
            editDepoAdet.requestFocus();
            return;
        }

        // Firebase'e kaydet
        String key = dbRef.push().getKey();
        Ilac ilac = new Ilac(ilacAdi, saat, siklik, depoAdet, tarih);
        ilac.setIlacId(key);

        dbRef.child(key).setValue(ilac).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                Toast.makeText(IlacEkle.this, "İlaç başarıyla kaydedildi!", Toast.LENGTH_SHORT).show();
                temizleForm();
            } else {
                Toast.makeText(IlacEkle.this, "Kaydetme sırasında hata oluştu!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void temizleForm() {
        editIlacAdi.setText("");
        editSaat.setText("");
        editSiklik.setText("");
        editDepoAdet.setText("");
        editTarih.setText("");
    }

    private String getTextFromField(TextInputEditText field) {
        return field.getText() != null ? field.getText().toString().trim() : "";
    }
}
