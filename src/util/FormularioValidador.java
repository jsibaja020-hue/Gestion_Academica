package util;

import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JOptionPane;
import java.awt.Component;

public class FormularioValidador {

    public static boolean validarCampoObligatorio(JTextField campo, String nombreCampo, Component parent) {
        if (campo.getText().trim().isEmpty()) {
            mostrarError(parent, "El campo '" + nombreCampo + "' es obligatorio.");
            campo.requestFocus();
            return false;
        }
        return true;
    }

    public static boolean validarPasswordObligatorio(JPasswordField campo, Component parent) {
        if (new String(campo.getPassword()).trim().isEmpty()) {
            mostrarError(parent, "La contraseña es obligatoria.");
            campo.requestFocus();
            return false;
        }
        return true;
    }

    public static boolean validarLongitudPassword(JPasswordField campo, Component parent) {
        String pass = new String(campo.getPassword()).trim();
        if (pass.length() < 6) {
            mostrarError(parent, "La contraseña debe tener al menos 6 caracteres.");
            campo.requestFocus();
            campo.selectAll();
            return false;
        }
        return true;
    }

    public static boolean validarPasswordsCoinciden(JPasswordField pass1, JPasswordField pass2, Component parent) {
        String p1 = new String(pass1.getPassword());
        String p2 = new String(pass2.getPassword());
        if (!p1.equals(p2)) {
            mostrarError(parent, "Las contraseñas no coinciden.");
            pass2.requestFocus();
            pass2.selectAll();
            return false;
        }
        return true;
    }

    public static boolean validarEmail(JTextField campo, Component parent) {
        if (!Validador.validarEmail(campo.getText().trim())) {
            mostrarError(parent, "El email ingresado no es válido.");
            campo.requestFocus();
            campo.selectAll();
            return false;
        }
        return true;
    }

    public static boolean validarCarnet(JTextField campo, Component parent) {
        if (!Validador.validarCarnet(campo.getText().trim())) {
            mostrarError(parent, "El carnet debe tener 8 dígitos.");
            campo.requestFocus();
            campo.selectAll();
            return false;
        }
        return true;
    }

    public static boolean validarNumero(JTextField campo, String nombreCampo, Component parent) {
        try {
            Double.parseDouble(campo.getText().trim());
            return true;
        } catch (NumberFormatException e) {
            mostrarError(parent, "El campo '" + nombreCampo + "' debe ser un número válido.");
            campo.requestFocus();
            campo.selectAll();
            return false;
        }
    }

    public static boolean validarEnteroPositivo(JTextField campo, String nombreCampo, Component parent) {
        try {
            int valor = Integer.parseInt(campo.getText().trim());
            if (valor <= 0) {
                mostrarError(parent, "El campo '" + nombreCampo + "' debe ser un número positivo.");
                campo.requestFocus();
                campo.selectAll();
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            mostrarError(parent, "El campo '" + nombreCampo + "' debe ser un número entero válido.");
            campo.requestFocus();
            campo.selectAll();
            return false;
        }
    }

    public static boolean validarNota(JTextField campo, Component parent) {
        try {
            double nota = Double.parseDouble(campo.getText().trim());
            if (nota < 0 || nota > 100) {
                mostrarError(parent, "La nota debe estar entre 0 y 100.");
                campo.requestFocus();
                campo.selectAll();
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            mostrarError(parent, "La nota debe ser un número válido.");
            campo.requestFocus();
            campo.selectAll();
            return false;
        }
    }

    public static boolean validarPorcentaje(JTextField campo, Component parent) {
        try {
            int porcentaje = Integer.parseInt(campo.getText().trim());
            if (porcentaje < 0 || porcentaje > 100) {
                mostrarError(parent, "El porcentaje debe estar entre 0 y 100.");
                campo.requestFocus();
                campo.selectAll();
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            mostrarError(parent, "El porcentaje debe ser un número entero válido.");
            campo.requestFocus();
            campo.selectAll();
            return false;
        }
    }

    public static boolean validarFecha(JTextField campo, Component parent) {
        String fecha = campo.getText().trim();
        if (!fecha.matches("\\d{4}-\\d{2}-\\d{2}")) {
            mostrarError(parent, "La fecha debe tener formato YYYY-MM-DD.");
            campo.requestFocus();
            campo.selectAll();
            return false;
        }
        return true;
    }

    private static void mostrarError(Component parent, String mensaje) {
        JOptionPane.showMessageDialog(parent,
                "⚠️ " + mensaje,
                "Error de Validación",
                JOptionPane.ERROR_MESSAGE);
    }
}