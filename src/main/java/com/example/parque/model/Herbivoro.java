package com.example.parque.model;

import java.time.LocalDate;

public class Herbivoro extends Dinosaurio {
    public Herbivoro(int id, String name, String especie, double pesoKg, LocalDate fechaIngreso) {
        super(id, name, especie, pesoKg, fechaIngreso);
    }

    @Override
    public int getIdDieta() {
        return 2;
    }

    @Override
    public String getDieta() {
        return "Herbivoro";
    }

    @Override
    public double calcularRacionKg() {
        return getPesoKg() * 0.10;
    }
}
