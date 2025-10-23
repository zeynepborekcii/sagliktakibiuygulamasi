package com.example.myuygulama;

public class RandevuModel {
    public String bolum;
    public String doktor;
    public String hastane;
    public String not;
    public String tarih;

    // Boş constructor (Firebase için zorunlu)
    public RandevuModel() {}

    // Parametreli constructor
    public RandevuModel(String bolum, String doktor, String hastane, String not, String tarih) {
        this.bolum = bolum;
        this.doktor = doktor;
        this.hastane = hastane;
        this.not = not;
        this.tarih = tarih;
    }

    @Override
    public String toString() {
        return "RandevuModel{" +
                "bolum='" + bolum + '\'' +
                ", doktor='" + doktor + '\'' +
                ", hastane='" + hastane + '\'' +
                ", not='" + not + '\'' +
                ", tarih='" + tarih + '\'' +
                '}';
    }
}
