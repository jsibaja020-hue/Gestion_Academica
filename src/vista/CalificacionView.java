package vista;

import controlador.SesionController;
import dao.CalificacionDAO;
import dao.MatriculaDAO;
import modelo.Calificacion;
import modelo.Matricula;
import modelo.Usuario;
import util.LoggerUtil;
import util.UIUtil;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

public class CalificacionView extends VentanaBase {

    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;
    private CalificacionDAO calificacionDao;
    private MatriculaDAO matriculaDao;
    private int idMatriculaFiltro = -1;

    public CalificacionView() {
        super("📊 Gestión de Calificaciones", 1100, 620);
        calificacionDao = new CalificacionDAO();
        matriculaDao = new MatriculaDAO();

        Usuario usuario = SesionController.getUsuarioActual();
        if (usuario != null) {
            nombreUsuario = usuario.getNombreUsuario();
        }

        initComponents();
        cargarTabla();
        LoggerUtil.infoUsuario(nombreUsuario != null ? nombreUsuario : "Desconocido",
                "Abrió Gestión de Calificaciones");
    }

    private void initComponents() {
        JPanel panelTitulo = crearPanelTitulo("📊 GESTIÓN DE CALIFICACIONES", new Color(231, 76, 60));
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);

        JPanel panelBusqueda = crearPanelBusqueda("Buscar calificación");

