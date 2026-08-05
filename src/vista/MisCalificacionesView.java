package vista;

import controlador.SesionController;
import dao.CalificacionDAO;
import dao.MatriculaDAO;
import modelo.Calificacion;
import modelo.Matricula;
import util.FuenteUtil;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

public class MisCalificacionesView extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;
    private JLabel lblPromedio;
    private Font fuenteEmoji;

    public MisCalificacionesView() {
        fuenteEmoji = FuenteUtil.obtenerFuenteEmoji();
        setTitle("📊 Mis Calificaciones");
        setSize(800, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(650, 400));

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
                GradientPaint gp = new GradientPaint(0, 0, new Color(155, 89, 182),
                        getWidth(), 0, new Color(142, 68, 173));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            }
        };
        panelTitulo.setPreferredSize(new Dimension(0, 45));
        panelTitulo.setOpaque(false);
        panelTitulo.setLayout(new BorderLayout());
        panelTitulo.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        JLabel lblTitulo = new JLabel("📊 MIS CALIFICACIONES Y PROMEDIO");
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 16f));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelTitulo.add(lblTitulo, BorderLayout.CENTER);
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"📚 Curso", "📝 Descripción", "📊 Nota", "📈 Porcentaje"}, 0) {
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
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new BorderLayout(10, 10));
        panelInferior.setBackground(new Color(240, 248, 255));
        panelInferior.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JPanel panelPromedio = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelPromedio.setBackground(new Color(240, 248, 255));
        lblPromedio = new JLabel("📊 Promedio general: 0.00");
        lblPromedio.setFont(fuenteEmoji.deriveFont(Font.BOLD, 16f));
        lblPromedio.setForeground(new Color(52, 73, 94));
        panelPromedio.add(lblPromedio);
        panelInferior.add(panelPromedio, BorderLayout.WEST);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.setBackground(new Color(240, 248, 255));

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
        btnCerrar.addActionListener(e -> dispose());
        panelBotones.add(btnCerrar);

        panelInferior.add(panelBotones, BorderLayout.EAST);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        cargarNotas();
    }

    private void cargarNotas() {
        model.setRowCount(0);
        try {
            int idEstudiante = SesionController.getUsuarioActual().getIdPersona();
            MatriculaDAO matDao = new MatriculaDAO();
            List<Matricula> matriculas = matDao.listarPorEstudiante(idEstudiante);
            CalificacionDAO calDao = new CalificacionDAO();
            double sumaPonderada = 0;
            int totalPorcentaje = 0;

            for (Matricula m : matriculas) {
                List<Calificacion> califs = calDao.listarPorMatricula(m.getIdMatricula());
                for (Calificacion c : califs) {
                    model.addRow(new Object[]{
                            m.getNombreCurso(),
                            c.getDescripcion(),
                            c.getNota(),
                            c.getPorcentaje() + "%"
                    });
                    sumaPonderada += c.getNota() * c.getPorcentaje();
                    totalPorcentaje += c.getPorcentaje();
                }
            }

            double promedio = (totalPorcentaje > 0) ? sumaPonderada / totalPorcentaje : 0;
            lblPromedio.setText(String.format("📊 Promedio general: %.2f", promedio));

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this,
                        "📭 No tiene calificaciones registradas.",
                        "Información",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }
}