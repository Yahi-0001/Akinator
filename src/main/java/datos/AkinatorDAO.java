package datos;

import java.sql.*;
import java.util.*;
import modelo.Dominio;
import modelo.Entidad;
import modelo.Pregunta;

/* lo utilizamos para acceder con la base de datos y nos ayuda a entregarle los datos a
* el servlet y el motor.
* */
public class AkinatorDAO {

    // Listar los dominios disponibles
    public List<Dominio> listarDominios() {
        List<Dominio> dominios = new ArrayList<>();
        String sql = "SELECT id_do, nombre_do FROM dominio";
        try (Connection conn = conexionDAO.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                dominios.add(new Dominio(rs.getInt("id_do"), rs.getString("nombre_do")));
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }
        return dominios;
    }

    // Traer todas las entidades de un dominio específico
    public List<Entidad> listarEntidadesPorDominio(int idDo) {
        List<Entidad> entidades = new ArrayList<>();
        String sql = "SELECT id_en, nombre_en, R_do FROM entidad WHERE R_do = ?";
        try (Connection conn = conexionDAO.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idDo);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    entidades.add(new Entidad(rs.getInt("id_en"), rs.getString("nombre_en"), rs.getInt("R_do")));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }
        return entidades;
    }

    // Traer todas las preguntas
    public List<Pregunta> listarPreguntas() {
        List<Pregunta> preguntas = new ArrayList<>();
        String sql = "SELECT id_pre, texto FROM pregunta";
        try (Connection conn = conexionDAO.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                preguntas.add(new Pregunta(rs.getInt("id_pre"), rs.getString("texto")));
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }
        return preguntas;
    }

    // Obtener qué preguntas tiene una entidad
    public List<Integer> obtenerEntidadesConPreguntaPorEntidad(int idEntidad) {
        List<Integer> idsPreguntas = new ArrayList<>();
        String sql = "SELECT R_pre FROM crear_nodo WHERE R_en = ?";
        try (Connection conn = conexionDAO.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEntidad);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    idsPreguntas.add(rs.getInt("R_pre"));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }
        return idsPreguntas;
    }

}