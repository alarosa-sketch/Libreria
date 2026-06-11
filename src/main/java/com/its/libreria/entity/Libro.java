package com.its.libreria.entity;

public class Libro {

    private int id;
    private String titolo;
    private String autore;
    private String codice;

    public Libro() {
    }

    public Libro(int id, String titolo, String autore, String codice) {
        this.id = id;
        this.titolo = titolo;
        this.autore = autore;
        this.codice = codice;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    public String getCodice() {
        return codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }
}
