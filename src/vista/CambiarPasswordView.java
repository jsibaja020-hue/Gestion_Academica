package vista;

import controlador.SesionController;
import dao.UsuarioDAO;
import modelo.Usuario;
import util.FuenteUtil;
import util.LoggerUtil;
import util.UIUtil;
import javax.swing.*;
import java.awt.*;

public class CambiarPasswordView extends JDialog {
    private JPasswordField txtPasswordActual;
    private JPasswordField txtPasswordNuevo;
    private JPasswordField txtPasswordConfirmar;
    private JLabel lblEstadoActual;
    private JLabel lblRequerimientos;
    private boolean esObligatorio;
    private boolean cambioExitoso = false;
    private Font fuenteEmoji;
    private JButton btnCancelar;

    public CambiarPasswordView() {
        this(false);
    }

    public CambiarPasswordView(boolean esObligatorio) {
        this.esObligatorio = esObligatorio;
        fuenteEmoji = FuenteUtil.obtenerFuenteEmoji();
        initComponents();
        verificarEstadoContrasena();
        if (esObligatorio) {
            setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        }
        LoggerUtil.info(" Ventana de cambio de contraseña abierta" + (esObligatorio ? " (obligatorio)" : ""));
    }

    private void initComponents() {
        setTitle(esObligatorio ? " CAMBIO OBLIGATORIO DE CONTRASEÑA" : " Cambiar Contraseña");
        setSize(520, 420);
        setLocationRelativeTo(null);
        setModal(true);
        setResizable(false);
        getContentPane().setBackground(new Color(245, 245, 250));

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(245, 245, 250));
        setContentPane(panel);

