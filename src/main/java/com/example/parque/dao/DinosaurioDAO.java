package com.example.parque.dao;

import com.example.parque.model.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DinosaurioDAO {

    public void insertar(Dinosaurio d) {
        String sql = "INSERT INTO dinosaurio (nombre, especie, peso_kg,fecha_ingreso, id_dieta) VALUES (?,?,?,?,?)";
        try (Connection conn = ConexionBD.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, d.getName());
            stmt.setString(2, d.getEspecie());
            stmt.setDouble(3, d.getPesoKg());
            stmt.setDate(4, Date.valueOf(d.getFechaIngreso()));
            stmt.setInt(5, d.getIdDieta());
            stmt.executeUpdate();
        }catch (SQLException e) {
            System.err.println("Error al insertar: " + e.getMessage());
        }
    }
    public List<Dinosaurio> obtenerTodos() {
        List<Dinosaurio> lista = new ArrayList<>();
        String sql = "SELECT d.*, " +
                "(SELECT COUNT(*) FROM revision_medica r " +
                "WHERE r.id_dinosaurio = d.id AND r.atendida = FALSE) AS pendiente " +
                "FROM dinosaurio d";

        try (Connection conn = ConexionBD.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("nombre");
                String especie = rs.getString("especie");
                double peso = rs.getDouble("peso_kg");
                LocalDate fecha = rs.getDate("fecha_ingreso").toLocalDate();
                int dieta = rs.getInt("id_dieta");
                int pendiente = rs.getInt("pendiente");


                Dinosaurio d;
                if (dieta == 1) d = new Carnivoro(id,name,especie,peso,fecha);
                else if (dieta == 2) d = new Herbivoro(id,name,especie,peso,fecha);
                else if (dieta == 3) d = new Omnivoro(id,name,especie,peso,fecha);
                else d = new Pescivoro(id,name,especie,peso,fecha);

                if (pendiente > 0) {
                    d.setEstado("Necesita revisión");
                }
                lista.add(d);
            }
        } catch (SQLException e){
            System.err.println("Error al listar: " + e.getMessage());
        }
        return lista;

    }

    public void actualizar(Dinosaurio d) {
        String sql = "UPDATE dinosaurio SET nombre = ?, especie = ?, peso_kg = ? WHERE id = ?";
        try (Connection conn = ConexionBD.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, d.getName());
            stmt.setString(2, d.getEspecie());
            stmt.setDouble(3, d.getPesoKg());
            stmt.setInt(4, d.getId());
            stmt.executeUpdate();
        }catch (SQLException e){
            System.err.println("Error al actualizar: " + e.getMessage());
        }
    }
    public void eliminar(int id) {
        String sql = "DELETE FROM dinosaurio WHERE id = ?";
        try (Connection conn = ConexionBD.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }
}
