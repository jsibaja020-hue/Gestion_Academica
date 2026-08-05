package dao;

import modelo.Matricula;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDAO {

    public void insertar(Matricula m) throws SQLException {
        Connection conn = null;
        try {
            conn = ConexionDB.getConnection();
            conn.setAutoCommit(false);

            String sqlCupo = "SELECT cupo_maximo, (SELECT COUNT(*) FROM matricula WHERE id_curso=? AND estado='activa') as matriculados FROM curso WHERE id_curso=?";
            PreparedStatement psCupo = conn.prepareStatement(sqlCupo);
            psCupo.setInt(1, m.getIdCurso());
            psCupo.setInt(2, m.getIdCurso());
            ResultSet rs = psCupo.executeQuery();
            if (rs.next()) {
                int cupoMax = rs.getInt("cupo_maximo");
                int matriculados = rs.getInt("matriculados");
                if (matriculados >= cupoMax) {
                    throw new SQLException("El curso ha alcanzado su cupo máximo.");
                }
            } else {
                throw new SQLException("Curso no existe.");
            }

            // Verificar que no esté ya matriculado activamente
            String sqlCheck = "SELECT 1 FROM matricula WHERE id_estudiante=? AND id_curso=? AND estado='activa'";
            PreparedStatement psCheck = conn.prepareStatement(sqlCheck);
            psCheck.setInt(1, m.getIdEstudiante());
            psCheck.setInt(2, m.getIdCurso());
            ResultSet rsCheck = psCheck.executeQuery();
            if (rsCheck.next()) {
                throw new SQLException("El estudiante ya está matriculado en este curso.");
            }

            String sql = "INSERT INTO matricula (id_estudiante, id_curso, fecha_matricula, estado) VALUES (?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, m.getIdEstudiante());
            ps.setInt(2, m.getIdCurso());
            ps.setDate(3, m.getFechaMatricula());
            ps.setString(4, m.getEstado());
            ps.executeUpdate();
            ResultSet rsGen = ps.getGeneratedKeys();
            if (rsGen.next()) {
                m.setIdMatricula(rsGen.getInt(1));
            }

            conn.commit();
        } catch (SQLException ex) {
            if (conn != null) {
                conn.rollback();
            }
            throw ex;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
            }
        }
    }

    public Matricula buscarPorId(int idMatricula) throws SQLException {
        String sql = "SELECT m.*, CONCAT(pe.nombre, ' ', pe.apellido) as estudiante, c.nombre as curso_nombre " +
                "FROM matricula m " +
                "JOIN estudiante e ON m.id_estudiante = e.id " +
                "JOIN persona pe ON e.id = pe.id " +
                "JOIN curso c ON m.id_curso = c.id_curso " +
                "WHERE m.id_matricula = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMatricula);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Matricula m = new Matricula();
                m.setIdMatricula(rs.getInt("id_matricula"));
                m.setIdEstudiante(rs.getInt("id_estudiante"));
                m.setIdCurso(rs.getInt("id_curso"));
                m.setFechaMatricula(rs.getDate("fecha_matricula"));
                m.setEstado(rs.getString("estado"));
                m.setNombreEstudiante(rs.getString("estudiante"));
                m.setNombreCurso(rs.getString("curso_nombre"));
                return m;
            }
        }
        return null;
    }

    public void actualizar(Matricula m) throws SQLException {
        String sql = "UPDATE matricula SET estado = ? WHERE id_matricula = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getEstado());
            ps.setInt(2, m.getIdMatricula());
            ps.executeUpdate();
        }
    }

    public void eliminar(int idMatricula) throws SQLException {
        String sql = "DELETE FROM matricula WHERE id_matricula = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMatricula);
            ps.executeUpdate();
        }
    }

    public List<Matricula> listarTodas() throws SQLException {
        List<Matricula> lista = new ArrayList<>();
        String sql = "SELECT m.*, CONCAT(pe.nombre, ' ', pe.apellido) as estudiante, c.nombre as curso_nombre " +
                "FROM matricula m " +
                "JOIN estudiante e ON m.id_estudiante = e.id " +
                "JOIN persona pe ON e.id = pe.id " +
                "JOIN curso c ON m.id_curso = c.id_curso";
        try (Connection conn = ConexionDB.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Matricula mat = new Matricula();
                mat.setIdMatricula(rs.getInt("id_matricula"));
                mat.setIdEstudiante(rs.getInt("id_estudiante"));
                mat.setIdCurso(rs.getInt("id_curso"));
                mat.setFechaMatricula(rs.getDate("fecha_matricula"));
                mat.setEstado(rs.getString("estado"));
                mat.setNombreEstudiante(rs.getString("estudiante"));
                mat.setNombreCurso(rs.getString("curso_nombre"));
                lista.add(mat);
            }
        }
        return lista;
    }

    public List<Matricula> listarPorEstudiante(int idEstudiante) throws SQLException {
        List<Matricula> lista = new ArrayList<>();
        String sql = "SELECT m.*, c.nombre as curso_nombre " +
                "FROM matricula m JOIN curso c ON m.id_curso = c.id_curso " +
                "WHERE m.id_estudiante = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Matricula m = new Matricula();
                m.setIdMatricula(rs.getInt("id_matricula"));
                m.setIdEstudiante(rs.getInt("id_estudiante"));
                m.setIdCurso(rs.getInt("id_curso"));
                m.setFechaMatricula(rs.getDate("fecha_matricula"));
                m.setEstado(rs.getString("estado"));
                m.setNombreCurso(rs.getString("curso_nombre"));
                lista.add(m);
            }
        }
        return lista;
    }

    public int contarMatriculadosEnCurso(int idCurso) throws SQLException {
        String sql = "SELECT COUNT(*) FROM matricula WHERE id_curso=? AND estado='activa'";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCurso);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
}