package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity 
public class StatusInfra {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    private String sistema;
    private long livreGB;
    private String nivelAlerta;

    public StatusInfra() {}

    public StatusInfra(String sistema, long livreGB, String nivelAlerta) {
        this.sistema = sistema;
        this.livreGB = livreGB;
        this.nivelAlerta = nivelAlerta;
    }

    public Long getId() { return id; }
    public String getSistema() { return sistema; }
    public long getLivreGB() { return livreGB; }
    public String getNivelAlerta() { return nivelAlerta; }
}