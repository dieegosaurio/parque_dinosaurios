package com.example.parque.dao;

import com.example.parque.model.RevisionMedica;

import java.sql.SQLException;
import java.util.List;

public interface RevisionDAO {
    void insertar(RevisionMedica r) throws SQLException;
    List<RevisionMedica> obtenerTodos() throws SQLException;
    void actualizarEstado(int id, boolean atendida) throws SQLException;
    void eliminar( int id) throws SQLException;
}
