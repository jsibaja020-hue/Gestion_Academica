package vista;

import controlador.SesionController;
import dao.CursoDAO;
import dao.EstudianteDAO;
import dao.MatriculaDAO;
import modelo.Curso;
import modelo.Estudiante;
import modelo.Matricula;
import modelo.Usuario;
import util.ColoresUtil;
import util.LoggerUtil;
import util.UIUtil;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MatriculaView extends VentanaBase {

    private JTable table;
    private DefaultTableModel model;
    private javax.swing.table.TableRowSorter<DefaultTableModel> sorter;
    private MatriculaDAO matriculaDao;
    private EstudianteDAO estudianteDao;
    private CursoDAO cursoDao;
    private JTextField txtBuscar;
    private JComboBox<String> comboEstado;
    private JButton btnMatricular;
    private JButton btnCancelar;
    private JButton btnRefrescar;
    private JButton btnCerrar;

    public MatriculaView() {
        super("📝 Gestión de Matrículas", 1050, 600);
        matriculaDao = new MatriculaDAO();
        estudianteDao = new EstudianteDAO();
        cursoDao = new CursoDAO();

        Usuario usuario = SesionController.getUsuarioActual();
        if (usuario != null) {
            nombreUsuario = usuario.getNombreUsuario();
        }

        initComponents();
        cargarTablaAsync();
        LoggerUtil.infoUsuario(nombreUsuario != null ? nombreUsuario : "Desconocido", "Abrió Gestión de Matrículas");
    }

    private void initComponents() {
        // ============ TÍTULO ============
        JPanel panelTitulo = crearPanelTitulo("📝 GESTIÓN DE MATRÍCULAS", new Color(155, 89, 182));
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);

        // ============ PANEL BÚSQUEDA ============
        JPanel panelBusqueda = crearPanelBusqueda("Buscar matrícula");

        JLabel lblBuscar = new JLabel("🔍 Buscar:");
        lblBuscar.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));

        txtBuscar = new JTextField();
        txtBuscar.setPreferredSize(new Dimension(200, 28));
        txtBuscar.setFont(fuenteEmoji.deriveFont(12f));
        txtBuscar.setBorder(UIUtil.crearBordeCampo());

        JButton btnBuscar = crearBoton("🔍 Buscar", new Color(52, 152, 219));
        JButton btnLimpiar = crearBoton("🧹 Limpiar", new Color(149, 165, 166));

        JLabel lblEstado = new JLabel("📌 Estado:");
        lblEstado.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));

        comboEstado = new JComboBox<>();
        comboEstado.setPreferredSize(new Dimension(100, 28));
        comboEstado.addItem("Todos");
        comboEstado.addItem("activa");
        comboEstado.addItem("cancelada");
        comboEstado.addItem("finalizada");

        panelBusqueda.add(lblBuscar);
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);
        panelBusqueda.add(btnLimpiar);
        panelBusqueda.add(lblEstado);
        panelBusqueda.add(comboEstado);
        panelPrincipal.add(panelBusqueda, BorderLayout.NORTH);

        // ============ TABLA ============
        model = new DefaultTableModel(
                new String[]{"ID Matrícula", "Estudiante", "Curso", "Fecha", "Estado"}, 0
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
        table.setSelectionBackground(new Color(155, 89, 182, 50));
        table.setSelectionForeground(Color.BLACK);

        table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 250));
                }
                return c;
            }
        });

        sorter = new javax.swing.table.TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane scroll = crearScrollPane(table);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        // ============ PANEL BOTONES INFERIOR ============
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        panelBotones.setBackground(new Color(240, 248, 255));

        btnMatricular = crearBoton("➕ Matricular", new Color(46, 204, 113));
        btnCancelar = crearBoton("❌ Cancelar Matrícula", new Color(231, 76, 60));
        btnRefrescar = crearBoton("🔄 Refrescar", new Color(155, 89, 182));
        btnCerrar = crearBoton("🚪 Cerrar", new Color(149, 165, 166));

        // ✅ INDICADORES
        lblCargando = new JLabel("");
        lblCargando.setFont(fuenteEmoji.deriveFont(12f));
        lblCargando.setForeground(new Color(52, 73, 94));

        lblCantidad = new JLabel("📊 0 registros");
        lblCantidad.setFont(fuenteEmoji.deriveFont(12f));
        lblCantidad.setForeground(new Color(52, 73, 94));

        panelBotones.add(btnMatricular);
        panelBotones.add(btnCancelar);
        panelBotones.add(btnRefrescar);
        panelBotones.add(lblCargando);
        panelBotones.add(lblCantidad);
        panelBotones.add(btnCerrar);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        // ============ ACCIONES ============
        btnMatricular.addActionListener(e -> mostrarDialogoMatricula());

        btnCancelar.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                int idMat = (int) model.getValueAt(modelRow, 0);
                String estudiante = (String) model.getValueAt(modelRow, 1);
                String curso = (String) model.getValueAt(modelRow, 2);
                int confirm = mostrarConfirmacion("¿Cancelar matrícula de " + estudiante + " en " + curso + "?");
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        Matricula m = matriculaDao.buscarPorId(idMat);
                        if (m != null) {
                            m.setEstado("cancelada");
                            matriculaDao.actualizar(m);
                            cargarTablaAsync();
                            mostrarExito("✅ Matrícula cancelada.");
                            LoggerUtil.infoUsuario(nombreUsuario, "Canceló matrícula ID: " + idMat);
                        }
                    } catch (Exception ex) {
                        mostrarError("Error: " + ex.getMessage());
                        LoggerUtil.errorUsuario(nombreUsuario, "Error al cancelar matrícula", ex);
                    }
                }
            } else {
                mostrarAdvertencia("Seleccione una matrícula.");
            }
        });

        btnRefrescar.addActionListener(e -> {
            cargarTablaAsync();
            mostrarInformacion("✅ Datos actualizados.");
        });

        btnCerrar.addActionListener(e -> dispose());

        btnBuscar.addActionListener(e -> {
            String texto = txtBuscar.getText().trim().toLowerCase();
            String estado = (String) comboEstado.getSelectedItem();
            if (texto.isEmpty() && estado.equals("Todos")) {
                sorter.setRowFilter(null);
            } else {
                List<javax.swing.RowFilter<Object, Object>> filters = new ArrayList<>();
                if (!texto.isEmpty()) {
                    filters.add(javax.swing.RowFilter.regexFilter("(?i)" + texto, 1, 2));
                }
                if (!estado.equals("Todos")) {
                    filters.add(javax.swing.RowFilter.regexFilter("(?i)" + estado, 4));
                }
                sorter.setRowFilter(javax.swing.RowFilter.andFilter(filters));
            }
        });

        txtBuscar.addActionListener(e -> btnBuscar.doClick());

        btnLimpiar.addActionListener(e -> {
            txtBuscar.setText("");
            comboEstado.setSelectedIndex(0);
            sorter.setRowFilter(null);
        });
    }

    // ============ CARGAR TABLA ============
    private void cargarTabla() throws Exception {
        model.setRowCount(0);
        List<Matricula> lista = matriculaDao.listarTodas();
        for (Matricula m : lista) {
            model.addRow(new Object[]{
                    m.getIdMatricula(),
                    m.getNombreEstudiante(),
                    m.getNombreCurso(),
                    m.getFechaMatricula(),
                    m.getEstado()
            });
        }
    }

    // ✅ SOBRECARGA PARA USAR INDICADORES
    private void cargarTablaAsync() {
        mostrarCargando();
        new SwingWorker<Void, Void>() {
            private int registros = 0;
            private Exception error = null;

            @Override
            protected Void doInBackground() throws Exception {
                try {
                    cargarTabla();
                    registros = model.getRowCount();
                } catch (Exception ex) {
                    error = ex;
                }
                return null;
            }

            @Override
            protected void done() {
                if (error != null) {
                    mostrarErrorCarga(error.getMessage());
                    LoggerUtil.errorUsuario(nombreUsuario, "Error al cargar matrículas", error);
                } else {
                    mostrarCargado(registros);
                }
            }
        }.execute();
    }

    // ============ DIÁLOGO NUEVA MATRÍCULA ============
    private void mostrarDialogoMatricula() {
        JDialog dialog = new JDialog(this, "📝 Nueva Matrícula", true);
        dialog.setSize(480, 380);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        dialog.getContentPane().setBackground(new Color(245, 245, 250));
        dialog.setLayout(null);

        JPanel panelTitulo = UIUtil.crearPanelTitulo("📝 REGISTRAR MATRÍCULA", new Color(155, 89, 182), fuenteEmoji);
        panelTitulo.setBounds(20, 10, 440, 40);
        dialog.add(panelTitulo);

        int yBase = 70;
        int labelWidth = 100;
        int campoX = 120;
        int campoWidth = 300;

        JLabel lblEstudiante = new JLabel("🎓 Estudiante:");
        lblEstudiante.setBounds(20, yBase, labelWidth, 25);
        lblEstudiante.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblEstudiante.setForeground(new Color(52, 73, 94));
        dialog.add(lblEstudiante);

        DefaultComboBoxModel<String> modeloEstudiantes = new DefaultComboBoxModel<>();
        modeloEstudiantes.addElement("-- Seleccione un estudiante --");

        try {
            List<Estudiante> estudiantes = estudianteDao.listarTodos();
            for (Estudiante e : estudiantes) {
                modeloEstudiantes.addElement(e.getId() + " - " + e.getNombre() + " " + e.getApellido() + " (" + e.getCarnet() + ")");
            }
        } catch (Exception ex) {
            LoggerUtil.error("Error al cargar estudiantes", ex);
        }

        JComboBox<String> comboEstudiantes = new JComboBox<>(modeloEstudiantes);
        comboEstudiantes.setBounds(campoX, yBase, campoWidth, 30);
        comboEstudiantes.setFont(fuenteEmoji.deriveFont(12f));
        comboEstudiantes.setBackground(Color.WHITE);
        comboEstudiantes.setBorder(UIUtil.crearBordeCombo());
        dialog.add(comboEstudiantes);

        yBase += 45;

        JLabel lblCurso = new JLabel("📚 Curso:");
        lblCurso.setBounds(20, yBase, labelWidth, 25);
        lblCurso.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblCurso.setForeground(new Color(52, 73, 94));
        dialog.add(lblCurso);

        DefaultComboBoxModel<String> modeloCursos = new DefaultComboBoxModel<>();
        modeloCursos.addElement("-- Seleccione un curso --");

        try {
            MatriculaDAO matDao = new MatriculaDAO();
            List<Curso> cursos = cursoDao.listarTodos();
            for (Curso c : cursos) {
                int matriculados = matDao.contarMatriculadosEnCurso(c.getIdCurso());
                int disponibles = c.getCupoMaximo() - matriculados;
                String estadoCupo = disponibles > 0 ? "(" + disponibles + " cupos)" : "🟥 CUPO LLENO";
                modeloCursos.addElement(c.getIdCurso() + " - " + c.getCodigo() + " - " + c.getNombre() + " " + estadoCupo);
            }
        } catch (Exception ex) {
            LoggerUtil.error("Error al cargar cursos", ex);
        }

        JComboBox<String> comboCursos = new JComboBox<>(modeloCursos);
        comboCursos.setBounds(campoX, yBase, campoWidth, 30);
        comboCursos.setFont(fuenteEmoji.deriveFont(12f));
        comboCursos.setBackground(Color.WHITE);
        comboCursos.setBorder(UIUtil.crearBordeCombo());
        dialog.add(comboCursos);

        yBase += 45;

        JLabel lblInfo = new JLabel("ℹ️ Seleccione un estudiante y un curso con cupo disponible");
        lblInfo.setBounds(20, yBase, 400, 25);
        lblInfo.setFont(fuenteEmoji.deriveFont(11f));
        lblInfo.setForeground(Color.GRAY);
        dialog.add(lblInfo);

        yBase += 55;

        JButton btnMatricular = UIUtil.crearBoton("✅ Matricular", new Color(46, 204, 113), fuenteEmoji.deriveFont(Font.BOLD, 13f));
        btnMatricular.setBounds(130, yBase, 130, 40);
        dialog.add(btnMatricular);

        JButton btnCancelar = UIUtil.crearBoton("❌ Cancelar", new Color(200, 200, 200), fuenteEmoji.deriveFont(13f));
        btnCancelar.setBounds(280, yBase, 120, 40);
        dialog.add(btnCancelar);

        btnMatricular.addActionListener(e -> {
            try {
                int idxEstudiante = comboEstudiantes.getSelectedIndex();
                int idxCurso = comboCursos.getSelectedIndex();

                if (idxEstudiante <= 0) {
                    mostrarAdvertencia("Seleccione un estudiante.");
                    return;
                }
                if (idxCurso <= 0) {
                    mostrarAdvertencia("Seleccione un curso.");
                    return;
                }

                String estudianteSeleccionado = (String) comboEstudiantes.getSelectedItem();
                String cursoSeleccionado = (String) comboCursos.getSelectedItem();

                int idEst = Integer.parseInt(estudianteSeleccionado.split(" - ")[0]);
                int idCur = Integer.parseInt(cursoSeleccionado.split(" - ")[0]);

                MatriculaDAO matDao = new MatriculaDAO();
                int matriculados = matDao.contarMatriculadosEnCurso(idCur);
                Curso cur = cursoDao.buscarPorId(idCur);
                if (matriculados >= cur.getCupoMaximo()) {
                    mostrarAdvertencia("⚠️ Curso sin cupo disponible.");
                    return;
                }

                Matricula m = new Matricula();
                m.setIdEstudiante(idEst);
                m.setIdCurso(idCur);
                m.setFechaMatricula(Date.valueOf(LocalDate.now()));
                m.setEstado("activa");
                matDao.insertar(m);
                cargarTablaAsync();
                dialog.dispose();
                mostrarExito("✅ Matrícula realizada exitosamente.");
                LoggerUtil.infoUsuario(nombreUsuario, "Registró matrícula: Estudiante " + idEst + " en Curso " + idCur);
            } catch (Exception ex) {
                mostrarError("Error: " + ex.getMessage());
                LoggerUtil.errorUsuario(nombreUsuario, "Error al registrar matrícula", ex);
            }
        });

        btnCancelar.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }
}