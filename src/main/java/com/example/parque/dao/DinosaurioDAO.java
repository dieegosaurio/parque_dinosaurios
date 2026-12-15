package com.example.parque.dao;

import com.example.parque.model.Dinosaurio;
import java.sql.SQLException;
import java.util.List;

public interface DinosaurioDAO {
    void insertar(Dinosaurio d) throws SQLException;
    List<Dinosaurio> obtenerTodos() throws SQLException;
    void actualizar(Dinosaurio d) throws SQLException;
    void eliminar(int id) throws SQLException;
}
