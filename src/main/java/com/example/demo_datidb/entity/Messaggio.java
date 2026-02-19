package com.example.demo_datidb.entity;

import jakarta.persistence.*;

@Entity
public class Messaggio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String testo;

    public Messaggio() {}

    public Messaggio(String testo) {
        this.testo = testo;
    }

    public Long getId() {
        return id;
    }

    public String getTesto() {
        return testo;
    }

    public void setTesto(String testo) {
        this.testo = testo;
    }
}