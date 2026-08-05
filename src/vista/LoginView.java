package vista;

import controlador.LoginController;
import dao.ConexionDB;
import dao.UsuarioDAO;
import modelo.Usuario;
import util.FuenteUtil;
import util.GeneradorUsuario;
import util.LoggerUtil;
import util.UIUtil;
import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPass;
    private JButton btnLogin;
    private JButton btnOlvidePassword;
    private JButton btnCerrar;
    private LoginController controller;
    private JLabel lblEstadoConexion;
    private Font fuenteEmoji;

    public LoginView() {
        initComponents();
        verificarConexion();
        LoggerUtil.info(" Pantalla de login mostrada");
    }

    private void initComponents() {
        setTitle("📚 Sistema de Gestión Académica");
        setSize(450, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(400, 450));
        setResizable(true);

        fuenteEmoji = FuenteUtil.obtenerFuenteEmoji();

        // ============ PANEL PRINCIPAL ============
        JPanel panelPrincipal = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(44, 62, 80), 0, getHeight(), new Color(52, 152, 219));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panelPrincipal.setLayout(new GridBagLayout());
        setContentPane(panelPrincipal);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        // ============ CARD DE LOGIN ============
        JPanel loginCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(255, 255, 255, 245));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };
        loginCard.setLayout(null);
        loginCard.setOpaque(false);
        loginCard.setPreferredSize(new Dimension(380, 400)); // ✅ AUMENTADO PARA EL BOTÓN
        loginCard.setMinimumSize(new Dimension(340, 370));

        // Logo
        JLabel lblIcono = new JLabel("📚");
        lblIcono.setFont(fuenteEmoji.deriveFont(45f));
        lblIcono.setBounds(160, 10, 60, 50);
        loginCard.add(lblIcono);

        // Título
        JLabel lblTitulo = new JLabel("Sistema de Gestión Académica");
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 16f));
        lblTitulo.setBounds(30, 65, 320, 25);
        lblTitulo.setForeground(new Color(44, 62, 80));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        loginCard.add(lblTitulo);

        JLabel lblSubtitulo = new JLabel("Inicie sesión para continuar");
        lblSubtitulo.setFont(fuenteEmoji.deriveFont(12f));
        lblSubtitulo.setBounds(30, 92, 320, 20);
        lblSubtitulo.setForeground(Color.GRAY);
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        loginCard.add(lblSubtitulo);

        // Usuario
        JLabel lblUsuario = new JLabel("👤 Usuario");
        lblUsuario.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblUsuario.setBounds(25, 130, 100, 20);
        lblUsuario.setForeground(new Color(52, 73, 94));
        loginCard.add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setFont(fuenteEmoji.deriveFont(13f));
        txtUsuario.setBounds(25, 153, 330, 35);
        txtUsuario.setBorder(UIUtil.crearBordeCampo());
        txtUsuario.setBackground(new Color(248, 249, 250));
        loginCard.add(txtUsuario);

        // Contraseña
        JLabel lblPass = new JLabel("🔒 Contraseña");
        lblPass.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblPass.setBounds(25, 200, 100, 20);
        lblPass.setForeground(new Color(52, 73, 94));
        loginCard.add(lblPass);

        txtPass = new JPasswordField();
        txtPass.setFont(fuenteEmoji.deriveFont(13f));
        txtPass.setBounds(25, 223, 330, 35);
        txtPass.setBorder(UIUtil.crearBordeCampo());
        txtPass.setBackground(new Color(248, 249, 250));
        loginCard.add(txtPass);

        // Estado conexión
        lblEstadoConexion = new JLabel("🔄 Verificando conexión...");
        lblEstadoConexion.setFont(fuenteEmoji.deriveFont(10f));
        lblEstadoConexion.setBounds(25, 268, 330, 18);
        lblEstadoConexion.setForeground(Color.GRAY);
        loginCard.add(lblEstadoConexion);

        // Botón Login
        btnLogin = UIUtil.crearBoton("🚀 Iniciar Sesión", new Color(52, 152, 219), fuenteEmoji.deriveFont(Font.BOLD, 13f));
        btnLogin.setBounds(25, 293, 330, 38);
        loginCard.add(btnLogin);

        // Olvidé contraseña
        btnOlvidePassword = new JButton("🔑 Olvidé mi contraseña");
        btnOlvidePassword.setFont(fuenteEmoji.deriveFont(11f));
        btnOlvidePassword.setBounds(115, 335, 180, 20);
        btnOlvidePassword.setForeground(new Color(52, 152, 219));
        btnOlvidePassword.setBorderPainted(false);
        btnOlvidePassword.setContentAreaFilled(false);
        btnOlvidePassword.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnOlvidePassword.setHorizontalAlignment(SwingConstants.CENTER);
        loginCard.add(btnOlvidePassword);

        btnCerrar = UIUtil.crearBoton("❌ Cerrar", new Color(192, 57, 43), fuenteEmoji.deriveFont(Font.BOLD, 12f));
        btnCerrar.setBounds(25, 365, 330, 30);
        btnCerrar.addActionListener(e -> cerrarAplicacion());
        loginCard.add(btnCerrar);

        panelPrincipal.add(loginCard, gbc);

        // ============ FOOTER ============
        JLabel lblFooter = new JLabel("© 2024 - Sistema Académico v2.0");
        lblFooter.setFont(fuenteEmoji.deriveFont(10f));
        lblFooter.setForeground(new Color(200, 200, 200));

        gbc.gridy = 1;
        gbc.weighty = 0;
        gbc.anchor = GridBagConstraints.SOUTH;
        panelPrincipal.add(lblFooter, gbc);

        // ============ ACCIONES ============
        controller = new LoginController(this);

        btnLogin.addActionListener(e -> {
            String usuario = txtUsuario.getText().trim();
            String password = new String(txtPass.getPassword());

            if (usuario.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "⚠️ Por favor, ingrese usuario y contraseña.",
                        "Campos Vacíos",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            controller.autenticar(usuario, password);
        });

        btnOlvidePassword.addActionListener(e -> mostrarDialogoRecuperarPassword());

        getRootPane().setDefaultButton(btnLogin);
        txtUsuario.requestFocus();
    }

    // MÉTODO PARA CERRAR LA APLICACIÓN
    private void cerrarAplicacion() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro que desea salir de la aplicación?",
                "Confirmar Salida",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (confirm == JOptionPane.YES_OPTION) {
            LoggerUtil.info("🚪 Aplicación cerrada por el usuario");
            System.exit(0);
        }
    }

    private void verificarConexion() {
        new Thread(() -> {
            try {
                java.sql.Connection conn = ConexionDB.getConnection();
                if (conn != null && !conn.isClosed()) {
                    lblEstadoConexion.setText("✅ Conexión establecida");
                    lblEstadoConexion.setForeground(new Color(46, 204, 113));
                    conn.close();
                    LoggerUtil.info("Conexión a base de datos establecida");
                }
            } catch (Exception e) {
                lblEstadoConexion.setText("❌ Error de conexión");
                lblEstadoConexion.setForeground(new Color(231, 76, 60));
                LoggerUtil.error("❌ Error de conexión a base de datos", e);
            }
        }).start();
    }

    private void mostrarDialogoRecuperarPassword() {
        JDialog dialog = new JDialog(this, "🔑 Recuperar Contraseña", true);
        dialog.setSize(450, 420);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(245, 245, 250));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };
        panel.setLayout(null);
        panel.setBackground(new Color(245, 245, 250));
        dialog.setContentPane(panel);

        JLabel lblTitulo = new JLabel("🔑 Recuperar Contraseña");
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 16f));
        lblTitulo.setBounds(60, 20, 330, 30);
        lblTitulo.setForeground(new Color(52, 73, 94));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(lblTitulo);

        JLabel lblInfo = new JLabel("Ingrese su usuario y responda la pregunta de seguridad");
        lblInfo.setFont(fuenteEmoji.deriveFont(11f));
        lblInfo.setBounds(20, 55, 410, 20);
        lblInfo.setForeground(Color.GRAY);
        lblInfo.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(lblInfo);

        JLabel lblUsuario = new JLabel("👤 Usuario:");
        lblUsuario.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblUsuario.setBounds(25, 90, 80, 25);
        panel.add(lblUsuario);

        JTextField txtUsuarioRec = new JTextField();
        txtUsuarioRec.setFont(fuenteEmoji.deriveFont(13f));
        txtUsuarioRec.setBounds(110, 88, 180, 30);
        txtUsuarioRec.setBorder(UIUtil.crearBordeCampo());
        panel.add(txtUsuarioRec);

        JButton btnCargarPregunta = UIUtil.crearBoton("📥 Cargar", new Color(52, 152, 219), fuenteEmoji.deriveFont(11f));
        btnCargarPregunta.setBounds(300, 88, 120, 30);
        panel.add(btnCargarPregunta);

        JLabel lblPregunta = new JLabel("❓ Pregunta:");
        lblPregunta.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblPregunta.setBounds(25, 135, 80, 25);
        panel.add(lblPregunta);

        JTextField txtPregunta = new JTextField();
        txtPregunta.setFont(fuenteEmoji.deriveFont(12f));
        txtPregunta.setBounds(110, 133, 310, 30);
        txtPregunta.setEditable(false);
        txtPregunta.setBackground(new Color(240, 240, 240));
        txtPregunta.setBorder(UIUtil.crearBordeCampo());
        panel.add(txtPregunta);

        JLabel lblRespuesta = new JLabel("✏️ Respuesta:");
        lblRespuesta.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblRespuesta.setBounds(25, 180, 80, 25);
        panel.add(lblRespuesta);

        JPasswordField txtRespuesta = new JPasswordField();
        txtRespuesta.setFont(fuenteEmoji.deriveFont(13f));
        txtRespuesta.setBounds(110, 178, 310, 30);
        txtRespuesta.setBorder(UIUtil.crearBordeCampo());
        panel.add(txtRespuesta);

        JButton btnRecuperar = UIUtil.crearBoton("✅ Recuperar", new Color(46, 204, 113), fuenteEmoji.deriveFont(Font.BOLD, 13f));
        btnRecuperar.setBounds(110, 235, 140, 38);
        btnRecuperar.setEnabled(false);
        panel.add(btnRecuperar);

        JButton btnCancelar = UIUtil.crearBoton("❌ Cancelar", new Color(200, 200, 200), fuenteEmoji.deriveFont(13f));
        btnCancelar.setBounds(270, 235, 140, 38);
        panel.add(btnCancelar);

        final Usuario[] usuarioEncontrado = {null};

        btnCargarPregunta.addActionListener(e -> {
            String username = txtUsuarioRec.getText().trim();
            if (username.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "⚠️ Ingrese un nombre de usuario.");
                return;
            }

            try {
                UsuarioDAO dao = new UsuarioDAO();
                Usuario u = dao.buscarPorUsername(username);

                if (u == null) {
                    JOptionPane.showMessageDialog(dialog, "❌ Usuario no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
                    txtPregunta.setText("");
                    btnRecuperar.setEnabled(false);
                    return;
                }

                if (u.getPreguntaSeguridad() == null || u.getPreguntaSeguridad().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog,
                            "⚠️ Este usuario no tiene pregunta de seguridad configurada.\n" +
                                    "Contacte al administrador para recuperar su contraseña",
                            "Sin Pregunta de Seguridad",
                            JOptionPane.WARNING_MESSAGE);
                    txtPregunta.setText("");
                    btnRecuperar.setEnabled(false);
                    return;
                }

                usuarioEncontrado[0] = u;
                txtPregunta.setText(u.getPreguntaSeguridad());
                btnRecuperar.setEnabled(true);
                txtRespuesta.requestFocus();
                LoggerUtil.info(" Pregunta de seguridad cargada para: " + username);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "❌ Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                LoggerUtil.error("X Error al cargar pregunta de seguridad", ex);
            }
        });

        btnRecuperar.addActionListener(e -> {
            String respuesta = new String(txtRespuesta.getPassword()).trim();
            if (respuesta.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "⚠️ Ingrese la respuesta de seguridad.");
                return;
            }
            if (usuarioEncontrado[0] == null) {
                JOptionPane.showMessageDialog(dialog, "⚠️ Primero cargue la pregunta de seguridad.");
                return;
            }
            if (!respuesta.equalsIgnoreCase(usuarioEncontrado[0].getRespuestaSeguridad())) {
                JOptionPane.showMessageDialog(dialog, "❌ Respuesta incorrecta.", "Error", JOptionPane.ERROR_MESSAGE);
                LoggerUtil.warning("X Respuesta de seguridad incorrecta para: " + usuarioEncontrado[0].getNombreUsuario());
                return;
            }

            try {
                String nuevaPassword = GeneradorUsuario.generarContrasena();
                UsuarioDAO dao = new UsuarioDAO();
                dao.cambiarContrasena(usuarioEncontrado[0].getIdUsuario(), nuevaPassword);

                JOptionPane.showMessageDialog(dialog,
                        "✅ ¡Contraseña recuperada exitosamente!\n\n" +
                                "🔑 Nueva contraseña: " + nuevaPassword + "\n\n" +
                                "⚠️ Por favor, cambia esta contraseña al iniciar sesión.",
                        "Contraseña Recuperada",
                        JOptionPane.INFORMATION_MESSAGE);

                LoggerUtil.info(" Contraseña recuperada para: " + usuarioEncontrado[0].getNombreUsuario());
                dialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "❌ Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                LoggerUtil.error("X Error al recuperar contraseña", ex);
            }
        });

        btnCancelar.addActionListener(e -> dialog.dispose());
        txtUsuarioRec.addActionListener(e -> btnCargarPregunta.doClick());
        txtRespuesta.addActionListener(e -> btnRecuperar.doClick());

        dialog.setVisible(true);
    }
}