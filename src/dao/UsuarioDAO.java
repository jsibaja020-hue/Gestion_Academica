package dao;

import modelo.Usuario;
import util.LoggerUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public Usuario autenticar(String username, String password) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE nombre_usuario = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String passAlmacenada = rs.getString("contrasena");

                    // ✅ COMPARACIÓN DIRECTA SIN HASH
                    if (password.equals(passAlmacenada)) {
                        Usuario u = new Usuario();
                        u.setIdUsuario(rs.getInt("id_usuario"));
                        u.setIdPersona(rs.getInt("id_persona"));
                        u.setNombreUsuario(rs.getString("nombre_usuario"));
                        u.setContrasena(passAlmacenada);
                        u.setRol(rs.getString("rol"));
                        u.setPrimerAcceso(rs.getBoolean("primer_acceso"));
                        u.setPreguntaSeguridad(rs.getString("pregunta_seguridad"));
                        u.setRespuestaSeguridad(rs.getString("respuesta_seguridad"));

                        actualizarUltimoAcceso(u.getIdUsuario());
                        LoggerUtil.info("✅ Usuario autenticado: " + username);
                        return u;
                    } else {
                        LoggerUtil.warning("❌ Contraseña incorrecta para: " + username);
                    }
                } else {
                    LoggerUtil.warning("❌ Usuario no encontrado: " + username);
                }
            }
        } catch (SQLException e) {
            LoggerUtil.error("❌ Error en autenticación: " + e.getMessage(), e);
            throw e;
        }
        return null;
    }

    public Usuario buscarPorUsername(String username) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE nombre_usuario = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setIdUsuario(rs.getInt("id_usuario"));
                    u.setIdPersona(rs.getInt("id_persona"));
                    u.setNombreUsuario(rs.getString("nombre_usuario"));
                    u.setContrasena(rs.getString("contrasena"));
                    u.setRol(rs.getString("rol"));
                    u.setPrimerAcceso(rs.getBoolean("primer_acceso"));
                    u.setPreguntaSeguridad(rs.getString("pregunta_seguridad"));
                    u.setRespuestaSeguridad(rs.getString("respuesta_seguridad"));
                    return u;
                }
            }
        } catch (SQLException e) {
            LoggerUtil.error("❌ Error al buscar usuario: " + username, e);
            throw e;
        }
        return null;
    }

    public Usuario buscarPorIdPersona(int idPersona) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE id_persona = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPersona);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setIdUsuario(rs.getInt("id_usuario"));
                    u.setIdPersona(rs.getInt("id_persona"));
                    u.setNombreUsuario(rs.getString("nombre_usuario"));
                    u.setContrasena(rs.getString("contrasena"));
                    u.setRol(rs.getString("rol"));
                    u.setPrimerAcceso(rs.getBoolean("primer_acceso"));
                    u.setPreguntaSeguridad(rs.getString("pregunta_seguridad"));
                    u.setRespuestaSeguridad(rs.getString("respuesta_seguridad"));
                    return u;
                }
            }
        } catch (SQLException e) {
            LoggerUtil.error("❌ Error al buscar usuario por persona ID: " + idPersona, e);
            throw e;
        }
        return null;
    }

    // CREAR USUARIO:
    public void crearUsuario(Usuario u) throws SQLException {
        String sql = "INSERT INTO usuario (id_persona, nombre_usuario, contrasena, rol, primer_acceso, pregunta_seguridad, respuesta_seguridad) VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, u.getIdPersona());
            ps.setString(2, u.getNombreUsuario());
            ps.setString(3, u.getContrasena()); // ✅ SIN HASH
            ps.setString(4, u.getRol());
            ps.setBoolean(5, u.isPrimerAcceso());
            ps.setString(6, u.getPreguntaSeguridad());
            ps.setString(7, u.getRespuestaSeguridad());
            ps.executeUpdate();
            LoggerUtil.info("✅ Usuario creado: " + u.getNombreUsuario());
        } catch (SQLException e) {
            LoggerUtil.error("❌ Error al crear usuario: " + u.getNombreUsuario(), e);
            throw e;
        }
    }

    // ACTUALIZAR PREGUNTA DE SEGURIDAD
    public void actualizarPreguntaSeguridad(int idUsuario, String pregunta, String respuesta) throws SQLException {
        String sql = "UPDATE usuario SET pregunta_seguridad = ?, respuesta_seguridad = ? WHERE id_usuario = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pregunta);
            ps.setString(2, respuesta.toLowerCase().trim());
            ps.setInt(3, idUsuario);
            ps.executeUpdate();
            LoggerUtil.info("✅ Pregunta de seguridad actualizada para usuario ID: " + idUsuario);
        } catch (SQLException e) {
            LoggerUtil.error("❌ Error al actualizar pregunta de seguridad", e);
            throw e;
        }
    }

    // CAMBIAR CONTRASEÑA
    public void cambiarContrasena(int idUsuario, String nuevaContrasena) throws SQLException {
        String sql = "UPDATE usuario SET contrasena = ?, primer_acceso = false WHERE id_usuario = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevaContrasena); // ✅ SIN HASH
            ps.setInt(2, idUsuario);
            ps.executeUpdate();
            LoggerUtil.info("✅ Contraseña actualizada para usuario ID: " + idUsuario);
        } catch (SQLException e) {
            LoggerUtil.error("❌ Error al cambiar contraseña del usuario ID: " + idUsuario, e);
            throw e;
        }
    }

    public List<Usuario> listarTodos() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario ORDER BY nombre_usuario";
        try (Connection conn = ConexionDB.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setIdUsuario(rs.getInt("id_usuario"));
                u.setIdPersona(rs.getInt("id_persona"));
                u.setNombreUsuario(rs.getString("nombre_usuario"));
                u.setContrasena(rs.getString("contrasena"));
                u.setRol(rs.getString("rol"));
                u.setPrimerAcceso(rs.getBoolean("primer_acceso"));
                u.setPreguntaSeguridad(rs.getString("pregunta_seguridad"));
                u.setRespuestaSeguridad(rs.getString("respuesta_seguridad"));
                lista.add(u);
            }
        } catch (SQLException e) {
            LoggerUtil.error("❌ Error al listar usuarios", e);
            throw e;
        }
        return lista;
    }

    public boolean existeNombreUsuario(String username) throws SQLException {
        String sql = "SELECT 1 FROM usuario WHERE nombre_usuario = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            LoggerUtil.error("❌ Error al verificar existencia de usuario: " + username, e);
            throw e;
        }
    }

    private void actualizarUltimoAcceso(int idUsuario) throws SQLException {
        String sql = "UPDATE usuario SET ultimo_acceso = CURRENT_TIMESTAMP WHERE id_usuario = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.executeUpdate();
        } catch (SQLException e) {
            LoggerUtil.warning("⚠️ No se pudo actualizar último acceso");
        }
    }
}