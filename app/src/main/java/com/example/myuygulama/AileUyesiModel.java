//Bu model sınıfı sayesinde her kullanıcıyı düzenli olarak nesne şeklinde saklayabiliriz.

package com.example.myuygulama;

public class AileUyesiModel {
    public String ad;
    public String soyad;
    public String telefon;
    public String eposta;
    public String iliski;

    // Boş constructor (Firebase için gerekli)
    public AileUyesiModel() {
    }

    // Parametreli constructor (kayıt eklerken kullanılır)
    public AileUyesiModel(String ad, String soyad, String telefon, String eposta, String iliski) {
        this.ad = ad;
        this.soyad = soyad;
        this.telefon = telefon;
        this.eposta = eposta;
        this.iliski = iliski;
    }

    // Getter - Setter (İsteğe bağlı, Firebase zorunlu kılmaz ama iyi pratiktir)
    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getEposta() {
        return eposta;
    }

    public void setEposta(String eposta) {
        this.eposta = eposta;
    }

    public String getIliski() {
        return iliski;
    }

    public void setIliski(String iliski) {
        this.iliski = iliski;
    }
}