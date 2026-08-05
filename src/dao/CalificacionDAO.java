package dao;

import modelo.Calificacion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CalificacionDAO {

    public void insertar(Calificacion c) throws SQLException {
        String sql = "INSERT INTO calificacion (id_matricula, nota, porcentaje, descripcion) VALUES (?,?,?,?)";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, c.getIdMatricula());
            ps.setDouble(2, c.getNota());
            ps.setInt(3, c.getPorcentaje());
            ps.setString(4, c.getDescripcion());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                c.setIdCalificacion(rs.getInt(1));
            }
        }
    }

    public void actualizar(Calificacion c) throws SQLException {
        String sql = "UPDATE calificacion SET nota=?, porcentaje=?, descripcion=? WHERE id_calificacion=?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, c.getNota());
            ps.setInt(2, c.getPorcentaje());
            ps.setString(3, c.getDescripcion());
            ps.setInt(4, c.getIdCalificacion());
            ps.executeUpdate();
        }
    }

    public void eliminar(int idCalificacion) throws SQLException {
        String sql = "DELETE FROM calificacion WHERE id_calificacion = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCalificacion);
            ps.executeUpdate();
        }
    }

    public List<Calificacion> listarTodas() throws SQLException {
        List<Calificacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM calificacion ORDER BY id_calificacion";
        try (Connection conn = ConexionDB.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Calificacion c = new Calificacion();
                c.setIdCalificacion(rs.getInt("id_calificacion"));
                c.setIdMatricula(rs.getInt("id_matricula"));
                c.setNota(rs.getDouble("nota"));
                c.setPorcentaje(rs.getInt("porcentaje"));
                c.setDescripcion(rs.getString("descripcion"));
                lista.add(c);
            }
        }
        return lista;
    }

    public Calificacion buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM calificacion WHERE id_calificacion = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Calificacion c = new Calificacion();
                c.setIdCalificacion(rs.getInt("id_calificacion"));
                c.setIdMatricula(rs.getInt("id_matricula"));
                c.setNota(rs.getDouble("nota"));
                c.setPorcentaje(rs.getInt("porcentaje"));
                c.setDescripcion(rs.getString("descripcion"));
                return c;
            }
        }
        return null;
    }

    public List<Calificacion> listarPorMatricula(int idMatricula) throws SQLException {
        List<Calificacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM calificacion WHERE id_matricula = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMatricula);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Calificacion c = new Calificacion();
                c.setIdCalificacion(rs.getInt("id_calificacion"));
                c.setIdMatricula(rs.getInt("id_matricula"));
                c.setNota(rs.getDouble("nota"));
                c.setPorcentaje(rs.getInt("porcentaje"));
                c.setDescripcion(rs.getString("descripcion"));
                lista.add(c);
            }
        }
        return lista;
    }

    public double calcularPromedioPorMatricula(int idMatricula) throws SQLException {
        String sql = "SELECT COALESCE(SUM(nota * porcentaje) / SUM(porcentaje), 0) as promedio " +
                "FROM calificacion WHERE id_matricula = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMatricula);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("promedio");
                }
            }
        }
        return 0;
    }
}