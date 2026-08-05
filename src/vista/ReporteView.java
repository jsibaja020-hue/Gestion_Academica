package vista;

import dao.*;
import modelo.*;
import util.ColoresUtil;
import util.FuenteUtil;
import util.LoggerUtil;
import util.UIUtil;
import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;

public class ReporteView extends JFrame {
    private JTextArea areaReporte;
    private JProgressBar progressBar;
    private Font fuenteEmoji;

    public ReporteView() {
        fuenteEmoji = FuenteUtil.obtenerFuenteEmoji();
        setTitle("📊 Reportes Académicos");
        setSize(900, 700);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(750, 550));

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBackground(ColoresUtil.FONDO);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setContentPane(panelPrincipal);

        // ============ TÍTULO ============
        JPanel panelTitulo = UIUtil.crearPanelTitulo("📊 REPORTES ACADÉMICOS", new Color(22, 160, 133));
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);

        // ============ ÁREA DE REPORTE ============
        areaReporte = new JTextArea();
        areaReporte.setEditable(false);
        areaReporte.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaReporte.setBackground(new Color(252, 252, 252));
        areaReporte.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(areaReporte);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        // ============ PANEL DE BOTONES ============
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.setBackground(ColoresUtil.FONDO);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));

        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setPreferredSize(new Dimension(150, 25));
        progressBar.setValue(0);
        progressBar.setString("0%");

        JButton btnReporteMatriculas = UIUtil.crearBoton("📋 Reporte Matrículas", new Color(52, 152, 219));
        JButton btnExportarCSV = UIUtil.crearBoton("📤 Exportar Estudiantes a CSV", new Color(46, 204, 113));
        JButton btnReportePromedios = UIUtil.crearBoton("📊 Reporte de Promedios", new Color(155, 89, 182));
        JButton btnReporteCursos = UIUtil.crearBoton("📚 Reporte de Cursos", new Color(241, 196, 15));
        JButton btnLimpiar = UIUtil.crearBoton("🧹 Limpiar", new Color(149, 165, 166));
        JButton btnCerrar = UIUtil.crearBoton("🚪 Cerrar", ColoresUtil.ROJO_OSCURO);

        panelBotones.add(btnReporteMatriculas);
        panelBotones.add(btnExportarCSV);
        panelBotones.add(btnReportePromedios);
        panelBotones.add(btnReporteCursos);
        panelBotones.add(btnLimpiar);
        panelBotones.add(progressBar);
        panelBotones.add(btnCerrar);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        // ============ ACCIONES ============
        btnReporteMatriculas.addActionListener(e -> generarReporteMatriculas());
        btnExportarCSV.addActionListener(e -> exportarEstudiantesCSV());
        btnReportePromedios.addActionListener(e -> generarReportePromedios());
        btnReporteCursos.addActionListener(e -> generarReporteCursos());
        btnLimpiar.addActionListener(e -> {
            areaReporte.setText("");
            progressBar.setValue(0);
            progressBar.setString("0%");
        });
        btnCerrar.addActionListener(e -> dispose());

        LoggerUtil.info("📊 Ventana de reportes abierta");
    }

    // ============ REPORTE DE MATRÍCULAS ============
    private void generarReporteMatriculas() {
        areaReporte.setText("");
        progressBar.setValue(0);
        progressBar.setString("0%");

        new SwingWorker<Void, String>() {
            @Override
            protected Void doInBackground() throws Exception {
                publish("════════════════════════════════════════════════════════════════════════════════\n");
                publish("📋 REPORTE DE MATRÍCULAS\n");
                publish("════════════════════════════════════════════════════════════════════════════════\n\n");

                MatriculaDAO matDao = new MatriculaDAO();
                List<Matricula> lista = matDao.listarTodas();
                int total = lista.size();
                int i = 0;

                publish(String.format("%-6s %-30s %-35s %-12s %-12s\n",
                        "ID", "Estudiante", "Curso", "Estado", "Fecha"));
                publish("─────────────────────────────────────────────────────────────────────────────────\n");

                for (Matricula m : lista) {
                    publish(String.format("%-6d %-30s %-35s %-12s %-12s\n",
                            m.getIdMatricula(),
                            truncar(m.getNombreEstudiante(), 30),
                            truncar(m.getNombreCurso(), 35),
                            m.getEstado(),
                            m.getFechaMatricula()
                    ));
                    i++;
                    int progreso = (i * 100) / (total == 0 ? 1 : total);
                    setProgress(progreso);
                    publishProgress(progreso);
                    Thread.sleep(20);
                }

                publish("\n════════════════════════════════════════════════════════════════════════════════\n");
                publish("📊 Total de matrículas: " + total + "\n");
                publish("✅ Reporte generado exitosamente.\n");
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
                progressBar.setValue(100); // ✅ 100% AL FINALIZAR
                progressBar.setString("100% ✅");
                JOptionPane.showMessageDialog(ReporteView.this, "✅ Reporte listo.");
            }
        }.execute();
    }

    // ============ EXPORTAR ESTUDIANTES A CSV ============
    private void exportarEstudiantesCSV() {
        areaReporte.setText("");
        progressBar.setValue(0);
        progressBar.setString("0%");

        new SwingWorker<Void, String>() {
            @Override
            protected Void doInBackground() throws Exception {
                publish("📤 Exportando estudiantes a CSV...\n");

                EstudianteDAO estDao = new EstudianteDAO();
                List<Estudiante> estudiantes = estDao.listarTodos();
                String ruta = "estudiantes_" + System.currentTimeMillis() + ".csv";
                int total = estudiantes.size();
                int i = 0;

                try (PrintWriter pw = new PrintWriter(new FileWriter(ruta))) {
                    pw.println("ID,Nombre,Apellido,Email,Teléfono,Dirección,Carnet,FechaNacimiento");
                    for (Estudiante est : estudiantes) {
                        pw.printf("%d,%s,%s,%s,%s,%s,%s,%s\n",
                                est.getId(),
                                est.getNombre(),
                                est.getApellido(),
                                est.getEmail(),
                                est.getTelefono(),
                                est.getDireccion(),
                                est.getCarnet(),
                                est.getFechaNacimiento()
                        );
                        i++;
                        int progreso = (i * 100) / (total == 0 ? 1 : total);
                        setProgress(progreso);
                        publishProgress(progreso);
                    }
                }

                publish("✅ Archivo exportado: " + ruta + "\n");
                publish("📊 Total de estudiantes exportados: " + estudiantes.size() + "\n");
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
                progressBar.setValue(100); // ✅ 100% AL FINALIZAR
                progressBar.setString("100% ✅");
                JOptionPane.showMessageDialog(ReporteView.this, "✅ Exportación completada.");
            }
        }.execute();
    }

    // ============ REPORTE DE PROMEDIOS POR CURSO ============
    private void generarReportePromedios() {
        areaReporte.setText("");
        progressBar.setValue(0);
        progressBar.setString("0%");

        new SwingWorker<Void, String>() {
            @Override
            protected Void doInBackground() throws Exception {
                publish("════════════════════════════════════════════════════════════════════════════════\n");
                publish("📊 REPORTE DE PROMEDIOS POR CURSO\n");
                publish("════════════════════════════════════════════════════════════════════════════════\n\n");

                CursoDAO cursoDao = new CursoDAO();
                CalificacionDAO calDao = new CalificacionDAO();
                MatriculaDAO matDao = new MatriculaDAO();
                List<Curso> cursos = cursoDao.listarTodos();
                int total = cursos.size();
                int i = 0;

                publish(String.format("%-15s %-45s %-15s %-10s\n",
                        "Código", "Curso", "Promedio", "Estudiantes"));
                publish("──────────────────────────────────────────────────────────────────────────────────\n");

                for (Curso c : cursos) {
                    List<Matricula> matriculas = matDao.listarTodas();
                    double sumaPromedios = 0;
                    int count = 0;

                    for (Matricula m : matriculas) {
                        if (m.getIdCurso() == c.getIdCurso() && m.getEstado().equals("activa")) {
                            double prom = calDao.calcularPromedioPorMatricula(m.getIdMatricula());
                            sumaPromedios += prom;
                            count++;
                        }
                    }

                    double promedioCurso = (count > 0) ? sumaPromedios / count : 0;
                    String estado = count > 0 ? String.format("%.2f", promedioCurso) : "Sin datos";
                    publish(String.format("%-15s %-45s %-15s %-10d\n",
                            c.getCodigo(),
                            truncar(c.getNombre(), 45),
                            estado,
                            count
                    ));

                    i++;
                    int progreso = (i * 100) / (total == 0 ? 1 : total);
                    setProgress(progreso);
                    publishProgress(progreso);
                    Thread.sleep(20);
                }

                publish("\n════════════════════════════════════════════════════════════════════════════════\n");
                publish("📊 Total de cursos: " + total + "\n");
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
                progressBar.setValue(100); // ✅ 100% AL FINALIZAR
                progressBar.setString("100% ✅");
                JOptionPane.showMessageDialog(ReporteView.this, "✅ Reporte listo.");
            }
        }.execute();
    }

    // ============ REPORTE DE CURSOS ============
    private void generarReporteCursos() {
        areaReporte.setText("");
        progressBar.setValue(0);
        progressBar.setString("0%");

        new SwingWorker<Void, String>() {
            @Override
            protected Void doInBackground() throws Exception {
                publish("════════════════════════════════════════════════════════════════════════════════\n");
                publish("📚 REPORTE DE CURSOS\n");
                publish("════════════════════════════════════════════════════════════════════════════════\n\n");

                CursoDAO cursoDao = new CursoDAO();
                MatriculaDAO matDao = new MatriculaDAO();
                List<Curso> cursos = cursoDao.listarTodos();
                int total = cursos.size();
                int i = 0;

                publish(String.format("%-10s %-40s %-8s %-10s %-12s\n",
                        "Código", "Curso", "Créd", "Cupo", "Matriculados"));
                publish("──────────────────────────────────────────────────────────────────────────────────\n");

                for (Curso c : cursos) {
                    int matriculados = matDao.contarMatriculadosEnCurso(c.getIdCurso());
                    int disponibles = c.getCupoMaximo() - matriculados;
                    String estadoCupo = (matriculados >= c.getCupoMaximo()) ? "🟥 LLENO" : "🟩 " + disponibles + " disponibles";

                    publish(String.format("%-10s %-40s %-8d %-10d %-12s\n",
                            c.getCodigo(),
                            truncar(c.getNombre(), 40),
                            c.getCreditos(),
                            c.getCupoMaximo(),
                            matriculados + " (" + estadoCupo + ")"
                    ));

                    i++;
                    int progreso = (i * 100) / (total == 0 ? 1 : total);
                    setProgress(progreso);
                    publishProgress(progreso);
                    Thread.sleep(20);
                }

                publish("\n════════════════════════════════════════════════════════════════════════════════\n");
                publish("📊 Total de cursos: " + total + "\n");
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
                progressBar.setValue(100); // 100% AL FINALIZAR
                progressBar.setString("100% ✅");
                JOptionPane.showMessageDialog(ReporteView.this, "✅ Reporte listo.");
            }
        }.execute();
    }

    // MÉTODO PARA ACTUALIZAR LA BARRA DESDE EL HILO PRINCIPAL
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