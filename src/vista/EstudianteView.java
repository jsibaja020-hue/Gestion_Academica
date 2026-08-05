package vista;

import dao.EstudianteDAO;
import modelo.Estudiante;
import modelo.Usuario;
import util.ColoresUtil;
import util.ConstantesTexto;
import util.FormularioValidador;
import util.LoggerUtil;
import util.UIUtil;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class EstudianteView extends CRUDView<Estudiante> {
    private EstudianteDAO dao;

    public EstudianteView() {
        super(
                ConstantesTexto.GESTION_ESTUDIANTES,
                1000, 600,
                new String[]{"ID", "Nombre", "Apellido", "Email", "Teléfono", "Dirección", "Carnet", "Fecha Nac."}
        );
        dao = new EstudianteDAO();
        Usuario usuario = controlador.SesionController.getUsuarioActual();
        nombreUsuario = usuario != null ? usuario.getNombreUsuario() : "Desconocido";
        LoggerUtil.infoUsuario(nombreUsuario, "Abrió Gestión de Estudiantes");
    }

    @Override
    protected Color obtenerColorTitulo() {
        return ColoresUtil.AZUL;
    }

    @Override
    protected String obtenerTituloBusqueda() {
        return ConstantesTexto.PANEL_BUSCAR_ESTUDIANTE;
    }

    @Override
    protected void cargarTabla() throws Exception {
        model.setRowCount(0);
        List<Estudiante> lista = dao.listarTodos();
        for (Estudiante e : lista) {
            model.addRow(new Object[]{
                    e.getId(), e.getNombre(), e.getApellido(), e.getEmail(),
                    e.getTelefono(), e.getDireccion(), e.getCarnet(), e.getFechaNacimiento()
            });
        }
    }

    @Override
    protected void mostrarDialogo(Estudiante est) {
        JDialog dialog = new JDialog(this, est == null ?
                ConstantesTexto.DIALOG_NUEVO_ESTUDIANTE :
                ConstantesTexto.DIALOG_MODIFICAR_ESTUDIANTE, true);
        dialog.setSize(480, 520);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        dialog.getContentPane().setBackground(new Color(245, 245, 250));
        dialog.setLayout(null);

        JPanel panelTitulo = UIUtil.crearPanelTitulo(
                est == null ? ConstantesTexto.DIALOG_NUEVO_ESTUDIANTE :
                        ConstantesTexto.DIALOG_MODIFICAR_ESTUDIANTE,
                ColoresUtil.AZUL, fuenteEmoji
        );
        panelTitulo.setBounds(20, 10, 440, 40);
        dialog.add(panelTitulo);

        int yBase = 70;
        int labelWidth = 100;
        int campoX = 120;
        int campoWidth = 300;

        // ============ NOMBRE ============
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, yBase, labelWidth, 25);
        lblNombre.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblNombre.setForeground(new Color(52, 73, 94));
        dialog.add(lblNombre);

        JTextField txtNombre = new JTextField();
        txtNombre.setBounds(campoX, yBase, campoWidth, 30);
        txtNombre.setFont(fuenteEmoji.deriveFont(12f));
        txtNombre.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtNombre);
        yBase += 45;

        // ============ APELLIDO ============
        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(20, yBase, labelWidth, 25);
        lblApellido.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblApellido.setForeground(new Color(52, 73, 94));
        dialog.add(lblApellido);

        JTextField txtApellido = new JTextField();
        txtApellido.setBounds(campoX, yBase, campoWidth, 30);
        txtApellido.setFont(fuenteEmoji.deriveFont(12f));
        txtApellido.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtApellido);
        yBase += 45;

        // ============ EMAIL ============
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(20, yBase, labelWidth, 25);
        lblEmail.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblEmail.setForeground(new Color(52, 73, 94));
        dialog.add(lblEmail);

        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(campoX, yBase, campoWidth, 30);
        txtEmail.setFont(fuenteEmoji.deriveFont(12f));
        txtEmail.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtEmail);
        yBase += 45;

        // ============ TELÉFONO ============
        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(20, yBase, labelWidth, 25);
        lblTelefono.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblTelefono.setForeground(new Color(52, 73, 94));
        dialog.add(lblTelefono);

        JTextField txtTelefono = new JTextField();
        txtTelefono.setBounds(campoX, yBase, campoWidth, 30);
        txtTelefono.setFont(fuenteEmoji.deriveFont(12f));
        txtTelefono.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtTelefono);
        yBase += 45;

        // ============ DIRECCIÓN ============
        JLabel lblDireccion = new JLabel("Dirección:");
        lblDireccion.setBounds(20, yBase, labelWidth, 25);
        lblDireccion.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblDireccion.setForeground(new Color(52, 73, 94));
        dialog.add(lblDireccion);

        JTextField txtDireccion = new JTextField();
        txtDireccion.setBounds(campoX, yBase, campoWidth, 30);
        txtDireccion.setFont(fuenteEmoji.deriveFont(12f));
        txtDireccion.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtDireccion);
        yBase += 45;

        // ============ CARNET ============
        JLabel lblCarnet = new JLabel("Carnet:");
        lblCarnet.setBounds(20, yBase, labelWidth, 25);
        lblCarnet.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblCarnet.setForeground(new Color(52, 73, 94));
        dialog.add(lblCarnet);

        JTextField txtCarnet = new JTextField();
        txtCarnet.setBounds(campoX, yBase, campoWidth, 30);
        txtCarnet.setFont(fuenteEmoji.deriveFont(12f));
        txtCarnet.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtCarnet);
        yBase += 45;

        // ============ FECHA NACIMIENTO ============
        JLabel lblFecha = new JLabel("Fecha Nac:");
        lblFecha.setBounds(20, yBase, labelWidth, 25);
        lblFecha.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblFecha.setForeground(new Color(52, 73, 94));
        dialog.add(lblFecha);

        JTextField txtFecha = new JTextField();
        txtFecha.setBounds(campoX, yBase, campoWidth, 30);
        txtFecha.setFont(fuenteEmoji.deriveFont(12f));
        txtFecha.setBorder(UIUtil.crearBordeCampo());
        txtFecha.setToolTipText("Formatos aceptados: YYYY-MM-DD, DDMMYYYY, DD/MM/YYYY, DD-MM-YYYY");
        dialog.add(txtFecha);

        // ============ CARGAR DATOS SI ES MODIFICACIÓN ============
        if (est != null) {
            txtNombre.setText(est.getNombre());
            txtApellido.setText(est.getApellido());
            txtEmail.setText(est.getEmail());
            txtTelefono.setText(est.getTelefono());
            txtDireccion.setText(est.getDireccion());
            txtCarnet.setText(est.getCarnet());
            txtFecha.setText(est.getFechaNacimiento());
        }

        yBase += 55;

        // ============ BOTONES ============
        JButton btnGuardar = UIUtil.crearBoton(ConstantesTexto.BOTON_GUARDAR, ColoresUtil.VERDE, fuenteEmoji.deriveFont(Font.BOLD, 13f));
        btnGuardar.setBounds(130, yBase, 130, 40);
        dialog.add(btnGuardar);

        JButton btnCancelar = UIUtil.crearBoton(ConstantesTexto.BOTON_CANCELAR, ColoresUtil.GRIS, fuenteEmoji.deriveFont(13f));
        btnCancelar.setBounds(280, yBase, 120, 40);
        dialog.add(btnCancelar);

        // ============ ACCIÓN GUARDAR ============
        btnGuardar.addActionListener(e -> {
            try {
                if (!FormularioValidador.validarCampoObligatorio(txtNombre, ConstantesTexto.CAMPO_NOMBRE, dialog)) return;
                if (!FormularioValidador.validarCampoObligatorio(txtApellido, ConstantesTexto.CAMPO_APELLIDO, dialog)) return;
                if (!FormularioValidador.validarEmail(txtEmail, dialog)) return;
                if (!FormularioValidador.validarCarnet(txtCarnet, dialog)) return;

                String fechaInput = txtFecha.getText().trim();
                String fechaFormateada = formatearFecha(fechaInput);

                if (est == null) {
                    Estudiante nuevo = new Estudiante();
                    nuevo.setNombre(txtNombre.getText().trim());
                    nuevo.setApellido(txtApellido.getText().trim());
                    nuevo.setEmail(txtEmail.getText().trim());
                    nuevo.setTelefono(txtTelefono.getText().trim());
                    nuevo.setDireccion(txtDireccion.getText().trim());
                    nuevo.setCarnet(txtCarnet.getText().trim());
                    nuevo.setFechaNacimiento(fechaFormateada);
                    dao.insertar(nuevo);
                    mostrarExito(" Estudiante registrado exitosamente!\n\n" +
                            " Usuario: " + nuevo.getNombreUsuario() + "\n" +
                            " Contraseña: " + nuevo.getContrasenaTemporal());
                    LoggerUtil.infoUsuario(nombreUsuario, "Registró estudiante: " + nuevo.getNombreUsuario());
                } else {
                    est.setNombre(txtNombre.getText().trim());
                    est.setApellido(txtApellido.getText().trim());
                    est.setEmail(txtEmail.getText().trim());
                    est.setTelefono(txtTelefono.getText().trim());
                    est.setDireccion(txtDireccion.getText().trim());
                    est.setCarnet(txtCarnet.getText().trim());
                    est.setFechaNacimiento(fechaFormateada);
                    dao.actualizar(est);
                    mostrarExito(ConstantesTexto.EXITO_ACTUALIZAR);
                    LoggerUtil.infoUsuario(nombreUsuario, "Actualizó estudiante ID: " + est.getId());
                }
                cargarTablaAsync();
                dialog.dispose();
            } catch (Exception ex) {
                mostrarError("Error al guardar: " + ex.getMessage());
                LoggerUtil.errorUsuario(nombreUsuario, "Error guardando estudiante", ex);
            }
        });

        btnCancelar.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }

    private String formatearFecha(String fecha) {
        if (fecha == null || fecha.trim().isEmpty()) {
            return fecha;
        }

        fecha = fecha.trim();

        //  Formato YYYY-MM-DD (ya está bien)
        if (fecha.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return fecha;
        }

        return fecha;
    }

    @Override
    protected Estudiante obtenerEntidadDesdeTabla(int modelRow) {
        int id = (int) model.getValueAt(modelRow, 0);
        try {
            return dao.buscarPorId(id);
        } catch (Exception e) {
            LoggerUtil.error("Error al obtener estudiante de tabla", e);
            return null;
        }
    }

    @Override
    protected String obtenerNombreEntidad(Estudiante entity) {
        return entity.getNombre() + " " + entity.getApellido();
    }

    @Override
    protected String obtenerTipoEntidad() {
        return "Estudiante";
    }

    @Override
    protected void eliminarEntidad(Estudiante entity) {
        try {
            dao.eliminar(entity.getId());
        } catch (Exception e) {
            mostrarError("Error al eliminar: " + e.getMessage());
            LoggerUtil.errorUsuario(nombreUsuario, "Error al eliminar estudiante", e);
        }
    }

    @Override
    protected void aplicarFiltroBusqueda(String texto) {
        sorter.setRowFilter(javax.swing.RowFilter.regexFilter("(?i)" + texto, 1, 2, 3, 6));
    }
}