package util;

import java.security.SecureRandom;

public class GeneradorUsuario {
    private static final SecureRandom random = new SecureRandom();

    public static String generarNombreUsuario(String nombre, String apellido, int contador) {
        String base = (nombre + apellido).toLowerCase().replaceAll("[^a-z]", "");
        if (base.isEmpty()) {
            base = "usuario";
        }
        if (base.length() > 8) {
            base = base.substring(0, 8);
        }
        return contador > 0 ? base + contador : base;
    }

    public static String generarContrasena() {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%";
        StringBuilder sb = new StringBuilder(10);
        for (int i = 0; i < 10; i++) {
            sb.append(caracteres.charAt(random.nextInt(caracteres.length())));
        }
        return sb.toString();
    }
}