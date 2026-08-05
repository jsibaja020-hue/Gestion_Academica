package dao;

import modelo.Curso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {

    public void insertar(Curso c) throws SQLException {
        String sql = "INSERT INTO curso (codigo, nombre, creditos, cupo_maximo, id_profesor) VALUES (?,?,?,?,?)";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getCodigo());
            ps.setString(2, c.getNombre());
            ps.setInt(3, c.getCreditos());
            ps.setInt(4, c.getCupoMaximo());
            if (c.getIdProfesor() != null) {
                ps.setInt(5, c.getIdProfesor());
            } else {
                ps.setNull(5, Types.INTEGER);
            }
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) c.setIdCurso(rs.getInt(1));
        }
    }

    public void actualizar(Curso c) throws SQLException {
        String sql = "UPDATE curso SET codigo=?, nombre=?, creditos=?, cupo_maximo=?, id_profesor=? WHERE id_curso=?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getCodigo());
            ps.setString(2, c.getNombre());
            ps.setInt(3, c.getCreditos());
            ps.setInt(4, c.getCupoMaximo());
            if (c.getIdProfesor() != null) {
                ps.setInt(5, c.getIdProfesor());
            } else {
                ps.setNull(5, Types.INTEGER);
            }
            ps.setInt(6, c.getIdCurso());
            ps.executeUpdate();
        }
    }

    public void eliminar(int idCurso) throws SQLException {
        String sql = "DELETE FROM curso WHERE id_curso=?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCurso);
            ps.executeUpdate();
        }
    }

    public List<Curso> listarTodos() throws SQLException {
        List<Curso> lista = new ArrayList<>();
        String sql = "SELECT c.*, CONCAT(p.nombre, ' ', p.apellido) as profesor_nombre " +
                "FROM curso c LEFT JOIN profesor pr ON c.id_profesor = pr.id " +
                "LEFT JOIN persona p ON pr.id = p.id";
        try (Connection conn = ConexionDB.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Curso curso = new Curso();
                curso.setIdCurso(rs.getInt("id_curso"));
                curso.setCodigo(rs.getString("codigo"));
                curso.setNombre(rs.getString("nombre"));
                curso.setCreditos(rs.getInt("creditos"));
                curso.setCupoMaximo(rs.getInt("cupo_maximo"));
                int idProf = rs.getInt("id_profesor");
                curso.setIdProfesor(rs.wasNull() ? null : idProf);
                curso.setNombreProfesor(rs.getString("profesor_nombre"));
                lista.add(curso);
            }
        }
        return lista;
    }

    public Curso buscarPorId(int id) throws SQLException {
        String sql = "SELECT c.*, CONCAT(p.nombre, ' ', p.apellido) as profesor_nombre " +
                "FROM curso c LEFT JOIN profesor pr ON c.id_profesor = pr.id " +
                "LEFT JOIN persona p ON pr.id = p.id WHERE c.id_curso = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Curso curso = new Curso();
                curso.setIdCurso(rs.getInt("id_curso"));
                curso.setCodigo(rs.getString("codigo"));
                curso.setNombre(rs.getString("nombre"));
                curso.setCreditos(rs.getInt("creditos"));
                curso.setCupoMaximo(rs.getInt("cupo_maximo"));
                int idProf = rs.getInt("id_profesor");
                curso.setIdProfesor(rs.wasNull() ? null : idProf);
                curso.setNombreProfesor(rs.getString("profesor_nombre"));
                return curso;
            }
        }
        return null;
    }
}