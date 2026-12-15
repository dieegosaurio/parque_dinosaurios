package com.example.parque.repository;

import com.example.parque.dao.RevisionDAO;
import com.example.parque.dao.RevisionDAOImpl;
import com.example.parque.model.RevisionMedica;

import java.sql.SQLException;
import java.util.List;

public class RevisionRepository {
    private RevisionDAO dao = new RevisionDAOImpl();

    public void insertar(RevisionMedica r) throws SQLException {
        dao.insertar(r);
    }

    public List<RevisionMedica> obtenerTodos() throws SQLException {
        return dao.obtenerTodos();
    }

    public void actualizarEstado(int id, boolean atendida) throws SQLException {
        dao.actualizarEstado(id, atendida);
    }

    public void eliminar(int id) throws SQLException {
        dao.eliminar(id);
    }
}
