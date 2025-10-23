package com.example.myuygulama;

public class Ilac {
    private String ilacAdi;
    private String saat;
    private String siklik;
    private int depoAdet;
    private String tarih;
    private String ilacId; // Firebase key için

    // Boş constructor Firebase için zorunlu
    public Ilac() {
    }

    // Tüm alanlarla constructor (ilacId opsiyonel olabilir)
    public Ilac(String ilacAdi, String saat, String siklik, int depoAdet, String tarih, String ilacId) {
        this.ilacAdi = ilacAdi;
        this.saat = saat;
        this.siklik = siklik;
        this.depoAdet = depoAdet;
        this.tarih = tarih;
        this.ilacId = ilacId;
    }

    // ilacId olmadan constructor da olabilir
    public Ilac(String ilacAdi, String saat, String siklik, int depoAdet, String tarih) {
        this(ilacAdi, saat, siklik, depoAdet, tarih, null);
    }

    // Getter ve Setterlar
    public String getIlacAdi() {
        return ilacAdi;
    }

    public void setIlacAdi(String ilacAdi) {
        this.ilacAdi = ilacAdi;
    }

    public String getSaat() {
        return saat;
    }

    public void setSaat(String saat) {
        this.saat = saat;
    }

    public String getSiklik() {
        return siklik;
    }

    public void setSiklik(String siklik) {
        this.siklik = siklik;
    }

    public int getDepoAdet() {
        return depoAdet;
    }

    public void setDepoAdet(int depoAdet) {
        this.depoAdet = depoAdet;
    }

    public String getTarih() {
        return tarih;
    }

    public void setTarih(String tarih) {
        this.tarih = tarih;
    }

    public String getIlacId() {
        return ilacId;
    }

    public void setIlacId(String ilacId) {
        this.ilacId = ilacId;
    }
}