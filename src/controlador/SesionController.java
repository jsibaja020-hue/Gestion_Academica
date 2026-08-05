package controlador;

import modelo.Usuario;

public class SesionController {
    private static Usuario usuarioActual;

    public static void iniciarSesion(Usuario u) {
        usuarioActual = u;
        System.out.println(" Sesión iniciada para: " + u.getNombreUsuario() + " (Rol: " + u.getRol() + ")");
    }

    public static void cerrarSesion() {
        if (usuarioActual != null) {
            System.out.println(" Sesión cerrada para: " + usuarioActual.getNombreUsuario());
        }
        usuarioActual = null;
    }

    public static Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public static boolean tieneRol(String rol) {
        return usuarioActual != null && usuarioActual.getRol().equals(rol);
    }

    public static int getIdPersonaActual() {
        return usuarioActual != null ? usuarioActual.getIdPersona() : -1;
    }
}