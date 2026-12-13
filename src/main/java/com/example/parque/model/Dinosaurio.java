package com.example.parque.model;

import java.time.LocalDate;

public abstract class Dinosaurio implements Alimentable {
    private int id;
    private String name;
    private String especie;
    private double pesoKg;
    private LocalDate fechaIngreso;
    private String estado = "Sano";

    public Dinosaurio(int id, String name, String especie, double pesoKg, LocalDate fechaIngreso) {
        this.id = id;
        this.name = name;
        this.especie = especie;
        this.pesoKg = pesoKg;
        this.fechaIngreso = fechaIngreso;
    }

    public abstract int getIdDieta();
    public abstract String getDieta();

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getRacionKg() {
        return Math.round(calcularRacionKg() * 100) / 100.0;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
    @Override
    public String toString() {
        return name + " (" + getDieta() + ")";
    }
}
