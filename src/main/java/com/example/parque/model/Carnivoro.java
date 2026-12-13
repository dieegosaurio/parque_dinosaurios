package com.example.parque.model;

import java.time.LocalDate;

public class Carnivoro  extends Dinosaurio {
    public Carnivoro(int id, String name, String especie, double pesoKg, LocalDate fechaIngreso) {
        super(id, name, especie, pesoKg, fechaIngreso);
    }

    @Override
    public int getIdDieta() {
        return 1;
    }

    @Override
    public String getDieta() {
        return "Carnivoro";
    }

    @Override
    public double calcularRacionKg() {
        return getPesoKg() * 0.05;
    }
}
