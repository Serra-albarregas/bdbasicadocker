package com.serra.DB.DAOs;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.serra.DB.Conexion;
import com.serra.beans.Juego;

public class JuegoDAO {

    // SELECT POR ID
    public Juego obtenerPorId(int idJuego) {
        String sql = "SELECT * FROM juegos WHERE id_juego = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idJuego);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Juego(
                        rs.getInt("id_juego"),
                        rs.getString("titulo"),
                        rs.getInt("anio_lanzamiento"),
                        rs.getString("consola")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // LISTAR TODOS
    public List<Juego> listarTodos() {
        List<Juego> lista = new ArrayList<>();
        String sql = "SELECT * FROM juegos";

        try (Connection con = Conexion.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Juego(
                        rs.getInt("id_juego"),
                        rs.getString("titulo"),
                        rs.getInt("anio_lanzamiento"),
                        rs.getString("consola")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // INSERT
    public boolean insertar(Juego juego) {
        String sql = "INSERT INTO juegos (titulo, anio_lanzamiento, consola) VALUES (?, ?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, juego.getTitulo());
            ps.setInt(2, juego.getAnioLanzamiento());
            ps.setString(3, juego.getConsola());

            int filas = ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                juego.setIdJuego(rs.getInt(1));
            }

            return filas > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // UPDATE
    public boolean actualizar(Juego juego) {
        String sql = "UPDATE juegos SET titulo = ?, anio_lanzamiento = ?, consola = ? WHERE id_juego = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, juego.getTitulo());
            ps.setInt(2, juego.getAnioLanzamiento());
            ps.setString(3, juego.getConsola());
            ps.setInt(4, juego.getIdJuego());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE
    public boolean eliminar(int idJuego) {
        String sql = "DELETE FROM juegos WHERE id_juego = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idJuego);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}