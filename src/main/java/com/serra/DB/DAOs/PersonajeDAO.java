package com.serra.DB.DAOs;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.serra.DB.Conexion;
import com.serra.beans.Personaje;
import com.serra.beans.Poder;
import com.serra.beans.Reino;

public class PersonajeDAO {

    /* =====================================
       SELECT POR ID
       ===================================== */
    public Personaje obtenerPorId(int id) {

        String sql = """
            SELECT p.id_personaje, p.nombre, p.especie, p.rol,
                   r.id_reino, r.nombre AS reino_nombre, r.descripcion,
                   po.id_poder, po.nombre AS poder_nombre, po.descripcion AS poder_desc
            FROM personajes p
            JOIN reinos r ON p.id_reino = r.id_reino
            LEFT JOIN personaje_poder pp ON p.id_personaje = pp.id_personaje
            LEFT JOIN poderes po ON pp.id_poder = po.id_poder
            WHERE p.id_personaje = ?
        """;

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            Personaje personaje = null;
            ArrayList<Poder> poderes = new ArrayList<>();

            while (rs.next()) {

                if (personaje == null) {
                    Reino reino = new Reino(
                            rs.getInt("id_reino"),
                            rs.getString("reino_nombre"),
                            rs.getString("descripcion")
                    );

                    personaje = new Personaje(
                            rs.getInt("id_personaje"),
                            rs.getString("nombre"),
                            rs.getString("especie"),
                            rs.getString("rol"),
                            reino,
                            poderes
                    );
                }

                if (rs.getInt("id_poder") != 0) {
                    poderes.add(new Poder(
                            rs.getInt("id_poder"),
                            rs.getString("poder_nombre"),
                            rs.getString("poder_desc")
                    ));
                }
            }
            return personaje;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* =====================================
       SELECT ALL
       ===================================== */
    public List<Personaje> listarTodos() {

        String sql = """
            SELECT p.id_personaje, p.nombre, p.especie, p.rol,
                   r.id_reino, r.nombre AS reino_nombre, r.descripcion,
                   po.id_poder, po.nombre AS poder_nombre, po.descripcion AS poder_desc
            FROM personajes p
            JOIN reinos r ON p.id_reino = r.id_reino
            LEFT JOIN personaje_poder pp ON p.id_personaje = pp.id_personaje
            LEFT JOIN poderes po ON pp.id_poder = po.id_poder
            ORDER BY p.id_personaje
        """;

        Map<Integer, Personaje> mapa = new HashMap<>();

        try (Connection con = Conexion.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                int idPersonaje = rs.getInt("id_personaje");

                Personaje personaje = mapa.get(idPersonaje);

                if (personaje == null) {
                    Reino reino = new Reino(
                            rs.getInt("id_reino"),
                            rs.getString("reino_nombre"),
                            rs.getString("descripcion")
                    );

                    personaje = new Personaje(
                            idPersonaje,
                            rs.getString("nombre"),
                            rs.getString("especie"),
                            rs.getString("rol"),
                            reino,
                            new ArrayList<>()
                    );
                    mapa.put(idPersonaje, personaje);
                }

                if (rs.getInt("id_poder") != 0) {
                    personaje.getPoderes().add(new Poder(
                            rs.getInt("id_poder"),
                            rs.getString("poder_nombre"),
                            rs.getString("poder_desc")
                    ));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return new ArrayList<>(mapa.values());
    }

    /* =====================================
       INSERT PERSONAJE
       ===================================== */
    public boolean insertar(Personaje personaje) {

        String sqlPersonaje = """
            INSERT INTO personajes (nombre, especie, rol, id_reino)
            VALUES (?, ?, ?, ?)
        """;

        String sqlRelacion = """
            INSERT INTO personaje_poder (id_personaje, id_poder)
            VALUES (?, ?)
        """;

        try (Connection con = Conexion.getConexion()) {
            con.setAutoCommit(false);

            // 1. Insertar personaje
            PreparedStatement psPersonaje =
                    con.prepareStatement(sqlPersonaje, Statement.RETURN_GENERATED_KEYS);

            psPersonaje.setString(1, personaje.getNombre());
            psPersonaje.setString(2, personaje.getEspecie());
            psPersonaje.setString(3, personaje.getRol());
            psPersonaje.setInt(4, personaje.getReino().getIdReino());
            psPersonaje.executeUpdate();

            ResultSet rs = psPersonaje.getGeneratedKeys();
            rs.next();
            int idPersonaje = rs.getInt(1);
            personaje.setIdPersonaje(idPersonaje);

            // 2. Insertar poderes
            if (personaje.getPoderes() != null && !personaje.getPoderes().isEmpty()) {
                PreparedStatement psRelacion = con.prepareStatement(sqlRelacion);

                for (Poder poder : personaje.getPoderes()) {
                    psRelacion.setInt(1, idPersonaje);
                    psRelacion.setInt(2, poder.getIdPoder());
                    psRelacion.addBatch();
                }
                psRelacion.executeBatch();
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* =====================================
       UPDATE 
       ===================================== */
    public boolean actualizar(Personaje personaje) {

        String sqlUpdate = """
            UPDATE personajes
            SET nombre = ?, especie = ?, rol = ?, id_reino = ?
            WHERE id_personaje = ?
        """;

        String sqlDeletePoderes =
                "DELETE FROM personaje_poder WHERE id_personaje = ?";

        String sqlInsertPoder =
                "INSERT INTO personaje_poder (id_personaje, id_poder) VALUES (?, ?)";

        try (Connection con = Conexion.getConexion()) {
            con.setAutoCommit(false);

            // 1. Update personaje
            PreparedStatement ps = con.prepareStatement(sqlUpdate);
            ps.setString(1, personaje.getNombre());
            ps.setString(2, personaje.getEspecie());
            ps.setString(3, personaje.getRol());
            ps.setInt(4, personaje.getReino().getIdReino());
            ps.setInt(5, personaje.getIdPersonaje());
            ps.executeUpdate();

            // 2. Borrar poderes antiguos
            PreparedStatement psDelete = con.prepareStatement(sqlDeletePoderes);
            psDelete.setInt(1, personaje.getIdPersonaje());
            psDelete.executeUpdate();

            // 3. Insertar poderes nuevos
            if (personaje.getPoderes() != null && !personaje.getPoderes().isEmpty()) {
                PreparedStatement psInsert = con.prepareStatement(sqlInsertPoder);

                for (Poder poder : personaje.getPoderes()) {
                    psInsert.setInt(1, personaje.getIdPersonaje());
                    psInsert.setInt(2, poder.getIdPoder());
                    psInsert.addBatch();
                }
                psInsert.executeBatch();
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* =====================================
       DELETE
       ===================================== */
    public boolean eliminar(int idPersonaje) {

        String sqlRelaciones =
                "DELETE FROM personaje_poder WHERE id_personaje = ?";
        String sqlPersonaje =
                "DELETE FROM personajes WHERE id_personaje = ?";

        try (Connection con = Conexion.getConexion()) {
            con.setAutoCommit(false);

            PreparedStatement ps1 = con.prepareStatement(sqlRelaciones);
            ps1.setInt(1, idPersonaje);
            ps1.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(sqlPersonaje);
            ps2.setInt(1, idPersonaje);
            ps2.executeUpdate();

            con.commit();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* =====================================
       EXISTE
       ===================================== */
    public boolean existe(int id) {
        String sql = "SELECT 1 FROM personajes WHERE id_personaje = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeQuery().next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

