package vista;

import controlador.SesionController;
import dao.CursoDAO;
import dao.ProfesorDAO;
import modelo.Curso;
import modelo.Profesor;
import modelo.Usuario;
import util.LoggerUtil;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class MenuProfesorView extends JFrame {
    private Font fuenteEmoji;
    private JLabel lblUsuarioNombre;
    private JLabel lblEspecialidad;
    private JComboBox<Curso> comboCursos;
    private JLabel lblCursosAsignados;

    public MenuProfesorView() {
        fuenteEmoji = util.FuenteUtil.obtenerFuenteEmoji();
        setTitle("Sistema de Gestión Académica - Profesor");
        setSize(650, 800); // ✅ AUMENTADO PARA EL NUEVO BOTÓN
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(550, 700));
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
                GradientPaint gp = new GradientPaint(0, 0, new Color(44, 62, 80), getWidth(), 0, new Color(46, 204, 113));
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

        JLabel lblTitulo = new JLabel("👨‍🏫 Sistema de Gestión Académica");
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 20f));
        lblTitulo.setForeground(Color.WHITE);
        infoIzquierdo.add(lblTitulo);

        JLabel lblSubTitulo = new JLabel("📋 Panel del Profesor");
        lblSubTitulo.setFont(fuenteEmoji.deriveFont(Font.PLAIN, 13f));
        lblSubTitulo.setForeground(new Color(200, 240, 220));
        infoIzquierdo.add(lblSubTitulo);

        JPanel panelUsuarioFecha = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelUsuarioFecha.setOpaque(false);

        lblUsuarioNombre = new JLabel("");
        lblUsuarioNombre.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        lblUsuarioNombre.setForeground(new Color(200, 240, 220));
        panelUsuarioFecha.add(lblUsuarioNombre);

        JLabel lblSeparador = new JLabel("  |  ");
        lblSeparador.setFont(fuenteEmoji.deriveFont(13f));
        lblSeparador.setForeground(new Color(200, 240, 220));
        panelUsuarioFecha.add(lblSeparador);

        lblEspecialidad = new JLabel("");
        lblEspecialidad.setFont(fuenteEmoji.deriveFont(12f));
        lblEspecialidad.setForeground(new Color(200, 240, 220));
        panelUsuarioFecha.add(lblEspecialidad);

        infoIzquierdo.add(panelUsuarioFecha);

        headerPanel.add(infoIzquierdo, BorderLayout.CENTER);

        JLabel lblAvatar = new JLabel("👨‍🏫");
        lblAvatar.setFont(fuenteEmoji.deriveFont(45f));
        lblAvatar.setForeground(Color.WHITE);
        headerPanel.add(lblAvatar, BorderLayout.EAST);

        panelPrincipal.add(headerPanel);

        JPanel panelCursos = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelCursos.setOpaque(false);
        panelCursos.setBorder(new EmptyBorder(10, 5, 10, 5));
        panelCursos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        lblCursosAsignados = new JLabel("📚 Cursos asignados: 0");
        lblCursosAsignados.setFont(fuenteEmoji.deriveFont(Font.BOLD, 14f));
        lblCursosAsignados.setForeground(new Color(52, 73, 94));
        panelCursos.add(lblCursosAsignados);

        panelPrincipal.add(panelCursos);

        JPanel panelSeleccion = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelSeleccion.setOpaque(false);
        panelSeleccion.setBorder(new EmptyBorder(5, 5, 10, 5));
        panelSeleccion.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        JLabel lblCurso = new JLabel("📖 Curso:");
        lblCurso.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        lblCurso.setForeground(new Color(52, 73, 94));
        panelSeleccion.add(lblCurso);

        comboCursos = new JComboBox<>();
        comboCursos.setPreferredSize(new Dimension(300, 30));
        comboCursos.setFont(fuenteEmoji.deriveFont(12f));
        comboCursos.setBackground(Color.WHITE);
        comboCursos.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panelSeleccion.add(comboCursos);

        panelPrincipal.add(panelSeleccion);

        JSeparator separador = new JSeparator();
        separador.setForeground(new Color(200, 200, 200));
        separador.setMaximumSize(new Dimension(Integer.MAX_VALUE, 2));
        panelPrincipal.add(separador);

        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 15, 15));
        panelBotones.setOpaque(false);
        panelBotones.setBorder(new EmptyBorder(20, 40, 20, 40));
        panelBotones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 350));

        String[][] botones = {
                {"👨‍🎓 Ver Estudiantes del Curso", "#2980B9"},
                {"📊 Gestionar Notas del Curso", "#27AE60"},
                {"📊 Reporte de Notas", "#1ABC9C"},
                {"🔑 Cambiar Contraseña", "#8E44AD"}
        };

        Color[] colores = {
                new Color(52, 152, 219),
                new Color(46, 204, 113),
                new Color(22, 160, 133),
                new Color(155, 89, 182)
        };

        JButton btnVerEstudiantes = crearBoton(botones[0][0], colores[0]);
        btnVerEstudiantes.addActionListener(e -> {
            Curso curso = (Curso) comboCursos.getSelectedItem();
            if (curso != null && curso.getIdCurso() > 0) {
                new ListaEstudiantesPorCursoView(curso.getIdCurso()).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ No tiene cursos asignados.");
            }
        });
        panelBotones.add(btnVerEstudiantes);

        JButton btnGestionarNotas = crearBoton(botones[1][0], colores[1]);
        btnGestionarNotas.addActionListener(e -> {
            Curso curso = (Curso) comboCursos.getSelectedItem();
            if (curso != null && curso.getIdCurso() > 0) {
                new ListaEstudiantesPorCursoView(curso.getIdCurso()).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ No tiene cursos asignados.");
            }
        });
        panelBotones.add(btnGestionarNotas);

        JButton btnReporte = crearBoton(botones[2][0], colores[2]);
        btnReporte.addActionListener(e -> new ReporteProfesorView().setVisible(true));
        panelBotones.add(btnReporte);

        JButton btnCambiarPassword = crearBoton(botones[3][0], colores[3]);
        btnCambiarPassword.addActionListener(e -> new CambiarPasswordView().setVisible(true));
        panelBotones.add(btnCambiarPassword);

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
        cargarCursosProfesor();

        Usuario usuario = SesionController.getUsuarioActual();
        String nombre = usuario != null ? usuario.getNombreUsuario() : "Profesor";
        LoggerUtil.infoUsuario(nombre, "Ingresó al panel de profesor");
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
                ProfesorDAO profesorDao = new ProfesorDAO();
                Profesor profesor = profesorDao.buscarPorId(usuario.getIdPersona());
                if (profesor != null) {
                    lblUsuarioNombre.setText("👤 " + profesor.getNombre() + " " + profesor.getApellido());
                    lblEspecialidad.setText("📚 " + profesor.getEspecialidad());
                } else {
                    lblUsuarioNombre.setText("👤 " + usuario.getNombreUsuario());
                    lblEspecialidad.setText("📚 Sin especialidad");
                }
            }
        } catch (Exception e) {
            LoggerUtil.error("Error al cargar datos del profesor", e);
        }
    }

    private void cargarCursosProfesor() {
        try {
            Usuario usuario = SesionController.getUsuarioActual();
            if (usuario == null) return;

            int idProfesor = usuario.getIdPersona();
            CursoDAO cursoDao = new CursoDAO();
            List<Curso> todos = cursoDao.listarTodos();
            int contador = 0;

            comboCursos.removeAllItems();
            for (Curso c : todos) {
                if (c.getIdProfesor() != null && c.getIdProfesor() == idProfesor) {
                    comboCursos.addItem(c);
                    contador++;
                }
            }

            if (comboCursos.getItemCount() == 0) {
                comboCursos.addItem(new Curso());
                comboCursos.setEnabled(false);
                JOptionPane.showMessageDialog(this, "⚠️ No tiene cursos asignados.");
            }

            lblCursosAsignados.setText("📚 Cursos asignados: " + contador);

        } catch (Exception e) {
            LoggerUtil.error("Error al cargar cursos", e);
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