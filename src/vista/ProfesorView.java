package vista;

import dao.ProfesorDAO;
import modelo.Profesor;
import modelo.Usuario;
import util.ColoresUtil;
import util.ConstantesTexto;
import util.FormularioValidador;
import util.LoggerUtil;
import util.UIUtil;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ProfesorView extends CRUDView<Profesor> {

    private ProfesorDAO dao;

    public ProfesorView() {
        super(
                ConstantesTexto.GESTION_PROFESORES,
                1000, 600,
                new String[]{"ID", "Nombre", "Apellido", "Email", "Teléfono", "Dirección", "Especialidad", "Título"}
        );
        dao = new ProfesorDAO();
        Usuario usuario = controlador.SesionController.getUsuarioActual();
        nombreUsuario = usuario != null ? usuario.getNombreUsuario() : "Desconocido";
        LoggerUtil.infoUsuario(nombreUsuario, "Abrió Gestión de Profesores");
    }

    @Override
    protected Color obtenerColorTitulo() {
        return ColoresUtil.VERDE;
    }

    @Override
    protected String obtenerTituloBusqueda() {
        return ConstantesTexto.PANEL_BUSCAR_PROFESOR;
    }

    @Override
    protected void cargarTabla() throws Exception {
        model.setRowCount(0);
        List<Profesor> lista = dao.listarTodos();
        for (Profesor p : lista) {
            model.addRow(new Object[]{
                    p.getId(), p.getNombre(), p.getApellido(), p.getEmail(),
                    p.getTelefono(), p.getDireccion(), p.getEspecialidad(), p.getTitulo()
            });
        }
    }

    @Override
    protected void mostrarDialogo(Profesor prof) {
        JDialog dialog = new JDialog(this, prof == null ?
                ConstantesTexto.DIALOG_NUEVO_PROFESOR :
                ConstantesTexto.DIALOG_MODIFICAR_PROFESOR, true);
        dialog.setSize(480, 520);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        dialog.getContentPane().setBackground(new Color(245, 245, 250));
        dialog.setLayout(null);

        JPanel panelTitulo = UIUtil.crearPanelTitulo(
                prof == null ? ConstantesTexto.DIALOG_NUEVO_PROFESOR : ConstantesTexto.DIALOG_MODIFICAR_PROFESOR,
                ColoresUtil.VERDE, fuenteEmoji
        );
        panelTitulo.setBounds(20, 10, 440, 40);
        dialog.add(panelTitulo);

        int yBase = 70;
        int labelWidth = 100;
        int campoX = 120;
        int campoWidth = 300;

        JLabel lblNombre = new JLabel("📌 Nombre:");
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

        JLabel lblApellido = new JLabel("📌 Apellido:");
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

        JLabel lblEmail = new JLabel("📧 Email:");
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

        JLabel lblTelefono = new JLabel("📱 Teléfono:");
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

        JLabel lblDireccion = new JLabel("📍 Dirección:");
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

        JLabel lblEspecialidad = new JLabel("🎯 Especialidad:");
        lblEspecialidad.setBounds(20, yBase, labelWidth, 25);
        lblEspecialidad.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblEspecialidad.setForeground(new Color(52, 73, 94));
        dialog.add(lblEspecialidad);

        JTextField txtEspecialidad = new JTextField();
        txtEspecialidad.setBounds(campoX, yBase, campoWidth, 30);
        txtEspecialidad.setFont(fuenteEmoji.deriveFont(12f));
        txtEspecialidad.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtEspecialidad);
        yBase += 45;

        JLabel lblTitulo = new JLabel("📜 Título:");
        lblTitulo.setBounds(20, yBase, labelWidth, 25);
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblTitulo.setForeground(new Color(52, 73, 94));
        dialog.add(lblTitulo);

        JTextField txtTitulo = new JTextField();
        txtTitulo.setBounds(campoX, yBase, campoWidth, 30);
        txtTitulo.setFont(fuenteEmoji.deriveFont(12f));
        txtTitulo.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtTitulo);

        if (prof != null) {
            txtNombre.setText(prof.getNombre());
            txtApellido.setText(prof.getApellido());
            txtEmail.setText(prof.getEmail());
            txtTelefono.setText(prof.getTelefono());
            txtDireccion.setText(prof.getDireccion());
            txtEspecialidad.setText(prof.getEspecialidad());
            txtTitulo.setText(prof.getTitulo());
        }

        yBase += 55;

        JButton btnGuardar = UIUtil.crearBoton(ConstantesTexto.BOTON_GUARDAR, ColoresUtil.VERDE,
                fuenteEmoji.deriveFont(Font.BOLD, 13f));
        btnGuardar.setBounds(130, yBase, 130, 40);
        dialog.add(btnGuardar);

        JButton btnCancelar = UIUtil.crearBoton(ConstantesTexto.BOTON_CANCELAR, ColoresUtil.GRIS,
                fuenteEmoji.deriveFont(13f));
        btnCancelar.setBounds(280, yBase, 120, 40);
        dialog.add(btnCancelar);

        btnGuardar.addActionListener(e -> {
            try {
                if (!FormularioValidador.validarCampoObligatorio(txtNombre, ConstantesTexto.CAMPO_NOMBRE, dialog)) return;
                if (!FormularioValidador.validarCampoObligatorio(txtApellido, ConstantesTexto.CAMPO_APELLIDO, dialog)) return;
                if (!FormularioValidador.validarEmail(txtEmail, dialog)) return;

                if (prof == null) {
                    Profesor nuevo = new Profesor();
                    nuevo.setNombre(txtNombre.getText().trim());
                    nuevo.setApellido(txtApellido.getText().trim());
                    nuevo.setEmail(txtEmail.getText().trim());
                    nuevo.setTelefono(txtTelefono.getText().trim());
                    nuevo.setDireccion(txtDireccion.getText().trim());
                    nuevo.setEspecialidad(txtEspecialidad.getText().trim());
                    nuevo.setTitulo(txtTitulo.getText().trim());
                    dao.insertar(nuevo);
                    mostrarExito("✅ Profesor registrado exitosamente!\n\n" +
                            "👤 Usuario: " + nuevo.getNombreUsuario() + "\n" +
                            "🔑 Contraseña: " + nuevo.getContrasenaTemporal());
                    LoggerUtil.infoUsuario(nombreUsuario, "Registró profesor: " + nuevo.getNombreUsuario());
                } else {
                    prof.setNombre(txtNombre.getText().trim());
                    prof.setApellido(txtApellido.getText().trim());
                    prof.setEmail(txtEmail.getText().trim());
                    prof.setTelefono(txtTelefono.getText().trim());
                    prof.setDireccion(txtDireccion.getText().trim());
                    prof.setEspecialidad(txtEspecialidad.getText().trim());
                    prof.setTitulo(txtTitulo.getText().trim());
                    dao.actualizar(prof);
                    mostrarExito(ConstantesTexto.EXITO_ACTUALIZAR);
                    LoggerUtil.infoUsuario(nombreUsuario, "Actualizó profesor ID: " + prof.getId());
                }
                cargarTablaAsync();
                dialog.dispose();
            } catch (Exception ex) {
                mostrarError("Error al guardar: " + ex.getMessage());
                LoggerUtil.errorUsuario(nombreUsuario, "Error guardando profesor", ex);
            }
        });

        btnCancelar.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }

    @Override
    protected Profesor obtenerEntidadDesdeTabla(int modelRow) {
        int id = (int) model.getValueAt(modelRow, 0);
        try {
            return dao.buscarPorId(id);
        } catch (Exception e) {
            LoggerUtil.error("Error al obtener profesor de tabla", e);
            return null;
        }
    }

    @Override
    protected String obtenerNombreEntidad(Profesor entity) {
        return entity.getNombre() + " " + entity.getApellido();
    }

    @Override
    protected String obtenerTipoEntidad() {
        return "Profesor";
    }

    @Override
    protected void eliminarEntidad(Profesor entity) {
        try {
            dao.eliminar(entity.getId());
        } catch (Exception e) {
            mostrarError("Error al eliminar: " + e.getMessage());
            LoggerUtil.errorUsuario(nombreUsuario, "Error al eliminar profesor", e);
        }
    }

    @Override
    protected void aplicarFiltroBusqueda(String texto) {
        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texto, 1, 2, 3, 6, 7));
    }
}