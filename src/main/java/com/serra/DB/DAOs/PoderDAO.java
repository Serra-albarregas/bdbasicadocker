package com.serra.DB.DAOs;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.serra.DB.Conexion;
import com.serra.beans.Poder;

public class PoderDAO {

    // SELECT POR ID
    public Poder obtenerPorId(int idPoder) {
        String sql = "SELECT * FROM poderes WHERE id_poder = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idPoder);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Poder(
                        rs.getInt("id_poder"),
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
    public List<Poder> listarTodos() {
        List<Poder> lista = new ArrayList<>();
        String sql = "SELECT * FROM poderes";

        try (Connection con = Conexion.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Poder(
                        rs.getInt("id_poder"),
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
    public boolean insertar(Poder poder) {
        String sql = "INSERT INTO poderes (nombre, descripcion) VALUES (?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, poder.getNombre());
            ps.setString(2, poder.getDescripcion());

            int filas = ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                poder.setIdPoder(rs.getInt(1));
            }

            return filas > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // UPDATE
    public boolean actualizar(Poder poder) {
        String sql = "UPDATE poderes SET nombre = ?, descripcion = ? WHERE id_poder = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, poder.getNombre());
            ps.setString(2, poder.getDescripcion());
            ps.setInt(3, poder.getIdPoder());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE
    public boolean eliminar(int idPoder) {
        String sql = "DELETE FROM poderes WHERE id_poder = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idPoder);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

