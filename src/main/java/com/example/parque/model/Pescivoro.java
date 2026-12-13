package com.example.parque.model;

import java.time.LocalDate;

public class Pescivoro extends Dinosaurio {
    public Pescivoro(int id, String name, String especie, double pesoKg, LocalDate fechaIngreso) {
        super(id, name, especie, pesoKg, fechaIngreso);
    }

    @Override
    public int getIdDieta() {
        return 4;
    }

    @Override
    public String getDieta() {
        return "Pescivoro";
    }

    @Override
    public double calcularRacionKg() {
        return getPesoKg() * 0.04;
    }
}