        JLabel lblBuscar = new JLabel("🔎 Buscar:");
        lblBuscar.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));

        JTextField txtBuscar = new JTextField();
        txtBuscar.setPreferredSize(new Dimension(200, 30));
        txtBuscar.setFont(fuenteEmoji.deriveFont(12f));
        txtBuscar.setBorder(UIUtil.crearBordeCampo());

        JButton btnBuscar = crearBoton("🔍 Buscar", new Color(52, 152, 219));
        JButton btnLimpiar = crearBoton("🧹 Limpiar", new Color(149, 165, 166));

        JLabel lblMatricula = new JLabel("📋 ID Matrícula:");
        lblMatricula.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));

        JTextField txtMatriculaFiltro = new JTextField();
        txtMatriculaFiltro.setPreferredSize(new Dimension(80, 30));
        txtMatriculaFiltro.setFont(fuenteEmoji.deriveFont(12f));
        txtMatriculaFiltro.setBorder(UIUtil.crearBordeCampo());

        JButton btnFiltrar = crearBoton("🔍 Filtrar", new Color(46, 204, 113));

        panelBusqueda.add(lblBuscar);
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);
        panelBusqueda.add(btnLimpiar);
        panelBusqueda.add(lblMatricula);
        panelBusqueda.add(txtMatriculaFiltro);
        panelBusqueda.add(btnFiltrar);
        panelPrincipal.add(panelBusqueda, BorderLayout.CENTER);

        model = new DefaultTableModel(
                new String[]{"ID", "Matrícula", "Estudiante", "Curso", "Descripción", "Nota", "Porcentaje"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(fuenteEmoji.deriveFont(12f));
        table.getTableHeader().setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        table.setSelectionBackground(new Color(231, 76, 60, 50));
        table.setSelectionForeground(Color.BLACK);

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane scroll = crearScrollPane(table);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(new Color(240, 248, 255));

        JButton btnAgregar = crearBoton("➕ Agregar", new Color(52, 152, 219));
        JButton btnModificar = crearBoton("✏️ Modificar", new Color(241, 196, 15));
        JButton btnEliminar = crearBoton("🗑️ Eliminar", new Color(231, 76, 60));
        JButton btnVerPromedio = crearBoton("📊 Ver Promedio", new Color(155, 89, 182));
        JButton btnRefrescar = crearBoton("🔄 Refrescar", new Color(46, 204, 113));
        JButton btnCerrar = crearBoton("❌ Cerrar", new Color(149, 165, 166));

        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnVerPromedio);
        panelBotones.add(btnRefrescar);
        panelBotones.add(btnCerrar);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> mostrarDialogoCalificacion(null));

        btnModificar.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                int id = (int) model.getValueAt(modelRow, 0);
                try {
                    Calificacion c = calificacionDao.buscarPorId(id);
                    if (c != null) {
                        mostrarDialogoCalificacion(c);
                        LoggerUtil.infoUsuario(nombreUsuario, "Modificando calificación ID: " + id);
                    }
                } catch (Exception ex) {
                    mostrarError("Error al cargar: " + ex.getMessage());
                    LoggerUtil.errorUsuario(nombreUsuario, "Error al modificar calificación ID: " + id, ex);
                }
            } else {
                mostrarAdvertencia("Seleccione una calificación.");
            }
        });

        btnEliminar.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                int id = (int) model.getValueAt(modelRow, 0);
                int confirm = mostrarConfirmacion("¿Eliminar calificación?");
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        calificacionDao.eliminar(id);
                        cargarTabla();
                        mostrarExito("Calificación eliminada.");
                        LoggerUtil.infoUsuario(nombreUsuario, "Eliminó calificación ID: " + id);
                    } catch (Exception ex) {
                        mostrarError("Error: " + ex.getMessage());
                        LoggerUtil.errorUsuario(nombreUsuario, "Error al eliminar calificación ID: " + id, ex);
                    }
                }
            } else {
                mostrarAdvertencia("Seleccione una calificación.");
            }
        });

        btnVerPromedio.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                int idMat = (int) model.getValueAt(modelRow, 1);
                try {
                    double prom = calificacionDao.calcularPromedioPorMatricula(idMat);
                    mostrarInformacion("Promedio de matrícula #" + idMat + ": " + String.format("%.2f", prom));
                } catch (Exception ex) {
                    mostrarError("Error: " + ex.getMessage());
                    LoggerUtil.errorUsuario(nombreUsuario, "Error al calcular promedio", ex);
                }
            } else {
                mostrarAdvertencia("Seleccione una calificación.");
            }
        });

        btnRefrescar.addActionListener(e -> {
            cargarTabla();
            mostrarInformacion("Datos actualizados.");
        });

        btnCerrar.addActionListener(e -> dispose());

        btnBuscar.addActionListener(e -> {
            String texto = txtBuscar.getText().trim().toLowerCase();
            if (texto.isEmpty()) {
                sorter.setRowFilter(null);
            } else {
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texto, 2, 3, 4));
            }
        });

        txtBuscar.addActionListener(e -> btnBuscar.doClick());

        btnLimpiar.addActionListener(e -> {
            txtBuscar.setText("");
            txtMatriculaFiltro.setText("");
            idMatriculaFiltro = -1;
            sorter.setRowFilter(null);
            cargarTabla();
        });

        btnFiltrar.addActionListener(e -> {
            try {
                String input = txtMatriculaFiltro.getText().trim();
                if (input.isEmpty()) {
                    idMatriculaFiltro = -1;
                } else {
                    idMatriculaFiltro = Integer.parseInt(input);
                }
                cargarTabla();
            } catch (NumberFormatException ex) {
                mostrarAdvertencia("ID inválido.");
            }
        });
    }

    private void cargarTabla() {
        model.setRowCount(0);
        try {
            List<Calificacion> lista;
            if (idMatriculaFiltro == -1) {
                lista = calificacionDao.listarTodas();
            } else {
                lista = calificacionDao.listarPorMatricula(idMatriculaFiltro);
            }

            for (Calificacion c : lista) {
                Matricula m = matriculaDao.buscarPorId(c.getIdMatricula());
                String estudiante = (m != null) ? m.getNombreEstudiante() : "?";
                String curso = (m != null) ? m.getNombreCurso() : "?";

                model.addRow(new Object[]{
                        c.getIdCalificacion(),
                        c.getIdMatricula(),
                        estudiante,
                        curso,
                        c.getDescripcion(),
                        c.getNota(),
                        c.getPorcentaje() + "%"
                });
            }
            LoggerUtil.debug("📊 Cargadas " + model.getRowCount() + " calificaciones");
        } catch (Exception ex) {
            mostrarError("Error al cargar: " + ex.getMessage());
            LoggerUtil.errorUsuario(nombreUsuario, "Error al cargar calificaciones", ex);
        }
    }

    private void mostrarDialogoCalificacion(Calificacion cal) {
        JDialog dialog = new JDialog(this, cal == null ? "📝 Nueva Calificación" : "✏️ Modificar Calificación", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        dialog.getContentPane().setBackground(new Color(245, 245, 250));
        dialog.setLayout(null);

        JPanel panelTitulo = UIUtil.crearPanelTitulo(
                cal == null ? "📝 REGISTRAR CALIFICACIÓN" : "✏️ MODIFICAR CALIFICACIÓN",
                new Color(231, 76, 60),
                fuenteEmoji
        );
        panelTitulo.setBounds(20, 10, 460, 40);
        dialog.add(panelTitulo);

        int yBase = 70;
        int labelWidth = 120;
        int campoX = 140;
        int campoWidth = 300;

        JLabel lblMatricula = new JLabel("📋 Matrícula:");
        lblMatricula.setBounds(20, yBase, labelWidth, 25);
        lblMatricula.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblMatricula.setForeground(new Color(52, 73, 94));
        dialog.add(lblMatricula);

        DefaultComboBoxModel<String> comboModel = new DefaultComboBoxModel<>();
        comboModel.addElement("-- Seleccione una matrícula --");

        try {
            List<Matricula> matriculas = matriculaDao.listarTodas();
            for (Matricula m : matriculas) {
                comboModel.addElement(m.getIdMatricula() + " - " + m.getNombreEstudiante() + " - " + m.getNombreCurso());
            }
        } catch (Exception ex) {
            LoggerUtil.error("Error al cargar matrículas", ex);
        }

        JComboBox<String> comboMatricula = new JComboBox<>(comboModel);
        comboMatricula.setBounds(campoX, yBase, campoWidth, 30);
        comboMatricula.setFont(fuenteEmoji.deriveFont(12f));
        comboMatricula.setBackground(Color.WHITE);
        comboMatricula.setBorder(UIUtil.crearBordeCombo());
        dialog.add(comboMatricula);

        if (cal != null) {
            for (int i = 0; i < comboMatricula.getItemCount(); i++) {
                String item = comboMatricula.getItemAt(i);
                if (item.startsWith(cal.getIdMatricula() + " - ")) {
                    comboMatricula.setSelectedIndex(i);
                    comboMatricula.setEnabled(false);
                    break;
                }
            }
        }

        yBase += 45;

        JLabel lblDesc = new JLabel("📝 Descripción:");
        lblDesc.setBounds(20, yBase, labelWidth, 25);
        lblDesc.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblDesc.setForeground(new Color(52, 73, 94));
        dialog.add(lblDesc);

        JTextField txtDesc = new JTextField();
        txtDesc.setBounds(campoX, yBase, campoWidth, 30);
        txtDesc.setFont(fuenteEmoji.deriveFont(12f));
        txtDesc.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtDesc);

        yBase += 45;

        JLabel lblNota = new JLabel("📊 Nota (0-100):");
        lblNota.setBounds(20, yBase, labelWidth, 25);
        lblNota.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblNota.setForeground(new Color(52, 73, 94));
        dialog.add(lblNota);

        JTextField txtNota = new JTextField();
        txtNota.setBounds(campoX, yBase, campoWidth, 30);
        txtNota.setFont(fuenteEmoji.deriveFont(12f));
        txtNota.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtNota);

        yBase += 45;

        JLabel lblPorc = new JLabel("📈 Porcentaje (%):");
        lblPorc.setBounds(20, yBase, labelWidth, 25);
        lblPorc.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblPorc.setForeground(new Color(52, 73, 94));
        dialog.add(lblPorc);

        JTextField txtPorc = new JTextField();
        txtPorc.setBounds(campoX, yBase, campoWidth, 30);
        txtPorc.setFont(fuenteEmoji.deriveFont(12f));
        txtPorc.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtPorc);

        if (cal != null) {
            txtDesc.setText(cal.getDescripcion());
            txtNota.setText(String.valueOf(cal.getNota()));
            txtPorc.setText(String.valueOf(cal.getPorcentaje()));
        }

        yBase += 55;

        JButton btnGuardar = UIUtil.crearBoton("💾 Guardar", new Color(46, 204, 113),
                fuenteEmoji.deriveFont(Font.BOLD, 13f));
        btnGuardar.setBounds(130, yBase, 140, 40);
        dialog.add(btnGuardar);

        JButton btnCancelar = UIUtil.crearBoton("❌ Cancelar", new Color(200, 200, 200),
                fuenteEmoji.deriveFont(13f));
        btnCancelar.setBounds(290, yBase, 120, 40);
        dialog.add(btnCancelar);

        btnGuardar.addActionListener(e -> {
            try {
                if (txtDesc.getText().trim().isEmpty()) {
                    mostrarAdvertencia("Descripción obligatoria.");
                    return;
                }

                String selectedMatricula = (String) comboMatricula.getSelectedItem();
                if (selectedMatricula == null || selectedMatricula.equals("-- Seleccione una matrícula --")) {
                    mostrarAdvertencia("Seleccione una matrícula.");
                    return;
                }

                int idMatricula = Integer.parseInt(selectedMatricula.split(" - ")[0]);
                double nota = Double.parseDouble(txtNota.getText());
                int porcentaje = Integer.parseInt(txtPorc.getText());

                if (nota < 0 || nota > 100) {
                    throw new IllegalArgumentException("Nota entre 0 y 100");
                }
                if (porcentaje < 0 || porcentaje > 100) {
                    throw new IllegalArgumentException("Porcentaje entre 0 y 100");
                }

                if (cal == null) {
                    Calificacion nueva = new Calificacion();
                    nueva.setIdMatricula(idMatricula);
                    nueva.setDescripcion(txtDesc.getText().trim());
                    nueva.setNota(nota);
                    nueva.setPorcentaje(porcentaje);
                    calificacionDao.insertar(nueva);
                    mostrarExito("Calificación agregada.");
                    LoggerUtil.infoUsuario(nombreUsuario, "Agregó calificación para matrícula: " + idMatricula);
                } else {
                    cal.setIdMatricula(idMatricula);
                    cal.setDescripcion(txtDesc.getText().trim());
                    cal.setNota(nota);
                    cal.setPorcentaje(porcentaje);
                    calificacionDao.actualizar(cal);
                    mostrarExito("Calificación modificada.");
                    LoggerUtil.infoUsuario(nombreUsuario, "Modificó calificación ID: " + cal.getIdCalificacion());
                }

                cargarTabla();
                dialog.dispose();
            } catch (Exception ex) {
                mostrarError("Error: " + ex.getMessage());
                LoggerUtil.errorUsuario(nombreUsuario, "Error guardando calificación", ex);
            }
        });

        btnCancelar.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }
}