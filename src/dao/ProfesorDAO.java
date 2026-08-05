package dao;

import modelo.Profesor;
import modelo.Usuario;
import util.GeneradorUsuario;
import util.LoggerUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfesorDAO {

    public void insertar(Profesor p) throws SQLException {
        Connection conn = null;
        try {
            conn = ConexionDB.getConnection();
            conn.setAutoCommit(false);

            String sqlPersona = "INSERT INTO persona (tipo, nombre, apellido, email, telefono, direccion) VALUES (?,?,?,?,?,?)";
            PreparedStatement psPersona = conn.prepareStatement(sqlPersona, Statement.RETURN_GENERATED_KEYS);
            psPersona.setString(1, "profesor");
            psPersona.setString(2, p.getNombre());
            psPersona.setString(3, p.getApellido());
            psPersona.setString(4, p.getEmail());
            psPersona.setString(5, p.getTelefono());
            psPersona.setString(6, p.getDireccion());
            psPersona.executeUpdate();

            ResultSet rs = psPersona.getGeneratedKeys();
            int idPersona = 0;
            if (rs.next()) {
                idPersona = rs.getInt(1);
            }
            p.setId(idPersona);

            String sqlProfesor = "INSERT INTO profesor (id, especialidad, titulo) VALUES (?,?,?)";
            PreparedStatement psProf = conn.prepareStatement(sqlProfesor);
            psProf.setInt(1, idPersona);
            psProf.setString(2, p.getEspecialidad());
            psProf.setString(3, p.getTitulo());
            psProf.executeUpdate();

            Usuario usuarioCreado = crearUsuarioParaPersona(conn, idPersona, p.getNombre(), p.getApellido(), "profesor");
            p.setNombreUsuario(usuarioCreado.getNombreUsuario());
            p.setContrasenaTemporal(usuarioCreado.getContrasena());

            conn.commit();
            LoggerUtil.info("✅ Profesor insertado: " + p.getNombre() + " " + p.getApellido());

        } catch (SQLException ex) {
            if (conn != null) {
                conn.rollback();
            }
            LoggerUtil.error("❌ Error al insertar profesor", ex);
            throw ex;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
            }
        }
    }

    private Usuario crearUsuarioParaPersona(Connection conn, int idPersona, String nombre, String apellido, String rol) throws SQLException {
        String usernameBase = GeneradorUsuario.generarNombreUsuario(nombre, apellido, 0);
        String username = usernameBase;
        int contador = 1;
        while (usuarioExiste(conn, username)) {
            username = usernameBase + contador++;
        }
        String password = GeneradorUsuario.generarContrasena();

        String sql = "INSERT INTO usuario (id_persona, nombre_usuario, contrasena, rol, primer_acceso, pregunta_seguridad, respuesta_seguridad) VALUES (?,?,?,?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, idPersona);
        ps.setString(2, username);
        ps.setString(3, password);
        ps.setString(4, rol);
        ps.setBoolean(5, true);
        ps.setString(6, "¿Cuál es tu color favorito?");
        ps.setString(7, "azul");
        ps.executeUpdate();

        Usuario u = new Usuario();
        u.setIdPersona(idPersona);
        u.setNombreUsuario(username);
        u.setContrasena(password);
        u.setRol(rol);
        u.setPrimerAcceso(true);
        u.setPreguntaSeguridad("¿Cuál es tu color favorito?");
        u.setRespuestaSeguridad("azul");
        return u;
    }

    private boolean usuarioExiste(Connection conn, String username) throws SQLException {
        String sql = "SELECT 1 FROM usuario WHERE nombre_usuario = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, username);
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }

    public void actualizar(Profesor p) throws SQLException {
        String sqlPersona = "UPDATE persona SET nombre=?, apellido=?, email=?, telefono=?, direccion=? WHERE id=?";
        String sqlProfesor = "UPDATE profesor SET especialidad=?, titulo=? WHERE id=?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps1 = conn.prepareStatement(sqlPersona);
             PreparedStatement ps2 = conn.prepareStatement(sqlProfesor)) {
            ps1.setString(1, p.getNombre());
            ps1.setString(2, p.getApellido());
            ps1.setString(3, p.getEmail());
            ps1.setString(4, p.getTelefono());
            ps1.setString(5, p.getDireccion());
            ps1.setInt(6, p.getId());
            ps1.executeUpdate();

            ps2.setString(1, p.getEspecialidad());
            ps2.setString(2, p.getTitulo());
            ps2.setInt(3, p.getId());
            ps2.executeUpdate();
            LoggerUtil.info("✅ Profesor actualizado ID: " + p.getId());
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM persona WHERE id = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            LoggerUtil.info("✅ Profesor eliminado ID: " + id);
        }
    }

    public List<Profesor> listarTodos() throws SQLException {
        List<Profesor> lista = new ArrayList<>();
        String sql = "SELECT p.id, p.nombre, p.apellido, p.email, p.telefono, p.direccion, " +
                "pr.especialidad, pr.titulo " +
                "FROM persona p JOIN profesor pr ON p.id = pr.id ORDER BY p.apellido";
        try (Connection conn = ConexionDB.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Profesor prof = new Profesor();
                prof.setId(rs.getInt("id"));
                prof.setNombre(rs.getString("nombre"));
                prof.setApellido(rs.getString("apellido"));
                prof.setEmail(rs.getString("email"));
                prof.setTelefono(rs.getString("telefono"));
                prof.setDireccion(rs.getString("direccion"));
                prof.setEspecialidad(rs.getString("especialidad"));
                prof.setTitulo(rs.getString("titulo"));
                lista.add(prof);
            }
        }
        return lista;
    }

    public Profesor buscarPorId(int id) throws SQLException {
        String sql = "SELECT p.id, p.nombre, p.apellido, p.email, p.telefono, p.direccion, " +
                "pr.especialidad, pr.titulo " +
                "FROM persona p JOIN profesor pr ON p.id = pr.id WHERE p.id = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Profesor prof = new Profesor();
                prof.setId(rs.getInt("id"));
                prof.setNombre(rs.getString("nombre"));
                prof.setApellido(rs.getString("apellido"));
                prof.setEmail(rs.getString("email"));
                prof.setTelefono(rs.getString("telefono"));
                prof.setDireccion(rs.getString("direccion"));
                prof.setEspecialidad(rs.getString("especialidad"));
                prof.setTitulo(rs.getString("titulo"));
                return prof;
            }
        }
        return null;
    }
}