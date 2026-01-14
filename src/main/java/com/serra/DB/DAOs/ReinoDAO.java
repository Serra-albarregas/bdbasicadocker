package com.serra.DB.DAOs;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.serra.DB.Conexion;
import com.serra.beans.Reino;

public class ReinoDAO {

        // SELECT POR ID
    public Reino obtenerPorId(int idReino) {
        String sql = "SELECT * FROM reinos WHERE id_reino = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idReino);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Reino(
                        rs.getInt("id_reino"),
                        rs.getString("nombre"),
                        rs.getString("descripcion")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // LISTAR TODOS
    public List<Reino> listarTodos() {
        List<Reino> lista = new ArrayList<>();
        String sql = "SELECT * FROM reinos";

        try (Connection con = Conexion.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Reino(
                        rs.getInt("id_reino"),
                        rs.getString("nombre"),
                        rs.getString("descripcion")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // INSERT
    public boolean insertar(Reino reino) {
        String sql = "INSERT INTO reinos (nombre, descripcion) VALUES (?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, reino.getNombre());
            ps.setString(2, reino.getDescripcion());

            int filas = ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                reino.setIdReino(rs.getInt(1));
            }

            return filas > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // UPDATE
    public boolean actualizar(Reino reino) {
        String sql = "UPDATE reinos SET nombre = ?, descripcion = ? WHERE id_reino = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, reino.getNombre());
            ps.setString(2, reino.getDescripcion());
            ps.setInt(3, reino.getIdReino());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE
    public boolean eliminar(int idReino) {
        String sql = "DELETE FROM reinos WHERE id_reino = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idReino);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
