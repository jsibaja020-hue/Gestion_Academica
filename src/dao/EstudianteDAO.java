package dao;

import modelo.Estudiante;
import modelo.Usuario;
import util.GeneradorUsuario;
import util.LoggerUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {

    public void insertar(Estudiante e) throws SQLException {
        Connection conn = null;
        try {
            conn = ConexionDB.getConnection();
            conn.setAutoCommit(false);

            // Insertar en persona
            String sqlPersona = "INSERT INTO persona (tipo, nombre, apellido, email, telefono, direccion) VALUES (?,?,?,?,?,?)";
            PreparedStatement psPersona = conn.prepareStatement(sqlPersona, Statement.RETURN_GENERATED_KEYS);
            psPersona.setString(1, "estudiante");
            psPersona.setString(2, e.getNombre());
            psPersona.setString(3, e.getApellido());
            psPersona.setString(4, e.getEmail());
            psPersona.setString(5, e.getTelefono());
            psPersona.setString(6, e.getDireccion());
            psPersona.executeUpdate();

            ResultSet rs = psPersona.getGeneratedKeys();
            int idPersona = 0;
            if (rs.next()) {
                idPersona = rs.getInt(1);
            }
            e.setId(idPersona);

            // Insertar en estudiante
            String sqlEstudiante = "INSERT INTO estudiante (id, carnet, fecha_nacimiento) VALUES (?,?,?)";
            PreparedStatement psEst = conn.prepareStatement(sqlEstudiante);
            psEst.setInt(1, idPersona);
            psEst.setString(2, e.getCarnet());
            psEst.setString(3, e.getFechaNacimiento());
            psEst.executeUpdate();

            // Crear usuario automáticamente
            Usuario usuarioCreado = crearUsuarioParaPersona(conn, idPersona, e.getNombre(), e.getApellido(), "estudiante");
            e.setNombreUsuario(usuarioCreado.getNombreUsuario());
            e.setContrasenaTemporal(usuarioCreado.getContrasena());

            conn.commit();
            LoggerUtil.info("✅ Estudiante insertado: " + e.getNombre() + " " + e.getApellido());

        } catch (SQLException ex) {
            if (conn != null) {
                conn.rollback();
            }
            LoggerUtil.error("❌ Error al insertar estudiante", ex);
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

    public void actualizar(Estudiante e) throws SQLException {
        String sqlPersona = "UPDATE persona SET nombre=?, apellido=?, email=?, telefono=?, direccion=? WHERE id=?";
        String sqlEstudiante = "UPDATE estudiante SET carnet=?, fecha_nacimiento=? WHERE id=?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps1 = conn.prepareStatement(sqlPersona);
             PreparedStatement ps2 = conn.prepareStatement(sqlEstudiante)) {
            ps1.setString(1, e.getNombre());
            ps1.setString(2, e.getApellido());
            ps1.setString(3, e.getEmail());
            ps1.setString(4, e.getTelefono());
            ps1.setString(5, e.getDireccion());
            ps1.setInt(6, e.getId());
            ps1.executeUpdate();

            ps2.setString(1, e.getCarnet());
            ps2.setString(2, e.getFechaNacimiento());
            ps2.setInt(3, e.getId());
            ps2.executeUpdate();
            LoggerUtil.info("✅ Estudiante actualizado ID: " + e.getId());
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM persona WHERE id = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            LoggerUtil.info("✅ Estudiante eliminado ID: " + id);
        }
    }

    public List<Estudiante> listarTodos() throws SQLException {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT p.id, p.nombre, p.apellido, p.email, p.telefono, p.direccion, " +
                "e.carnet, e.fecha_nacimiento " +
                "FROM persona p JOIN estudiante e ON p.id = e.id ORDER BY p.apellido";
        try (Connection conn = ConexionDB.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Estudiante est = new Estudiante();
                est.setId(rs.getInt("id"));
                est.setNombre(rs.getString("nombre"));
                est.setApellido(rs.getString("apellido"));
                est.setEmail(rs.getString("email"));
                est.setTelefono(rs.getString("telefono"));
                est.setDireccion(rs.getString("direccion"));
                est.setCarnet(rs.getString("carnet"));
                est.setFechaNacimiento(rs.getString("fecha_nacimiento"));
                lista.add(est);
            }
        }
        return lista;
    }

    public Estudiante buscarPorId(int id) throws SQLException {
        String sql = "SELECT p.id, p.nombre, p.apellido, p.email, p.telefono, p.direccion, " +
                "e.carnet, e.fecha_nacimiento " +
                "FROM persona p JOIN estudiante e ON p.id = e.id WHERE p.id = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Estudiante est = new Estudiante();
                est.setId(rs.getInt("id"));
                est.setNombre(rs.getString("nombre"));
                est.setApellido(rs.getString("apellido"));
                est.setEmail(rs.getString("email"));
                est.setTelefono(rs.getString("telefono"));
                est.setDireccion(rs.getString("direccion"));
                est.setCarnet(rs.getString("carnet"));
                est.setFechaNacimiento(rs.getString("fecha_nacimiento"));
                return est;
            }
        }
        return null;
    }
}