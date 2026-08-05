package vista;

import controlador.SesionController;
import dao.EstudianteDAO;
import modelo.Estudiante;
import modelo.Usuario;
import util.LoggerUtil;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MenuEstudianteView extends JFrame {
    private Font fuenteEmoji;
    private JLabel lblUsuarioNombre;
    private JLabel lblCarnet;

    public MenuEstudianteView() {
        fuenteEmoji = util.FuenteUtil.obtenerFuenteEmoji();
        setTitle("Sistema de Gestión Académica - Estudiante");
        setSize(650, 700);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(550, 600));
        setResizable(true);


        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBackground(new Color(240, 248, 255));
        panelPrincipal.setBorder(new EmptyBorder(15, 20, 15, 20));
        setContentPane(panelPrincipal);

        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(44, 62, 80), getWidth(), 0, new Color(52, 152, 219));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };
        headerPanel.setLayout(new BorderLayout(10, 5));
        headerPanel.setOpaque(false);
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        headerPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
        headerPanel.setPreferredSize(new Dimension(0, 110));

        JPanel infoIzquierdo = new JPanel(new GridLayout(3, 1, 0, 2));
        infoIzquierdo.setOpaque(false);

        JLabel lblTitulo = new JLabel("👨‍🎓 Sistema de Gestión Académica");
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 20f));
        lblTitulo.setForeground(Color.WHITE);
        infoIzquierdo.add(lblTitulo);

        JLabel lblSubTitulo = new JLabel("📋 Panel del Estudiante");
        lblSubTitulo.setFont(fuenteEmoji.deriveFont(Font.PLAIN, 13f));
        lblSubTitulo.setForeground(new Color(200, 220, 240));
        infoIzquierdo.add(lblSubTitulo);

        JPanel panelUsuarioFecha = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelUsuarioFecha.setOpaque(false);

        lblUsuarioNombre = new JLabel("");
        lblUsuarioNombre.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        lblUsuarioNombre.setForeground(new Color(200, 220, 240));
        panelUsuarioFecha.add(lblUsuarioNombre);

        JLabel lblSeparador = new JLabel("  |  ");
        lblSeparador.setFont(fuenteEmoji.deriveFont(13f));
        lblSeparador.setForeground(new Color(200, 220, 240));
        panelUsuarioFecha.add(lblSeparador);

        lblCarnet = new JLabel("");
        lblCarnet.setFont(fuenteEmoji.deriveFont(12f));
        lblCarnet.setForeground(new Color(200, 220, 240));
        panelUsuarioFecha.add(lblCarnet);

        infoIzquierdo.add(panelUsuarioFecha);

        headerPanel.add(infoIzquierdo, BorderLayout.CENTER);

        JLabel lblAvatar = new JLabel("👨‍🎓");
        lblAvatar.setFont(fuenteEmoji.deriveFont(45f));
        lblAvatar.setForeground(Color.WHITE);
        headerPanel.add(lblAvatar, BorderLayout.EAST);

        panelPrincipal.add(headerPanel);

        JSeparator separador = new JSeparator();
        separador.setForeground(new Color(200, 200, 200));
        separador.setMaximumSize(new Dimension(Integer.MAX_VALUE, 2));
        panelPrincipal.add(separador);

        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 15, 15));
        panelBotones.setOpaque(false);
        panelBotones.setBorder(new EmptyBorder(20, 40, 20, 40));
        panelBotones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 350));

        String[][] botones = {
                {"📚 Mis Cursos Matriculados", "#2980B9"},
                {"📊 Mis Calificaciones", "#27AE60"},
                {"🔑 Cambiar Contraseña", "#8E44AD"},
                {"🔒 Configurar Seguridad", "#2C3E50"}
        };

        Color[] colores = {
                new Color(52, 152, 219),
                new Color(46, 204, 113),
                new Color(155, 89, 182),
                new Color(52, 73, 94)
        };

        JButton btnMisCursos = crearBoton(botones[0][0], colores[0]);
        btnMisCursos.addActionListener(e -> new MisCursosView().setVisible(true));
        panelBotones.add(btnMisCursos);

        JButton btnMisNotas = crearBoton(botones[1][0], colores[1]);
        btnMisNotas.addActionListener(e -> new MisCalificacionesView().setVisible(true));
        panelBotones.add(btnMisNotas);

        JButton btnCambiarPassword = crearBoton(botones[2][0], colores[2]);
        btnCambiarPassword.addActionListener(e -> new CambiarPasswordView().setVisible(true));
        panelBotones.add(btnCambiarPassword);

        JButton btnConfigurarSeguridad = crearBoton(botones[3][0], colores[3]);
        btnConfigurarSeguridad.addActionListener(e -> new SeguridadView().setVisible(true));
        panelBotones.add(btnConfigurarSeguridad);

        panelPrincipal.add(panelBotones);

        JPanel panelFooter = new JPanel(new BorderLayout(10, 5));
        panelFooter.setOpaque(false);
        panelFooter.setBorder(new EmptyBorder(10, 0, 5, 0));
        panelFooter.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));

        JLabel lblFooter = new JLabel("© 2024 - Sistema de Gestión Académica v2.0");
        lblFooter.setFont(fuenteEmoji.deriveFont(10f));
        lblFooter.setForeground(Color.GRAY);
        panelFooter.add(lblFooter, BorderLayout.WEST);

        JButton btnSalir = crearBoton("🚪 Cerrar Sesión", new Color(192, 57, 43));
        btnSalir.setPreferredSize(new Dimension(180, 40));
        btnSalir.addActionListener(e -> cerrarSesion());
        panelFooter.add(btnSalir, BorderLayout.EAST);

        panelPrincipal.add(panelFooter);

        cargarDatosUsuario();

        Usuario usuario = SesionController.getUsuarioActual();
        String nombre = usuario != null ? usuario.getNombreUsuario() : "Estudiante";
        LoggerUtil.infoUsuario(nombre, "Ingresó al panel de estudiante");
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        boton.setBackground(color);
        boton.setForeground(Color.BLACK);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.darker(), 1),
                BorderFactory.createEmptyBorder(12, 20, 12, 20)
        ));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setPreferredSize(new Dimension(0, 50));

        Color hover = color.brighter();
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                boton.setBackground(hover);
                boton.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(hover, 2),
                        BorderFactory.createEmptyBorder(12, 20, 12, 20)
                ));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                boton.setBackground(color);
                boton.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(color.darker(), 1),
                        BorderFactory.createEmptyBorder(12, 20, 12, 20)
                ));
            }
        });

        return boton;
    }

    private void cargarDatosUsuario() {
        try {
            Usuario usuario = SesionController.getUsuarioActual();
            if (usuario != null) {
                lblUsuarioNombre.setText("👤 " + usuario.getNombreUsuario());

                EstudianteDAO estudianteDao = new EstudianteDAO();
                Estudiante estudiante = estudianteDao.buscarPorId(usuario.getIdPersona());
                if (estudiante != null) {
                    lblCarnet.setText("🆔 " + estudiante.getCarnet());
                } else {
                    lblCarnet.setText("🆔 Sin carnet");
                }
            }
        } catch (Exception e) {
            LoggerUtil.error("Error al cargar datos del estudiante", e);
        }
    }

    private void cerrarSesion() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro que desea cerrar sesión?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (confirm == JOptionPane.YES_OPTION) {
            SesionController.cerrarSesion();
            dispose();
            new LoginView().setVisible(true);
        }
    }
}