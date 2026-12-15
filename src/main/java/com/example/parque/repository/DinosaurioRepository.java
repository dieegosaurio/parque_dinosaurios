package com.example.parque.repository;

import com.example.parque.dao.DinosaurioDAO;
import com.example.parque.dao.DinosaurioDAOImpl;
import com.example.parque.model.Dinosaurio;

import java.sql.SQLException;
import java.util.List;

public class DinosaurioRepository {
    private DinosaurioDAO dao = new DinosaurioDAOImpl();

    public void guardar(Dinosaurio d) throws SQLException {
        dao.insertar(d);
    }

    public List<Dinosaurio> obtenerTodos() throws SQLException {
        return dao.obtenerTodos();
    }

    public void actualizar(Dinosaurio d) throws SQLException {
        dao.actualizar(d);
    }

    public void eliminar(int id) throws SQLException {
        dao.eliminar(id);
    }
}
