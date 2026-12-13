package com.example.parque.model;

import java.time.LocalDate;

public class Omnivoro extends Dinosaurio {
    public Omnivoro(int id, String name, String especie, double pesoKg, LocalDate fechaIngreso) {
        super(id, name, especie, pesoKg, fechaIngreso);
    }

    @Override
    public int getIdDieta() {
        return 1;
    }

    @Override
    public String getDieta() {
        return "Omnivoro";
    }

    @Override
    public double calcularRacionKg() {
        return getPesoKg() * 0.07;
    }
}
