package dao;

import modelo.Estudiante;
import modelo.Persona;
import modelo.Profesor;
import util.LoggerUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonaDAO {

    public List<Persona> listarPersonasSinUsuario() throws SQLException {
        List<Persona> lista = new ArrayList<>();
        String sql = "SELECT p.id, p.tipo, p.nombre, p.apellido, p.email, p.telefono, p.direccion " +
                "FROM persona p " +
                "LEFT JOIN usuario u ON p.id = u.id_persona " +
                "WHERE u.id_persona IS NULL";

        try (Connection conn = ConexionDB.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String tipo = rs.getString("tipo");
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                String email = rs.getString("email");
                String telefono = rs.getString("telefono");
                String direccion = rs.getString("direccion");

                if (tipo.equals("estudiante")) {
                    Estudiante e = new Estudiante();
                    e.setId(id);
                    e.setNombre(nombre);
                    e.setApellido(apellido);
                    e.setEmail(email);
                    e.setTelefono(telefono);
                    e.setDireccion(direccion);
                    lista.add(e);
                } else if (tipo.equals("profesor")) {
                    Profesor p = new Profesor();
                    p.setId(id);
                    p.setNombre(nombre);
                    p.setApellido(apellido);
                    p.setEmail(email);
                    p.setTelefono(telefono);
                    p.setDireccion(direccion);
                    lista.add(p);
                }

            }
            LoggerUtil.info("✅ Personas sin usuario encontradas: " + lista.size());
        } catch (SQLException e) {
            LoggerUtil.error("❌ Error al listar personas sin usuario", e);
            throw e;
        }
        return lista;
    }
}