package vista;

import dao.CalificacionDAO;
import dao.EstudianteDAO;
import dao.MatriculaDAO;
import modelo.Calificacion;
import modelo.Matricula;
import util.FuenteUtil;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

public class ListaEstudiantesPorCursoView extends JFrame {
    private int idCurso;
    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;
    private Font fuenteEmoji;
    private JLabel lblCargando;
    private JLabel lblCantidad;
    private JPanel panelCentral;

    public ListaEstudiantesPorCursoView(int idCurso) {
        this.idCurso = idCurso;
        fuenteEmoji = FuenteUtil.obtenerFuenteEmoji();
        setTitle("👥 Estudiantes del Curso - ID: " + idCurso);
        setSize(850, 550);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(700, 400));

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBackground(new Color(240, 248, 255));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setContentPane(panelPrincipal);

        JPanel panelTitulo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(52, 152, 219),
                        getWidth(), 0, new Color(41, 128, 185));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            }
        };
        panelTitulo.setPreferredSize(new Dimension(0, 45));
        panelTitulo.setOpaque(false);
        panelTitulo.setLayout(new BorderLayout());
        panelTitulo.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        JLabel lblTitulo = new JLabel("👥 ESTUDIANTES DEL CURSO");
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 16f));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelTitulo.add(lblTitulo, BorderLayout.CENTER);
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);

        panelCentral = new JPanel(new BorderLayout(10, 10));
        panelCentral.setBackground(new Color(240, 248, 255));
        panelPrincipal.add(panelCentral, BorderLayout.CENTER);

        model = new DefaultTableModel(new String[]{"ID Matrícula", "ID Estudiante", "Estudiante", "Carnet", "Estado", "Promedio"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(fuenteEmoji.deriveFont(13f));
        table.getTableHeader().setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);
        panelCentral.add(scroll, BorderLayout.CENTER);

        JPanel panelCarga = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelCarga.setBackground(new Color(240, 248, 255));
        panelCarga.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        lblCargando = new JLabel("🔄 Cargando estudiantes...");
        lblCargando.setFont(fuenteEmoji.deriveFont(13f));
        lblCargando.setForeground(new Color(52, 73, 94));
        panelCarga.add(lblCargando);

        lblCantidad = new JLabel("📊 0 estudiantes");
        lblCantidad.setFont(fuenteEmoji.deriveFont(13f));
        lblCantidad.setForeground(new Color(52, 73, 94));
        panelCarga.add(lblCantidad);

        panelCentral.add(panelCarga, BorderLayout.SOUTH);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.setBackground(new Color(240, 248, 255));

        JButton btnRegistrarNota = new JButton("📝 Registrar/Modificar Nota");
        btnRegistrarNota.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        btnRegistrarNota.setBackground(new Color(46, 204, 113));
        btnRegistrarNota.setForeground(Color.BLACK);
        btnRegistrarNota.setFocusPainted(false);
        btnRegistrarNota.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(39, 174, 96), 1),
                BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));
        btnRegistrarNota.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panelBotones.add(btnRegistrarNota);

        JButton btnVerCalificaciones = new JButton("📊 Ver Calificaciones");
        btnVerCalificaciones.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        btnVerCalificaciones.setBackground(new Color(52, 152, 219));
        btnVerCalificaciones.setForeground(Color.BLACK);
        btnVerCalificaciones.setFocusPainted(false);
        btnVerCalificaciones.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(41, 128, 185), 1),
                BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));
        btnVerCalificaciones.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panelBotones.add(btnVerCalificaciones);

        JButton btnRefrescar = new JButton("🔄 Refrescar");
        btnRefrescar.setFont(fuenteEmoji.deriveFont(13f));
        btnRefrescar.setBackground(new Color(155, 89, 182));
        btnRefrescar.setForeground(Color.BLACK);
        btnRefrescar.setFocusPainted(false);
        btnRefrescar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(142, 68, 173), 1),
                BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));
        btnRefrescar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panelBotones.add(btnRefrescar);

        JButton btnCerrar = new JButton("🚪 Cerrar");
        btnCerrar.setFont(fuenteEmoji.deriveFont(13f));
        btnCerrar.setBackground(new Color(200, 200, 200));
        btnCerrar.setForeground(Color.BLACK);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));
        btnCerrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panelBotones.add(btnCerrar);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        btnRegistrarNota.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                int idMatricula = (int) model.getValueAt(modelRow, 0);
                new CalificacionProfesorView(idMatricula).setVisible(true);
                cargarEstudiantes();
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Seleccione una matrícula.");
            }
        });

        btnVerCalificaciones.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                int idMatricula = (int) model.getValueAt(modelRow, 0);
                mostrarCalificaciones(idMatricula);
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Seleccione una matrícula.");
            }
        });

        btnRefrescar.addActionListener(e -> cargarEstudiantes());
        btnCerrar.addActionListener(e -> dispose());

        cargarEstudiantes();
    }

    private void cargarEstudiantes() {
        model.setRowCount(0);
        lblCargando.setText("🔄 Cargando estudiantes...");
        lblCantidad.setText("📊 0 estudiantes");

        new SwingWorker<Void, Void>() {
            private int contador = 0;
            private String error = null;

            @Override
            protected Void doInBackground() throws Exception {
                try {
                    MatriculaDAO dao = new MatriculaDAO();
                    List<Matricula> lista = dao.listarTodas();
                    CalificacionDAO calDao = new CalificacionDAO();
                    EstudianteDAO estDao = new EstudianteDAO();

                    System.out.println("🔍 =============================================");
                    System.out.println("🔍 BUSCANDO ESTUDIANTES PARA EL CURSO ID: " + idCurso);
                    System.out.println("🔍 =============================================");
                    System.out.println("📊 Total de matrículas en el sistema: " + lista.size());

                    for (Matricula m : lista) {
                        System.out.println("   📌 Matrícula ID: " + m.getIdMatricula() +
                                " | Curso: " + m.getIdCurso() +
                                " | Estado: " + m.getEstado() +
                                " | Estudiante: " + m.getNombreEstudiante());

                        if (m.getIdCurso() == idCurso && m.getEstado().equals("activa")) {
                            contador++;
                            double promedio = calDao.calcularPromedioPorMatricula(m.getIdMatricula());
                            String carnet = obtenerCarnet(m.getIdEstudiante(), estDao);

                            System.out.println("   ✅ ESTUDIANTE ENCONTRADO: " + m.getNombreEstudiante() +
                                    " (Matrícula ID: " + m.getIdMatricula() + ")");

                            final Matricula mat = m;
                            final double prom = promedio;
                            final String carnetFinal = carnet;

                            SwingUtilities.invokeLater(() -> {
                                model.addRow(new Object[]{
                                        mat.getIdMatricula(),
                                        mat.getIdEstudiante(),
                                        mat.getNombreEstudiante(),
                                        carnetFinal,
                                        mat.getEstado(),
                                        String.format("%.2f", prom)
                                });
                            });
                        }
                    }

                    System.out.println("📊 Total de estudiantes encontrados: " + contador);
                    System.out.println("🔍 =============================================");

                } catch (Exception ex) {
                    error = ex.getMessage();
                    ex.printStackTrace();
                }
                return null;
            }

            @Override
            protected void done() {
                if (error != null) {
                    lblCargando.setText("❌ Error: " + error);
                    lblCargando.setForeground(new Color(231, 76, 60));
                    JOptionPane.showMessageDialog(ListaEstudiantesPorCursoView.this,
                            "❌ Error al cargar estudiantes:\n" + error,
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                lblCargando.setText(contador > 0 ? "✅ " + contador + " estudiantes" : "📭 No hay estudiantes");
                lblCargando.setForeground(contador > 0 ? new Color(46, 204, 113) : new Color(231, 76, 60));
                lblCantidad.setText("📊 " + contador + " estudiantes matriculados");

                if (contador == 0) {
                    JOptionPane.showMessageDialog(ListaEstudiantesPorCursoView.this,
                            "📭 No hay estudiantes matriculados en este curso.\n\n" +
                                    "Verifica que:\n" +
                                    "1. El curso tenga estudiantes matriculados\n" +
                                    "2. Las matrículas estén en estado 'activa'\n" +
                                    "3. El ID del curso sea correcto: " + idCurso,
                            "Sin Estudiantes",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }.execute();
    }

    private String obtenerCarnet(int idEstudiante, EstudianteDAO estDao) {
        try {
            modelo.Estudiante e = estDao.buscarPorId(idEstudiante);
            return (e != null) ? e.getCarnet() : "N/A";
        } catch (Exception ex) {
            return "?";
        }
    }

    private void mostrarCalificaciones(int idMatricula) {
        try {
            CalificacionDAO calDao = new CalificacionDAO();
            List<Calificacion> califs = calDao.listarPorMatricula(idMatricula);
            if (califs.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "📭 No hay calificaciones para esta matrícula.",
                        "Información",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            StringBuilder sb = new StringBuilder("📊 CALIFICACIONES\n");
            sb.append("=".repeat(40)).append("\n\n");
            for (Calificacion c : califs) {
                sb.append("📝 ").append(c.getDescripcion()).append(": ")
                        .append(c.getNota()).append(" (")
                        .append(c.getPorcentaje()).append("%)\n");
            }
            JOptionPane.showMessageDialog(this, sb.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }
}