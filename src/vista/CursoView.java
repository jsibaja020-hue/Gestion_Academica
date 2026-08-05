package vista;

import dao.CursoDAO;
import dao.ProfesorDAO;
import modelo.Curso;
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

public class CursoView extends CRUDView<Curso> {

    private CursoDAO cursoDao;
    private ProfesorDAO profesorDao;

    public CursoView() {
        super(
                ConstantesTexto.GESTION_CURSOS,
                950, 600,
                new String[]{"ID", "Código", "Nombre", "Créditos", "Cupo Máx", "Profesor"}
        );
        cursoDao = new CursoDAO();
        profesorDao = new ProfesorDAO();
        Usuario usuario = controlador.SesionController.getUsuarioActual();
        nombreUsuario = usuario != null ? usuario.getNombreUsuario() : "Desconocido";
        LoggerUtil.infoUsuario(nombreUsuario, "Abrió Gestión de Cursos");
    }

    @Override
    protected Color obtenerColorTitulo() {
        return ColoresUtil.AMARILLO;
    }

    @Override
    protected String obtenerTituloBusqueda() {
        return ConstantesTexto.PANEL_BUSCAR_CURSO;
    }

    @Override
    protected void cargarTabla() throws Exception {
        model.setRowCount(0);
        List<Curso> lista = cursoDao.listarTodos();
        for (Curso c : lista) {
            model.addRow(new Object[]{
                    c.getIdCurso(),
                    c.getCodigo(),
                    c.getNombre(),
                    c.getCreditos(),
                    c.getCupoMaximo(),
                    c.getNombreProfesor() != null ? c.getNombreProfesor() : "Sin asignar"
            });
        }
    }

    @Override
    protected void mostrarDialogo(Curso curso) {
        JDialog dialog = new JDialog(this, curso == null ?
                ConstantesTexto.DIALOG_NUEVO_CURSO :
                ConstantesTexto.DIALOG_MODIFICAR_CURSO, true);
        dialog.setSize(480, 420);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        dialog.getContentPane().setBackground(ColoresUtil.FONDO_CARD);
        dialog.setLayout(null);

        JPanel panelTitulo = UIUtil.crearPanelTitulo(
                curso == null ? ConstantesTexto.DIALOG_NUEVO_CURSO : ConstantesTexto.DIALOG_MODIFICAR_CURSO,
                ColoresUtil.AMARILLO, fuenteEmoji
        );
        panelTitulo.setBounds(20, 10, 440, 40);
        dialog.add(panelTitulo);

        int yBase = 70;
        int labelWidth = 100;
        int campoX = 120;
        int campoWidth = 300;

        JLabel lblCodigo = new JLabel("📌 Código:");
        lblCodigo.setBounds(20, yBase, labelWidth, 25);
        lblCodigo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblCodigo.setForeground(ColoresUtil.GRIS_OSCURO);
        dialog.add(lblCodigo);
        JTextField txtCodigo = new JTextField();
        txtCodigo.setBounds(campoX, yBase, campoWidth, 30);
        txtCodigo.setFont(fuenteEmoji.deriveFont(12f));
        txtCodigo.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtCodigo);
        yBase += 45;