        JPanel panelTitulo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(52, 73, 94), getWidth(), 0, new Color(41, 128, 185));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            }
        };
        panelTitulo.setBounds(20, 10, 480, 45);
        panelTitulo.setOpaque(false);
        panelTitulo.setLayout(new BorderLayout());
        panel.add(panelTitulo);

        JLabel lblTitulo = new JLabel(esObligatorio ? " CAMBIO OBLIGATORIO" : " CAMBIAR CONTRASEÑA");
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 16f));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelTitulo.add(lblTitulo, BorderLayout.CENTER);

        int yOffset = 0;
        if (esObligatorio) {
            JLabel lblAdvertencia = new JLabel(" DEBES CAMBIAR TU CONTRASEÑA PARA CONTINUAR");
            lblAdvertencia.setBounds(60, 65, 400, 25);
            lblAdvertencia.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
            lblAdvertencia.setForeground(new Color(231, 76, 60));
            lblAdvertencia.setHorizontalAlignment(SwingConstants.CENTER);
            panel.add(lblAdvertencia);
            yOffset = 35;
        }

        lblEstadoActual = new JLabel(" Estado actual: ");
        lblEstadoActual.setBounds(30, 70 + yOffset, 460, 25);
        lblEstadoActual.setFont(fuenteEmoji.deriveFont(12f));
        panel.add(lblEstadoActual);

        int yBase = 110 + yOffset;
        int labelWidth = 150;
        int campoX = 160;
        int campoWidth = 300;
        int separacion = 50;

        JLabel lblActual = new JLabel(" Contraseña Actual:");
        lblActual.setBounds(30, yBase, labelWidth, 25);
        lblActual.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblActual.setForeground(new Color(52, 73, 94));
        panel.add(lblActual);

        txtPasswordActual = new JPasswordField();
        txtPasswordActual.setBounds(campoX, yBase, campoWidth, 32);
        txtPasswordActual.setFont(fuenteEmoji.deriveFont(12f));
        txtPasswordActual.setBorder(UIUtil.crearBordeCampo());
        panel.add(txtPasswordActual);

        yBase += separacion;

        JLabel lblNuevo = new JLabel(" Nueva Contraseña:");
        lblNuevo.setBounds(30, yBase, labelWidth, 25);
        lblNuevo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblNuevo.setForeground(new Color(52, 73, 94));
        panel.add(lblNuevo);

        txtPasswordNuevo = new JPasswordField();
        txtPasswordNuevo.setBounds(campoX, yBase, campoWidth, 32);
        txtPasswordNuevo.setFont(fuenteEmoji.deriveFont(12f));
        txtPasswordNuevo.setBorder(UIUtil.crearBordeCampo());
        txtPasswordNuevo.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { verificarRequerimientos(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { verificarRequerimientos(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { verificarRequerimientos(); }
        });
        panel.add(txtPasswordNuevo);

        yBase += separacion;

        JLabel lblConfirmar = new JLabel(" Confirmar Contraseña:");
        lblConfirmar.setBounds(30, yBase, labelWidth, 25);
        lblConfirmar.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblConfirmar.setForeground(new Color(52, 73, 94));
        panel.add(lblConfirmar);

        txtPasswordConfirmar = new JPasswordField();
        txtPasswordConfirmar.setBounds(campoX, yBase, campoWidth, 32);
        txtPasswordConfirmar.setFont(fuenteEmoji.deriveFont(12f));
        txtPasswordConfirmar.setBorder(UIUtil.crearBordeCampo());
        txtPasswordConfirmar.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { verificarRequerimientos(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { verificarRequerimientos(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { verificarRequerimientos(); }
        });
        panel.add(txtPasswordConfirmar);

        yBase += 35;

        lblRequerimientos = new JLabel(" Ingresa y confirma tu nueva contraseña");
        lblRequerimientos.setBounds(campoX, yBase, 250, 20);
        lblRequerimientos.setFont(fuenteEmoji.deriveFont(11f));
        lblRequerimientos.setForeground(Color.GRAY);
        panel.add(lblRequerimientos);

        yBase += 45;

        JButton btnGuardar = UIUtil.crearBoton(" Cambiar Contraseña", new Color(52, 152, 219), fuenteEmoji.deriveFont(Font.BOLD, 13f));
        btnGuardar.setBounds(120, yBase, 170, 42);
        panel.add(btnGuardar);

        btnCancelar = UIUtil.crearBoton(" Cancelar", new Color(200, 200, 200), fuenteEmoji.deriveFont(13f));
        btnCancelar.setBounds(310, yBase, 130, 42);
        panel.add(btnCancelar);

        if (esObligatorio) {
            JLabel lblInfo = new JLabel(" Debes cambiar tu contraseña para continuar");
            lblInfo.setBounds(130, yBase + 55, 350, 20);
            lblInfo.setFont(fuenteEmoji.deriveFont(Font.ITALIC, 11f));
            lblInfo.setForeground(new Color(231, 76, 60));
            panel.add(lblInfo);
        }

        btnGuardar.addActionListener(e -> cambiarPassword());
        btnCancelar.addActionListener(e -> {
            if (esObligatorio) {
                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        " Si cancelas, deberás iniciar sesión nuevamente.\n\n" +
                                "¿Estás seguro de que deseas cancelar el cambio de contraseña?",
                        "Confirmar Cancelación",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    SesionController.cerrarSesion();
                    LoggerUtil.info("Usuario canceló cambio de contraseña obligatorio");
                    dispose();
                    new LoginView().setVisible(true);
                }
            } else {
                dispose();
            }
        });
        setVisible(true);
    }

    private void verificarEstadoContrasena() {
        try {
            Usuario usuario = SesionController.getUsuarioActual();
            if (usuario == null) {
                lblEstadoActual.setText(" Estado actual: No hay sesión activa");
                return;
            }
            if (usuario.isPrimerAcceso()) {
                lblEstadoActual.setText(" Estado actual: Contraseña temporal (debes cambiar)");
                lblEstadoActual.setForeground(new Color(231, 76, 60));
            } else {
                lblEstadoActual.setText(" Estado actual: Contraseña segura");
                lblEstadoActual.setForeground(new Color(46, 204, 113));
            }
        } catch (Exception e) {
            lblEstadoActual.setText(" Estado actual: Desconocido");
            LoggerUtil.error("Error al verificar estado de contraseña", e);
        }
    }

    private void verificarRequerimientos() {
        String nuevo = new String(txtPasswordNuevo.getPassword());
        String confirmar = new String(txtPasswordConfirmar.getPassword());

        if (nuevo.isEmpty()) {
            lblRequerimientos.setText(" Ingresa tu nueva contraseña");
            lblRequerimientos.setForeground(Color.GRAY);
            return;
        }

        if (!confirmar.isEmpty() && !nuevo.equals(confirmar)) {
            lblRequerimientos.setText(" Las contraseñas no coinciden");
            lblRequerimientos.setForeground(new Color(231, 76, 60));
            return;
        }

        if (!confirmar.isEmpty() && nuevo.equals(confirmar)) {
            lblRequerimientos.setText(" Las contraseñas coinciden");
            lblRequerimientos.setForeground(new Color(46, 204, 113));
            return;
        }

        lblRequerimientos.setText(" Confirma tu nueva contraseña");
        lblRequerimientos.setForeground(Color.GRAY);
    }

    private void cambiarPassword() {
        String actual = new String(txtPasswordActual.getPassword());
        String nuevo = new String(txtPasswordNuevo.getPassword());
        String confirmar = new String(txtPasswordConfirmar.getPassword());

        if (actual.isEmpty() || nuevo.isEmpty() || confirmar.isEmpty()) {
            JOptionPane.showMessageDialog(this, " Todos los campos son obligatorios.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!nuevo.equals(confirmar)) {
            JOptionPane.showMessageDialog(this, "X Las contraseñas no coinciden.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (nuevo.equals(actual)) {
            JOptionPane.showMessageDialog(this, "X La nueva contraseña no puede ser igual a la actual.", "Error", JOptionPane.WARNING_MESSAGE);
            txtPasswordNuevo.requestFocus();
            return;
        }

        try {
            Usuario usuario = SesionController.getUsuarioActual();
            if (usuario == null) {
                JOptionPane.showMessageDialog(this, "X No hay sesión activa.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            UsuarioDAO dao = new UsuarioDAO();
            Usuario autenticado = dao.autenticar(usuario.getNombreUsuario(), actual);

            if (autenticado == null) {
                JOptionPane.showMessageDialog(this, "X La contraseña actual es incorrecta.", "Error", JOptionPane.ERROR_MESSAGE);
                txtPasswordActual.requestFocus();
                txtPasswordActual.selectAll();
                return;
            }

            dao.cambiarContrasena(usuario.getIdUsuario(), nuevo);

            Usuario usuarioActualizado = dao.buscarPorUsername(usuario.getNombreUsuario());
            if (usuarioActualizado != null) {
                SesionController.iniciarSesion(usuarioActualizado);
            }

            JOptionPane.showMessageDialog(this, " Contraseña cambiada exitosamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            LoggerUtil.infoUsuario(usuario.getNombreUsuario(), "Cambió su contraseña");
            cambioExitoso = true;
            dispose();

            if (esObligatorio) {
                SwingUtilities.invokeLater(() -> {
                    String rol = SesionController.getUsuarioActual().getRol();
                    abrirMenuSegunRol(rol);
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "X Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            LoggerUtil.error("Error al cambiar contraseña", ex);
        }
    }

    private void abrirMenuSegunRol(String rol) {
        for (Window w : Window.getWindows()) {
            if (w instanceof LoginView) {
                w.dispose();
            }
        }
        switch (rol) {
            case "admin": new MenuAdminView().setVisible(true); break;
            case "profesor": new MenuProfesorView().setVisible(true); break;
            case "estudiante": new MenuEstudianteView().setVisible(true); break;
            default: new LoginView().setVisible(true);
        }
    }

    @Override
    public void dispose() {
        if (esObligatorio && !cambioExitoso) {
            return;
        }
        super.dispose();
    }
}