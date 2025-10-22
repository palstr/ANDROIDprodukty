package com.example.produktylistview;

public class Produkt {
    public String nazwa;
    public boolean czyDostepny;
    public double cena;

    public Produkt(String nazwa, double cena) {
        this.nazwa = nazwa;
        this.czyDostepny = true;
        this.cena = cena;
    }

    public String getNazwa() {
        return nazwa;
    }

    public boolean isCzyDostepny() {
        return czyDostepny;
    }

    public double getCena() {
        return cena;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    public void setCzyDostepny(boolean czyDostepny) {
        this.czyDostepny = czyDostepny;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    @Override
    public String toString() {
        return nazwa + " za " + cena + ",- ... " + (czyDostepny?"DOSTĘPNY" : "NIEDOSTĘPNY");
    }
}
