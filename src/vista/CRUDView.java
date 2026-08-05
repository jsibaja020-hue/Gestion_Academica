package vista;

import util.ColoresUtil;
import util.ConstantesTexto;
import util.LoggerUtil;
import util.UIUtil;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public abstract class CRUDView<T> extends VentanaBase {

    protected JTable table;
    protected DefaultTableModel model;
    protected TableRowSorter<DefaultTableModel> sorter;
    protected JTextField txtBuscar;
    protected JButton btnAgregar;
    protected JButton btnModificar;
    protected JButton btnEliminar;
    protected JButton btnCerrar;

    private String tituloVentana;
    private String[] columnasTabla;

    public CRUDView(String titulo, int ancho, int alto, String[] columnas) {
        super(titulo, ancho, alto);
        this.tituloVentana = titulo;
        this.columnasTabla = columnas;
        initCRUDComponents();
        initCRUDActions();
        cargarTablaAsync();
    }

    private void initCRUDComponents() {
        JPanel panelTitulo = crearPanelTitulo(this.tituloVentana, obtenerColorTitulo());
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);

        // ============ PANEL BÚSQUEDA ============
        JPanel panelBusqueda = crearPanelBusqueda(obtenerTituloBusqueda());

        JLabel lblBuscar = new JLabel("🔍 Buscar:");
        lblBuscar.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));

        txtBuscar = new JTextField();
        txtBuscar.setPreferredSize(new Dimension(200, 28));
        txtBuscar.setFont(fuenteEmoji.deriveFont(12f));
        txtBuscar.setBorder(UIUtil.crearBordeCampo());

        JButton btnBuscar = crearBoton(ConstantesTexto.BOTON_BUSCAR, ColoresUtil.AZUL);
        JButton btnLimpiar = crearBoton(ConstantesTexto.BOTON_LIMPIAR, ColoresUtil.GRIS);

        panelBusqueda.add(lblBuscar);
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);
        panelBusqueda.add(btnLimpiar);
        panelPrincipal.add(panelBusqueda, BorderLayout.NORTH);

        // ============ TABLA ============
        model = new DefaultTableModel(this.columnasTabla, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(fuenteEmoji.deriveFont(12f));
        table.getTableHeader().setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        table.setSelectionBackground(new Color(52, 152, 219, 50));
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

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane scroll = crearScrollPane(table);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        // ============ PANEL BOTONES INFERIOR ============
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        panelBotones.setBackground(new Color(240, 248, 255));

        btnAgregar = crearBoton(ConstantesTexto.BOTON_AGREGAR, ColoresUtil.AZUL);
        btnModificar = crearBoton(ConstantesTexto.BOTON_MODIFICAR, ColoresUtil.AMARILLO);
        btnEliminar = crearBoton(ConstantesTexto.BOTON_ELIMINAR, ColoresUtil.ROJO);
        btnRefrescar = crearBoton(ConstantesTexto.BOTON_REFRESCAR, ColoresUtil.MORADO);
        btnCerrar = crearBoton(ConstantesTexto.BOTON_CERRAR, ColoresUtil.GRIS);

        lblCargando = new JLabel("");
        lblCargando.setFont(fuenteEmoji.deriveFont(12f));
        lblCargando.setForeground(new Color(52, 73, 94));

        lblCantidad = new JLabel("📊 0 registros");
        lblCantidad.setFont(fuenteEmoji.deriveFont(12f));
        lblCantidad.setForeground(new Color(52, 73, 94));

        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnRefrescar);
        panelBotones.add(lblCargando);
        panelBotones.add(lblCantidad);
        panelBotones.add(btnCerrar);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        // ============ ACCIONES ============
        btnBuscar.addActionListener(e -> {
            String texto = txtBuscar.getText().trim().toLowerCase();
            if (texto.isEmpty()) {
                sorter.setRowFilter(null);
            } else {
                aplicarFiltroBusqueda(texto);
            }
        });

        txtBuscar.addActionListener(e -> btnBuscar.doClick());

        btnLimpiar.addActionListener(e -> {
            txtBuscar.setText("");
            sorter.setRowFilter(null);
        });

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = table.getSelectedRow();
                    if (row >= 0) {
                        btnModificar.doClick();
                    }
                }
            }
        });
    }

    private void initCRUDActions() {
        btnAgregar.addActionListener(e -> {
            mostrarDialogo(null);
            cargarTablaAsync();
        });

        btnModificar.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                T entity = obtenerEntidadDesdeTabla(modelRow);
                if (entity != null) {
                    mostrarDialogo(entity);
                    cargarTablaAsync();
                }
            } else {
                mostrarAdvertencia(ConstantesTexto.ERROR_SELECCIONAR);
            }
        });

        btnEliminar.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                T entity = obtenerEntidadDesdeTabla(modelRow);
                if (entity != null) {
                    String nombre = obtenerNombreEntidad(entity);
                    int confirm = mostrarConfirmacion("¿Eliminar " + obtenerTipoEntidad() + ": " + nombre + "?");
                    if (confirm == JOptionPane.YES_OPTION) {
                        eliminarEntidad(entity);
                        cargarTablaAsync();
                        mostrarExito(ConstantesTexto.EXITO_ELIMINAR);
                        LoggerUtil.infoUsuario(nombreUsuario, "Eliminó " + obtenerTipoEntidad() + ": " + nombre);
                    }
                }
            } else {
                mostrarAdvertencia(ConstantesTexto.ERROR_SELECCIONAR);
            }
        });

        btnRefrescar.addActionListener(e -> {
            cargarTablaAsync();
            mostrarInformacion(ConstantesTexto.INFO_DATOS_ACTUALIZADOS);
        });

        btnCerrar.addActionListener(e -> dispose());
    }

    // ============ CARGA ASÍNCRONA CON INDICADORES ============
    protected void cargarTablaAsync() {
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
                    LoggerUtil.errorUsuario(nombreUsuario, "Error al cargar datos", error);
                } else {
                    mostrarCargado(registros);
                }
            }
        }.execute();
    }

    // ============ MÉTODOS ABSTRACTOS ============
    protected abstract Color obtenerColorTitulo();
    protected abstract String obtenerTituloBusqueda();
    protected abstract void cargarTabla() throws Exception;
    protected abstract void mostrarDialogo(T entity);
    protected abstract T obtenerEntidadDesdeTabla(int modelRow);
    protected abstract String obtenerNombreEntidad(T entity);
    protected abstract String obtenerTipoEntidad();
    protected abstract void eliminarEntidad(T entity);
    protected abstract void aplicarFiltroBusqueda(String texto);
}