package vista;

import util.FuenteUtil;
import util.LoggerUtil;
import util.UIUtil;
import javax.swing.*;
import java.awt.*;

public abstract class VentanaBase extends JFrame {

    protected JPanel panelPrincipal;
    protected Font fuenteEmoji;
    protected String nombreUsuario;
    protected JLabel lblCargando;
    protected JLabel lblCantidad;
    protected JButton btnRefrescar;

    public VentanaBase(String titulo, int ancho, int alto) {
        setTitle(titulo);
        setSize(ancho, alto);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(500, 400));
        setResizable(true);

        fuenteEmoji = FuenteUtil.obtenerFuenteEmoji(13f);

        panelPrincipal = new JPanel(new BorderLayout(8, 8));
        panelPrincipal.setBackground(new Color(240, 248, 255));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setContentPane(panelPrincipal);

        LoggerUtil.debug(" Ventana abierta: " + titulo);
    }

    protected JPanel crearPanelTitulo(String texto, Color color) {
        return UIUtil.crearPanelTitulo(texto, color);
    }

    protected JButton crearBoton(String texto, Color color) {
        return UIUtil.crearBoton(texto, color);
    }

    protected JButton crearBotonGrande(String texto, Color color) {
        return UIUtil.crearBotonGrande(texto, color);
    }

    protected JPanel crearPanelBusqueda(String titulo) {
        return UIUtil.crearPanelBusqueda(titulo);
    }

    protected JScrollPane crearScrollPane(Component componente) {
        return UIUtil.crearScrollPane(componente);
    }

    protected JPanel crearStatPanel(String icono, String titulo, String valor) {
        return UIUtil.crearStatPanel(icono, titulo, valor);
    }

    // ✅ MÉTODOS PARA INDICADORES
    protected void mostrarCargando() {
        if (lblCargando != null) {
            lblCargando.setText("⏳ Cargando...");
            lblCargando.setForeground(new Color(52, 152, 219));
        }
        if (btnRefrescar != null) {
            btnRefrescar.setEnabled(false);
        }
    }

    protected void mostrarCargado(int registros) {
        if (lblCargando != null) {
            lblCargando.setText("✅ Cargado");
            lblCargando.setForeground(new Color(46, 204, 113));
        }
        if (lblCantidad != null) {
            lblCantidad.setText("📊 " + registros + " registros");
        }
        if (btnRefrescar != null) {
            btnRefrescar.setEnabled(true);
        }
    }

    protected void mostrarErrorCarga(String mensaje) {
        if (lblCargando != null) {
            lblCargando.setText("❌ Error");
            lblCargando.setForeground(new Color(231, 76, 60));
        }
        if (btnRefrescar != null) {
            btnRefrescar.setEnabled(true);
        }
    }

    // ============ MÉTODOS DE MENSAJES ============

    protected void mostrarError(String mensaje) {
        LoggerUtil.error(mensaje);
        JOptionPane.showMessageDialog(this,
                "❌ " + mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }

    protected void mostrarExito(String mensaje) {
        LoggerUtil.info("✅ " + mensaje);
        JOptionPane.showMessageDialog(this,
                "✅ " + mensaje,
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
    }

    protected void mostrarAdvertencia(String mensaje) {
        LoggerUtil.warning("⚠️ " + mensaje);
        JOptionPane.showMessageDialog(this,
                "⚠️ " + mensaje,
                "Advertencia",
                JOptionPane.WARNING_MESSAGE);
    }

    protected void mostrarInformacion(String mensaje) {
        LoggerUtil.info("ℹ️ " + mensaje);
        JOptionPane.showMessageDialog(this,
                "ℹ️ " + mensaje,
                "Información",
                JOptionPane.INFORMATION_MESSAGE);
    }

    protected int mostrarConfirmacion(String mensaje) {
        return JOptionPane.showConfirmDialog(this,
                mensaje,
                "Confirmar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
    }

    protected void cerrarSesion() {
        int confirm = mostrarConfirmacion("¿Está seguro que desea cerrar sesión?");
        if (confirm == JOptionPane.YES_OPTION) {
            controlador.SesionController.cerrarSesion();
            LoggerUtil.infoUsuario(nombreUsuario != null ? nombreUsuario : "Desconocido", "Cerró sesión");
            dispose();
            new LoginView().setVisible(true);
        }
    }

    @Override
    public void dispose() {
        LoggerUtil.debug(" Ventana cerrada: " + getTitle());
        super.dispose();
    }
}