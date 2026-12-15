package com.example.parque.dao;

import com.example.parque.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RevisionDAOImpl implements RevisionDAO {

    @Override
    public void insertar(RevisionMedica r)throws SQLException  {
        String sql = "INSERT INTO revision_medica (id_dinosaurio, motivo, fecha) VALUES (?,?,?)";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, r.getIdDinosaurio());
            stmt.setString(2, r.getMotivo());
            stmt.setDate(3, Date.valueOf(r.getFecha()));
            stmt.executeUpdate();
        }
    }
    @Override
    public List<RevisionMedica> obtenerTodos() throws SQLException {
        List<RevisionMedica> lista = new ArrayList<>();
        String sql = "SELECT r.id, r.id_dinosaurio, d.nombre, r.fecha, r.motivo, r.atendida " +
                " FROM revision_medica r JOIN dinosaurio d ON r.id_dinosaurio = d.id";
        try (Connection conn = ConexionBD.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
            while (rs.next()){
                lista.add(new RevisionMedica(
                        rs.getInt("id"),
                        rs.getInt("id_dinosaurio"),
                        rs.getString("nombre"),
                        rs.getString("motivo"),
                        rs.getDate("fecha").toLocalDate(),
                        rs.getBoolean("atendida")));
            }
        }
        return lista;

    }
    @Override
    public void actualizarEstado( int id, boolean atendida) throws SQLException {
        String sql = "UPDATE revision_medica SET atendida = ? WHERE id = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBoolean(1, atendida);
            stmt.setInt(2, id);
            stmt.executeUpdate();
        }
    }
    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM revision_medica WHERE id = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
