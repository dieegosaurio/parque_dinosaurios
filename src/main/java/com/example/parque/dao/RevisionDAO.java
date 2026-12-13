package com.example.parque.dao;

import com.example.parque.model.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RevisionDAO {

    public void insertar(RevisionMedica r) {
        String sql = "INSERT INTO revision_medica (id_dinosaurio, motivo, fecha) VALUES (?,?,?)";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, r.getIdDinosaurio());
            stmt.setString(2, r.getMotivo());
            stmt.setDate(3, Date.valueOf(r.getFecha()));
            stmt.executeUpdate();
        }catch (SQLException e) {
            System.err.println("Error al insertar resvisión: " + e.getMessage());
        }
    }
    public List<RevisionMedica> obtenerTodos() {
        List<RevisionMedica> lista = new ArrayList<>();
        String sql = "SELECT r.id, r.id_dinosaurio, d.nombre, r.fecha_ingreso, r.motivo, r.atendida " +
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
                        rs.getDate("fecha_ingreso").toLocalDate(),
                        rs.getBoolean("atendida")));
            }
        }catch (SQLException e) {
            System.err.println("Error al listar revision: " + e.getMessage());
        }
        return lista;

    }
    public void actualizarEstado( int id, boolean atendida) {
        String sql = "UPDATE revision_medica SET atendida = ? WHERE id = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBoolean(1, atendida);
            stmt.setInt(2, id);
            stmt.executeUpdate();
        }catch (SQLException e){
            System.err.println("Error al actualizar revisión: " + e.getMessage());
        }
    }
    public void eliminar(int id) {
        String sql = "DELETE FROM revision_medica WHERE id = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }

}
