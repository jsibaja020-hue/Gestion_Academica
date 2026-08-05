package vista;

import controlador.SesionController;
import dao.CursoDAO;
import dao.MatriculaDAO;
import modelo.Curso;
import modelo.Matricula;
import util.FuenteUtil;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

public class CursoProfesorView extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;
    private CursoDAO cursoDao;
    private Font fuenteEmoji;

    public CursoProfesorView() {
        fuenteEmoji = FuenteUtil.obtenerFuenteEmoji();
        cursoDao = new CursoDAO();
        setTitle("📚 Mis Cursos Asignados");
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

        JLabel lblTitulo = new JLabel("📚 MIS CURSOS ASIGNADOS");
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 16f));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelTitulo.add(lblTitulo, BorderLayout.CENTER);
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID", "Código", "Nombre", "Créditos", "Cupo Máx", "Matriculados"}, 0) {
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
        scroll.getViewport().setBackground(Color.BLACK);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(new Color(240, 248, 255));

        JButton btnVerEstudiantes = new JButton("👥 Ver Estudiantes");
        btnVerEstudiantes.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        btnVerEstudiantes.setBackground(new Color(52, 152, 219));
        btnVerEstudiantes.setForeground(Color.BLACK);
        btnVerEstudiantes.setFocusPainted(false);
        btnVerEstudiantes.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(41, 128, 185), 1),
                BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));
        btnVerEstudiantes.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panelBotones.add(btnVerEstudiantes);

        JButton btnGestionarNotas = new JButton("📊 Gestionar Notas");
        btnGestionarNotas.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        btnGestionarNotas.setBackground(new Color(46, 204, 113));
        btnGestionarNotas.setForeground(Color.BLACK);
        btnGestionarNotas.setFocusPainted(false);
        btnGestionarNotas.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(39, 174, 96), 1),
                BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));
        btnGestionarNotas.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panelBotones.add(btnGestionarNotas);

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

        btnVerEstudiantes.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                int idCurso = (int) model.getValueAt(modelRow, 0);
                new ListaEstudiantesPorCursoView(idCurso).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Seleccione un curso.");
            }
        });

        btnGestionarNotas.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                int idCurso = (int) model.getValueAt(modelRow, 0);
                mostrarSeleccionEstudiante(idCurso);
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Seleccione un curso.");
            }
        });

        btnRefrescar.addActionListener(e -> cargarCursos());
        btnCerrar.addActionListener(e -> dispose());

        cargarCursos();
    }

    private void cargarCursos() {
        model.setRowCount(0);
        try {
            int idProfesor = SesionController.getUsuarioActual().getIdPersona();
            List<Curso> todos = cursoDao.listarTodos();
            MatriculaDAO matDao = new MatriculaDAO();
            for (Curso c : todos) {
                if (c.getIdProfesor() != null && c.getIdProfesor() == idProfesor) {
                    int matriculados = matDao.contarMatriculadosEnCurso(c.getIdCurso());
                    model.addRow(new Object[]{
                            c.getIdCurso(),
                            c.getCodigo(),
                            c.getNombre(),
                            c.getCreditos(),
                            c.getCupoMaximo(),
                            matriculados
                    });
                }
            }
            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this,
                        "⚠️ No tiene cursos asignados.",
                        "Información",
                        JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }

    private void mostrarSeleccionEstudiante(int idCurso) {
        try {
            MatriculaDAO matDao = new MatriculaDAO();
            List<Matricula> matriculas = matDao.listarTodas();
            DefaultComboBoxModel<String> comboModel = new DefaultComboBoxModel<>();
            for (Matricula m : matriculas) {
                if (m.getIdCurso() == idCurso && m.getEstado().equals("activa")) {
                    comboModel.addElement(m.getIdMatricula() + " - " + m.getNombreEstudiante());
                }
            }
            if (comboModel.getSize() == 0) {
                JOptionPane.showMessageDialog(this,
                        "📭 No hay estudiantes matriculados en este curso.",
                        "Información",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            JComboBox<String> combo = new JComboBox<>(comboModel);
            combo.setFont(fuenteEmoji.deriveFont(12f));
            int option = JOptionPane.showConfirmDialog(this, combo,
                    "👤 Seleccione el estudiante",
                    JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                String selected = (String) combo.getSelectedItem();
                int idMatricula = Integer.parseInt(selected.split(" - ")[0]);
                new CalificacionProfesorView(idMatricula).setVisible(true);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }
}