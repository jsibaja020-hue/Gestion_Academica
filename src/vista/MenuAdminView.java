package vista;

import controlador.SesionController;
import dao.*;
import modelo.Usuario;
import util.LoggerUtil;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MenuAdminView extends JFrame {
    private Font fuenteEmoji;
    private JLabel lblUsuarioNombre;
    private JLabel lblFechaHora;
    private Timer timer;

    private JLabel lblTotalEstudiantes;
    private JLabel lblTotalProfesores;
    private JLabel lblTotalCursos;
    private JLabel lblTotalMatriculas;
    private JLabel lblTotalCalificaciones;
    private JLabel lblTotalUsuarios;

    public MenuAdminView() {
        fuenteEmoji = util.FuenteUtil.obtenerFuenteEmoji();
        setTitle("Sistema de Gestión Académica - Administrador");
        setSize(1000, 750);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(700, 600));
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
                GradientPaint gp = new GradientPaint(0, 0, new Color(44, 62, 80), getWidth(), 0, new Color(192, 57, 43));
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

        JLabel lblTitulo = new JLabel("👑 Sistema de Gestión Académica");
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 20f));
        lblTitulo.setForeground(Color.WHITE);
        infoIzquierdo.add(lblTitulo);

        JLabel lblSubTitulo = new JLabel("📋 Panel de Administración");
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

        lblFechaHora = new JLabel("");
        lblFechaHora.setFont(fuenteEmoji.deriveFont(12f));
        lblFechaHora.setForeground(new Color(200, 220, 240));
        panelUsuarioFecha.add(lblFechaHora);

        infoIzquierdo.add(panelUsuarioFecha);

        headerPanel.add(infoIzquierdo, BorderLayout.CENTER);

        JLabel lblAvatar = new JLabel("👑");
        lblAvatar.setFont(fuenteEmoji.deriveFont(45f));
        lblAvatar.setForeground(Color.WHITE);
        headerPanel.add(lblAvatar, BorderLayout.EAST);

        panelPrincipal.add(headerPanel);

        JPanel panelContadores = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelContadores.setOpaque(false);
        panelContadores.setBorder(new EmptyBorder(10, 5, 10, 5));
        panelContadores.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        panelContadores.add(crearContador("👨‍🎓", "Estudiantes", "0", new Color(52, 152, 219)));
        panelContadores.add(crearContador("👨‍🏫", "Profesores", "0", new Color(46, 204, 113)));
        panelContadores.add(crearContador("📚", "Cursos", "0", new Color(241, 196, 15)));
        panelContadores.add(crearContador("📝", "Matrículas", "0", new Color(155, 89, 182)));
        panelContadores.add(crearContador("📊", "Calificaciones", "0", new Color(231, 76, 60)));
        panelContadores.add(crearContador("👤", "Usuarios", "0", new Color(52, 73, 94)));

        panelPrincipal.add(panelContadores);

        JSeparator separador = new JSeparator();
        separador.setForeground(new Color(200, 200, 200));
        separador.setMaximumSize(new Dimension(Integer.MAX_VALUE, 2));
        panelPrincipal.add(separador);

        JPanel panelBotones = new JPanel(new GridLayout(2, 3, 15, 15));
        panelBotones.setOpaque(false);
        panelBotones.setBorder(new EmptyBorder(20, 30, 20, 30));
        panelBotones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        String[][] botones = {
                {"👨‍🎓 Gestionar Estudiantes", "#2980B9"},
                {"👨‍🏫 Gestionar Profesores", "#27AE60"},
                {"📚 Gestionar Cursos", "#F39C12"},
                {"📝 Gestionar Matrículas", "#8E44AD"},
                {"📊 Gestionar Calificaciones", "#E74C3C"},
                {"📊 Reportes", "#1ABC9C"}
        };

        Color[] colores = {
                new Color(52, 152, 219),
                new Color(46, 204, 113),
                new Color(241, 196, 15),
                new Color(155, 89, 182),
                new Color(231, 76, 60),
                new Color(22, 160, 133)
        };

        for (int i = 0; i < botones.length; i++) {
            JButton btn = crearBoton(botones[i][0], colores[i]);
            switch (i) {
                case 0: btn.addActionListener(e -> new EstudianteView().setVisible(true)); break;
                case 1: btn.addActionListener(e -> new ProfesorView().setVisible(true)); break;
                case 2: btn.addActionListener(e -> new CursoView().setVisible(true)); break;
                case 3: btn.addActionListener(e -> new MatriculaView().setVisible(true)); break;
                case 4: btn.addActionListener(e -> new CalificacionView().setVisible(true)); break;
                case 5: btn.addActionListener(e -> new ReporteView().setVisible(true)); break;
            }
            panelBotones.add(btn);
        }

        panelPrincipal.add(panelBotones);

        JPanel panelFooter = new JPanel(new BorderLayout(10, 5));
        panelFooter.setOpaque(false);
        panelFooter.setBorder(new EmptyBorder(10, 0, 5, 0));
        panelFooter.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));

        JLabel lblFooter = new JLabel("© 2024 - Sistema de Gestión Académica v2.0");
        lblFooter.setFont(fuenteEmoji.deriveFont(11f));
        lblFooter.setForeground(Color.GRAY);
        panelFooter.add(lblFooter, BorderLayout.WEST);

        JButton btnSalir = crearBoton("🚪 Cerrar Sesión", new Color(192, 57, 43));
        btnSalir.setFont(fuenteEmoji.deriveFont(Font.BOLD, 14f));
        btnSalir.setPreferredSize(new Dimension(180, 40));
        btnSalir.addActionListener(e -> cerrarSesion());
        panelFooter.add(btnSalir, BorderLayout.EAST);

        panelPrincipal.add(panelFooter);

        cargarDatosUsuario();
        cargarContadores();
        iniciarReloj();

        Usuario usuario = SesionController.getUsuarioActual();
        String nombre = usuario != null ? usuario.getNombreUsuario() : "Admin";
        LoggerUtil.infoUsuario(nombre, "Ingresó al panel de administración");
    }


    private JPanel crearContador(String icono, String titulo, String valor, Color color) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 3, 2));
        panel.setOpaque(false);

        JLabel lblIcono = new JLabel(icono);
        lblIcono.setFont(fuenteEmoji.deriveFont(16f));
        panel.add(lblIcono);

        JLabel lblTitulo = new JLabel(titulo + ":");
        lblTitulo.setFont(fuenteEmoji.deriveFont(11f));
        lblTitulo.setForeground(Color.GRAY);
        panel.add(lblTitulo);

        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(fuenteEmoji.deriveFont(Font.BOLD, 14f));
        lblValor.setForeground(color);
        panel.add(lblValor);

        if (titulo.equals("Estudiantes")) lblTotalEstudiantes = lblValor;
        else if (titulo.equals("Profesores")) lblTotalProfesores = lblValor;
        else if (titulo.equals("Cursos")) lblTotalCursos = lblValor;
        else if (titulo.equals("Matrículas")) lblTotalMatriculas = lblValor;
        else if (titulo.equals("Calificaciones")) lblTotalCalificaciones = lblValor;
        else if (titulo.equals("Usuarios")) lblTotalUsuarios = lblValor;

        return panel;
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        boton.setBackground(color);
        boton.setForeground(Color.BLACK);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.darker(), 1),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        Color hover = color.brighter();
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                boton.setBackground(hover);
                boton.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(hover, 2),
                        BorderFactory.createEmptyBorder(10, 15, 10, 15)
                ));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                boton.setBackground(color);
                boton.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(color.darker(), 1),
                        BorderFactory.createEmptyBorder(10, 15, 10, 15)
                ));
            }
        });

        return boton;
    }

    // ============================================================
    // CARGAR CONTADORES
    // ============================================================
    private void cargarContadores() {
        try {
            EstudianteDAO estudianteDao = new EstudianteDAO();
            ProfesorDAO profesorDao = new ProfesorDAO();
            CursoDAO cursoDao = new CursoDAO();
            MatriculaDAO matriculaDao = new MatriculaDAO();
            CalificacionDAO calificacionDao = new CalificacionDAO();
            UsuarioDAO usuarioDao = new UsuarioDAO();

            int totalEstudiantes = estudianteDao.listarTodos().size();
            int totalProfesores = profesorDao.listarTodos().size();
            int totalCursos = cursoDao.listarTodos().size();
            int totalMatriculas = matriculaDao.listarTodas().size();
            int totalCalificaciones = calificacionDao.listarTodas().size();
            int totalUsuarios = usuarioDao.listarTodos().size();

            if (lblTotalEstudiantes != null) lblTotalEstudiantes.setText(String.valueOf(totalEstudiantes));
            if (lblTotalProfesores != null) lblTotalProfesores.setText(String.valueOf(totalProfesores));
            if (lblTotalCursos != null) lblTotalCursos.setText(String.valueOf(totalCursos));
            if (lblTotalMatriculas != null) lblTotalMatriculas.setText(String.valueOf(totalMatriculas));
            if (lblTotalCalificaciones != null) lblTotalCalificaciones.setText(String.valueOf(totalCalificaciones));
            if (lblTotalUsuarios != null) lblTotalUsuarios.setText(String.valueOf(totalUsuarios));

        } catch (Exception e) {
            LoggerUtil.error("❌ Error al cargar contadores", e);
        }
    }

    // ============================================================
    // CARGAR DATOS USUARIO
    // ============================================================
    private void cargarDatosUsuario() {
        Usuario usuario = SesionController.getUsuarioActual();
        if (usuario != null) {
            lblUsuarioNombre.setText("👤 " + usuario.getNombreUsuario());
        }
    }

    // ============================================================
    // RELOJ
    // ============================================================
    private void iniciarReloj() {
        timer = new Timer(1000, e -> {
            SimpleDateFormat sdf = new SimpleDateFormat("📅 dd/MM/yyyy 🕐 HH:mm:ss");
            lblFechaHora.setText(sdf.format(new Date()));
        });
        timer.start();
    }

    // ============================================================
    // CERRAR SESIÓN
    // ============================================================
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

    @Override
    public void dispose() {
        if (timer != null) timer.stop();
        super.dispose();
    }
}