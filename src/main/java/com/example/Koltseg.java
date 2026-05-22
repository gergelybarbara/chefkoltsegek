package com.example;

import java.time.LocalDate;

public class Koltseg {
    private int id;
    private String chefname;
    private LocalDate datum;
    private String kategoria;
    private int osszeg;
    private String megjegyzes;

    public Koltseg() {
    }

    public Koltseg(int id, String chefname, LocalDate datum, String kategoria, int osszeg, String megjegyzes) {
        this.id = id;
        this.chefname = chefname;
        this.datum = datum;
        this.kategoria = kategoria;
        this.osszeg = osszeg;
        this.megjegyzes = megjegyzes;
    }

    public int getId() {
        return id;
    }

    public String getChefname() {
        return chefname;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public String getKategoria() {
        return kategoria;
    }

    public int getOsszeg() {
        return osszeg;
    }

    public String getMegjegyzes() {
        return megjegyzes;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setChefname(String chefname) {
        this.chefname = chefname;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public void setKategoria(String kategoria) {
        this.kategoria = kategoria;
    }

    public void setOsszeg(int osszeg) {
        this.osszeg = osszeg;
    }

    public void setMegjegyzes(String megjegyzes) {
        this.megjegyzes = megjegyzes;
    }
}