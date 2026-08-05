package controlador;

import dao.UsuarioDAO;
import modelo.Usuario;
import vista.LoginView;
import vista.MenuAdminView;
import vista.MenuProfesorView;
import vista.MenuEstudianteView;
import vista.CambiarPasswordView;
import javax.swing.*;

public class LoginController {
    private LoginView view;

    public LoginController(LoginView view) {
        this.view = view;
    }

    public void autenticar(String user, String pass) {
        UsuarioDAO dao = new UsuarioDAO();
        try {
            Usuario u = dao.autenticar(user, pass);
            if (u != null) {
                System.out.println(" Usuario autenticado: " + u.getNombreUsuario());
                SesionController.iniciarSesion(u);
                view.dispose();

                if (u.isPrimerAcceso()) {
                    System.out.println(" Primer acceso - Forzando cambio de contraseña");
                    JOptionPane.showMessageDialog(null,
                            " Es tu primer inicio de sesión.\nDebes cambiar tu contraseña antes de continuar",
                            "Primer Acceso - Cambio Obligatorio",
                            JOptionPane.WARNING_MESSAGE);

                    CambiarPasswordView cambioView = new CambiarPasswordView(true);
                    cambioView.setVisible(true);

                    Usuario usuarioActualizado = dao.buscarPorUsername(u.getNombreUsuario());
                    if (usuarioActualizado != null && !usuarioActualizado.isPrimerAcceso()) {
                        System.out.println(" Usuario actualizado, menú abierto por la vista.");
                    } else {
                        JOptionPane.showMessageDialog(null,
                                " Debes cambiar tu contraseña para continuar.",
                                "Cambio Requerido",
                                JOptionPane.ERROR_MESSAGE);
                        SesionController.cerrarSesion();
                        new LoginView().setVisible(true);
                    }
                } else {
                    System.out.println(" Redirigiendo al menú de: " + u.getRol());
                    abrirMenuSegunRol(u.getRol());
                }
            } else {
                JOptionPane.showMessageDialog(view, " Usuario o contraseña incorrectos");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, " Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void abrirMenuSegunRol(String rol) {
        switch (rol) {
            case "admin":
                new MenuAdminView().setVisible(true);
                break;
            case "profesor":
                new MenuProfesorView().setVisible(true);
                break;
            case "estudiante":
                new MenuEstudianteView().setVisible(true);
                break;
            default:
                JOptionPane.showMessageDialog(null, " Rol no reconocido.");
        }
    }
}