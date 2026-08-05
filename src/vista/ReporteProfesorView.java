package vista;

import controlador.SesionController;
import dao.CalificacionDAO;
import dao.CursoDAO;
import dao.MatriculaDAO;
import modelo.Curso;
import modelo.Matricula;
import modelo.Usuario;
import util.ColoresUtil;
import util.FuenteUtil;
import util.LoggerUtil;
import util.UIUtil;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ReporteProfesorView extends JFrame {
    private JComboBox<Curso> comboCursos;
    private JTextArea areaReporte;
    private JProgressBar progressBar;
    private Font fuenteEmoji;
    private JButton btnGenerar;
    private JButton btnCerrar;

    public ReporteProfesorView() {
        fuenteEmoji = FuenteUtil.obtenerFuenteEmoji();
        setTitle("📊 Reporte de Notas por Curso");
        setSize(850, 600);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(700, 550));
        setResizable(true);

        initComponents();
        cargarCursosProfesor();

        LoggerUtil.info("📊 Ventana de reporte de profesor abierta");
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBackground(ColoresUtil.FONDO);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setContentPane(panelPrincipal);

        // ============ TÍTULO ============
        JPanel panelTitulo = UIUtil.crearPanelTitulo("📊 REPORTE DE NOTAS POR CURSO", ColoresUtil.AMARILLO);
        panelTitulo.setPreferredSize(new Dimension(0, 50));
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);

        // ============ SELECCIÓN DE CURSO - CON BORDERLAYOUT ============
        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.setBackground(ColoresUtil.FONDO);
        panelSuperior.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                "📖 Seleccionar curso"
        ));
        panelSuperior.setPreferredSize(new Dimension(0, 90));

        // Panel izquierdo: Label + ComboBox
        JPanel panelIzquierdo = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelIzquierdo.setBackground(ColoresUtil.FONDO);

        JLabel lblCurso = UIUtil.crearLabelNegrita("📖 Curso:");
        panelIzquierdo.add(lblCurso);

        comboCursos = new JComboBox<>();
        comboCursos.setPreferredSize(new Dimension(300, 30));
        comboCursos.setFont(fuenteEmoji.deriveFont(12f));
        comboCursos.setBackground(Color.WHITE);
        comboCursos.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panelIzquierdo.add(comboCursos);

        panelSuperior.add(panelIzquierdo, BorderLayout.CENTER);

        JPanel panelDerecho = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelDerecho.setBackground(ColoresUtil.FONDO);

        btnGenerar = UIUtil.crearBotonGrande("📊 Generar Reporte", ColoresUtil.AZUL);
        panelDerecho.add(btnGenerar);

        btnCerrar = UIUtil.crearBotonGrande("🚪 Cerrar", ColoresUtil.ROJO_OSCURO);
        btnCerrar.addActionListener(e -> dispose());
        panelDerecho.add(btnCerrar);

        panelSuperior.add(panelDerecho, BorderLayout.EAST);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);

        // ============ ÁREA DE REPORTE ============
        areaReporte = new JTextArea();
        areaReporte.setEditable(false);
        areaReporte.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaReporte.setBackground(new Color(252, 252, 252));
        areaReporte.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(areaReporte);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        // ============ PROGRESO ============
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setPreferredSize(new Dimension(200, 25));
        progressBar.setValue(0);
        progressBar.setString("0%");

        JPanel panelProgreso = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelProgreso.setBackground(ColoresUtil.FONDO);
        panelProgreso.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        panelProgreso.add(progressBar);
        panelPrincipal.add(panelProgreso, BorderLayout.SOUTH);

        // ============ ACCIONES ============
        btnGenerar.addActionListener(e -> {
            Curso curso = (Curso) comboCursos.getSelectedItem();
            if (curso != null && curso.getIdCurso() > 0) {
                generarReporte(curso);
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Seleccione un curso válido.");
            }
        });
    }

    private void cargarCursosProfesor() {
        try {
            Usuario usuario = SesionController.getUsuarioActual();
            if (usuario == null) {
                JOptionPane.showMessageDialog(this, "⚠️ No hay sesión activa.");
                return;
            }

            int idProfesor = usuario.getIdPersona();
            CursoDAO cursoDao = new CursoDAO();
            List<Curso> todos = cursoDao.listarTodos();

            comboCursos.removeAllItems();
            for (Curso c : todos) {
                if (c.getIdProfesor() != null && c.getIdProfesor() == idProfesor) {
                    comboCursos.addItem(c);
                }
            }

            if (comboCursos.getItemCount() == 0) {
                comboCursos.addItem(new Curso());
                comboCursos.setEnabled(false);
                JOptionPane.showMessageDialog(this,
                        "⚠️ No tiene cursos asignados.",
                        "Información",
                        JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
            LoggerUtil.error("Error al cargar cursos", ex);
        }
    }

    private void generarReporte(Curso curso) {
        areaReporte.setText("");
        progressBar.setValue(0);
        progressBar.setString("0%");

        // Deshabilitar botones mientras genera
        btnGenerar.setEnabled(false);
        btnCerrar.setEnabled(false);
        comboCursos.setEnabled(false);

        new SwingWorker<Void, String>() {
            @Override
            protected Void doInBackground() throws Exception {
                publish("════════════════════════════════════════════════════════════════════════════════\n");
                publish("📊 REPORTE DE NOTAS\n");
                publish("📖 Curso: " + curso.getNombre() + " (" + curso.getCodigo() + ")\n");
                publish("════════════════════════════════════════════════════════════════════════════════\n\n");

                MatriculaDAO matDao = new MatriculaDAO();
                CalificacionDAO calDao = new CalificacionDAO();
                List<Matricula> matriculas = matDao.listarTodas();

                int total = 0;
                for (Matricula m : matriculas) {
                    if (m.getIdCurso() == curso.getIdCurso() && m.getEstado().equals("activa")) {
                        total++;
                    }
                }

                if (total == 0) {
                    publish("⚠️ No hay estudiantes matriculados en este curso.\n");
                    return null;
                }

                publish(String.format("%-5s %-40s %-15s %-15s\n",
                        "#", "Estudiante", "Promedio", "Estado"));
                publish("────────────────────────────────────────────────────────────────────────────────\n");

                int count = 0;
                int aprobados = 0;

                for (Matricula m : matriculas) {
                    if (m.getIdCurso() == curso.getIdCurso() && m.getEstado().equals("activa")) {
                        double promedio = calDao.calcularPromedioPorMatricula(m.getIdMatricula());
                        String estado = promedio >= 70 ? "✅ APROBADO" : "❌ REPROBADO";
                        if (promedio >= 70) aprobados++;

                        publish(String.format("%-5d %-40s %-15.2f %-15s\n",
                                count + 1,
                                truncar(m.getNombreEstudiante(), 40),
                                promedio,
                                estado
                        ));
                        count++;
                        int progreso = (count * 100) / total;
                        setProgress(progreso);
                        publishProgress(progreso);
                        Thread.sleep(30);
                    }
                }

                double porcentajeAprobados = (total > 0) ? (aprobados * 100.0 / total) : 0;
                publish("\n════════════════════════════════════════════════════════════════════════════════\n");
                publish("📊 Total de estudiantes: " + total + "\n");
                publish("✅ Aprobados: " + aprobados + " (" + String.format("%.1f", porcentajeAprobados) + "%)\n");
                publish("❌ Reprobados: " + (total - aprobados) + "\n");
                publish("✅ Reporte finalizado.\n");
                return null;
            }

            @Override
            protected void process(List<String> chunks) {
                for (String chunk : chunks) {
                    areaReporte.append(chunk);
                }
            }

            @Override
            protected void done() {
                progressBar.setValue(100);
                progressBar.setString("100% ✅");

                // Reactivar botones
                btnGenerar.setEnabled(true);
                btnCerrar.setEnabled(true);
                comboCursos.setEnabled(true);

                JOptionPane.showMessageDialog(ReporteProfesorView.this, "✅ Reporte listo.");
            }
        }.execute();
    }

    private void publishProgress(final int progreso) {
        SwingUtilities.invokeLater(() -> {
            progressBar.setValue(progreso);
            progressBar.setString(progreso + "%");
        });
    }

    private String truncar(String texto, int max) {
        if (texto == null) return "";
        return texto.length() > max ? texto.substring(0, max - 3) + "..." : texto;
    }
}