        JLabel lblNombre = new JLabel("📌 Nombre:");
        lblNombre.setBounds(20, yBase, labelWidth, 25);
        lblNombre.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblNombre.setForeground(ColoresUtil.GRIS_OSCURO);
        dialog.add(lblNombre);
        JTextField txtNombre = new JTextField();
        txtNombre.setBounds(campoX, yBase, campoWidth, 30);
        txtNombre.setFont(fuenteEmoji.deriveFont(12f));
        txtNombre.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtNombre);
        yBase += 45;

        JLabel lblCreditos = new JLabel("📌 Créditos:");
        lblCreditos.setBounds(20, yBase, labelWidth, 25);
        lblCreditos.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblCreditos.setForeground(ColoresUtil.GRIS_OSCURO);
        dialog.add(lblCreditos);
        JTextField txtCreditos = new JTextField();
        txtCreditos.setBounds(campoX, yBase, campoWidth, 30);
        txtCreditos.setFont(fuenteEmoji.deriveFont(12f));
        txtCreditos.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtCreditos);
        yBase += 45;

        JLabel lblCupo = new JLabel("📌 Cupo Máximo:");
        lblCupo.setBounds(20, yBase, labelWidth, 25);
        lblCupo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblCupo.setForeground(ColoresUtil.GRIS_OSCURO);
        dialog.add(lblCupo);
        JTextField txtCupo = new JTextField();
        txtCupo.setBounds(campoX, yBase, campoWidth, 30);
        txtCupo.setFont(fuenteEmoji.deriveFont(12f));
        txtCupo.setBorder(UIUtil.crearBordeCampo());
        dialog.add(txtCupo);
        yBase += 45;

        JLabel lblProfesor = new JLabel("👨‍🏫 Profesor:");
        lblProfesor.setBounds(20, yBase, labelWidth, 25);
        lblProfesor.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblProfesor.setForeground(ColoresUtil.GRIS_OSCURO);
        dialog.add(lblProfesor);

        DefaultComboBoxModel<String> modeloProfesores = new DefaultComboBoxModel<>();
        modeloProfesores.addElement("-- Sin asignar --");
        try {
            List<Profesor> profesores = profesorDao.listarTodos();
            for (Profesor p : profesores) {
                modeloProfesores.addElement(p.getId() + " - " + p.getNombreCompleto() + " (" + p.getEspecialidad() + ")");
            }
        } catch (Exception ex) {
            LoggerUtil.error("Error al cargar profesores", ex);
        }

        JComboBox<String> comboProfesores = new JComboBox<>(modeloProfesores);
        comboProfesores.setBounds(campoX, yBase, campoWidth, 30);
        comboProfesores.setFont(fuenteEmoji.deriveFont(12f));
        comboProfesores.setBackground(ColoresUtil.BLANCO);
        comboProfesores.setBorder(UIUtil.crearBordeCombo());
        dialog.add(comboProfesores);

        if (curso != null) {
            txtCodigo.setText(curso.getCodigo());
            txtNombre.setText(curso.getNombre());
            txtCreditos.setText(String.valueOf(curso.getCreditos()));
            txtCupo.setText(String.valueOf(curso.getCupoMaximo()));
            if (curso.getIdProfesor() != null) {
                for (int i = 0; i < comboProfesores.getItemCount(); i++) {
                    String item = comboProfesores.getItemAt(i);
                    if (item.startsWith(curso.getIdProfesor() + " -")) {
                        comboProfesores.setSelectedIndex(i);
                        break;
                    }
                }
            }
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
                if (!FormularioValidador.validarCampoObligatorio(txtCodigo, ConstantesTexto.CAMPO_CODIGO, dialog)) return;
                if (!FormularioValidador.validarCampoObligatorio(txtNombre, ConstantesTexto.CAMPO_NOMBRE_CURSO, dialog)) return;
                if (!FormularioValidador.validarEnteroPositivo(txtCreditos, ConstantesTexto.CAMPO_CREDITOS, dialog)) return;
                if (!FormularioValidador.validarEnteroPositivo(txtCupo, ConstantesTexto.CAMPO_CUPO, dialog)) return;

                Curso c = (curso != null) ? curso : new Curso();
                c.setCodigo(txtCodigo.getText().trim());
                c.setNombre(txtNombre.getText().trim());
                c.setCreditos(Integer.parseInt(txtCreditos.getText()));
                c.setCupoMaximo(Integer.parseInt(txtCupo.getText()));

                int idxProfesor = comboProfesores.getSelectedIndex();
                if (idxProfesor > 0) {
                    String selected = (String) comboProfesores.getSelectedItem();
                    int idProf = Integer.parseInt(selected.split(" - ")[0]);
                    c.setIdProfesor(idProf);
                } else {
                    c.setIdProfesor(null);
                }

                if (curso == null) {
                    cursoDao.insertar(c);
                    mostrarExito("✅ Curso creado exitosamente.");
                    LoggerUtil.infoUsuario(nombreUsuario, "Registró curso: " + c.getCodigo());
                } else {
                    cursoDao.actualizar(c);
                    mostrarExito(ConstantesTexto.EXITO_ACTUALIZAR);
                    LoggerUtil.infoUsuario(nombreUsuario, "Actualizó curso ID: " + c.getIdCurso());
                }
                cargarTablaAsync();
                dialog.dispose();
            } catch (NumberFormatException ex) {
                mostrarAdvertencia("Créditos y cupo deben ser números.");
            } catch (Exception ex) {
                mostrarError(String.format(ConstantesTexto.ERROR_GUARDAR, ex.getMessage()));
                LoggerUtil.errorUsuario(nombreUsuario, "Error guardando curso", ex);
            }
        });

        btnCancelar.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }

    @Override
    protected Curso obtenerEntidadDesdeTabla(int modelRow) {
        int id = (int) model.getValueAt(modelRow, 0);
        try {
            return cursoDao.buscarPorId(id);
        } catch (Exception e) {
            LoggerUtil.error("Error al obtener curso de tabla", e);
            return null;
        }
    }

    @Override
    protected String obtenerNombreEntidad(Curso entity) {
        return entity.getNombre();
    }

    @Override
    protected String obtenerTipoEntidad() {
        return "Curso";
    }

    @Override
    protected void eliminarEntidad(Curso entity) {
        try {
            cursoDao.eliminar(entity.getIdCurso());
        } catch (Exception e) {
            mostrarError(String.format(ConstantesTexto.ERROR_ELIMINAR, e.getMessage()));
            LoggerUtil.errorUsuario(nombreUsuario, "Error al eliminar curso", e);
        }
    }

    @Override
    protected void aplicarFiltroBusqueda(String texto) {
        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texto, 1, 2, 5));
    }
}