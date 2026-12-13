package com.example.parque.model;

import java.time.LocalDate;

public class RevisionMedica {
    private int id;
    private int idDinosaurio;
    private String nombreDinosaurio;
    private String motivo;
    private LocalDate fecha;
    private boolean atendida;

    public RevisionMedica(String nombreDinosaurio, String motivo, LocalDate fecha) {
        this.nombreDinosaurio = nombreDinosaurio;
        this.motivo = motivo;
        this.fecha = fecha;
    }

    public RevisionMedica(int id, int idDinosaurio, String nombreDinosaurio, String motivo, LocalDate fecha, boolean atendida) {
        this.id = id;
        this.idDinosaurio = idDinosaurio;
        this.nombreDinosaurio = nombreDinosaurio;
        this.motivo = motivo;
        this.fecha = fecha;
        this.atendida = atendida;
    }

    public int getId() {
        return id;
    }

    public int getIdDinosaurio() {
        return idDinosaurio;
    }

    public String getNombreDinosaurio() {
        return nombreDinosaurio;
    }

    public String getMotivo() {
        return motivo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public boolean isAtendida() {
        return atendida;
    }

    public String getEstado() {
        if (atendida) {
            return "Atendida";
        }
        return "Pendiente";
    }
}
