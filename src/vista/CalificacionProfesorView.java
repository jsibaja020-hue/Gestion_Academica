package vista;

import dao.CalificacionDAO;
import modelo.Calificacion;
import util.FuenteUtil;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CalificacionProfesorView extends JDialog {
    private int idMatricula;
    private JTable table;
    private DefaultTableModel model;
    private CalificacionDAO dao;
    private Font fuenteEmoji;

    public CalificacionProfesorView(int idMatricula) {
        fuenteEmoji = FuenteUtil.obtenerFuenteEmoji();
        setTitle("📊 Gestión de Notas - Matrícula #" + idMatricula);
        this.idMatricula = idMatricula;
        this.dao = new CalificacionDAO();
        setSize(650, 500);
        setLocationRelativeTo(null);
        setModal(true);
        setMinimumSize(new Dimension(550, 400));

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
                GradientPaint gp = new GradientPaint(0, 0, new Color(46, 204, 113),
                        getWidth(), 0, new Color(39, 174, 96));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            }
        };
        panelTitulo.setPreferredSize(new Dimension(0, 45));
        panelTitulo.setOpaque(false);
        panelTitulo.setLayout(new BorderLayout());
        panelTitulo.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        JLabel lblTitulo = new JLabel("📊 GESTIÓN DE NOTAS - MATRÍCULA #" + idMatricula);
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 16f));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelTitulo.add(lblTitulo, BorderLayout.CENTER);
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID", "Descripción", "Nota", "Porcentaje"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(fuenteEmoji.deriveFont(13f));
        table.getTableHeader().setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.setBackground(new Color(240, 248, 255));

        JButton btnAgregar = crearBoton("➕ Agregar Nota", new Color(52, 152, 219));
        JButton btnModificar = crearBoton("✏️ Modificar", new Color(241, 196, 15));
        JButton btnEliminar = crearBoton("🗑️ Eliminar", new Color(231, 76, 60));
        JButton btnRefrescar = crearBoton("🔄 Refrescar", new Color(155, 89, 182));
        JButton btnCerrar = crearBoton("🚪 Cerrar", new Color(149, 165, 166));

        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnRefrescar);
        panelBotones.add(btnCerrar);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> mostrarDialogoCalificacion(null));
        btnModificar.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int id = (int) model.getValueAt(row, 0);
                try {
                    Calificacion c = dao.buscarPorId(id);
                    if (c != null) mostrarDialogoCalificacion(c);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
                }
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Seleccione una calificación.");
            }
        });
        btnEliminar.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int id = (int) model.getValueAt(row, 0);
                int confirm = JOptionPane.showConfirmDialog(this,
                        "¿Eliminar calificación?",
                        "Confirmar",
                        JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        dao.eliminar(id);
                        cargarCalificaciones();
                        JOptionPane.showMessageDialog(this, "✅ Nota eliminada.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Seleccione una calificación.");
            }
        });
        btnRefrescar.addActionListener(e -> cargarCalificaciones());
        btnCerrar.addActionListener(e -> dispose());

        cargarCalificaciones();
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(fuenteEmoji.deriveFont(12f));
        boton.setBackground(color);
        boton.setForeground(Color.BLACK);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.darker(), 1),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        Color hover = color.brighter();
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                boton.setBackground(hover);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                boton.setBackground(color);
            }
        });
        return boton;
    }

    private void cargarCalificaciones() {
        model.setRowCount(0);
        try {
            List<Calificacion> lista = dao.listarPorMatricula(idMatricula);
            for (Calificacion c : lista) {
                model.addRow(new Object[]{
                        c.getIdCalificacion(),
                        c.getDescripcion(),
                        c.getNota(),
                        c.getPorcentaje() + "%"
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error al cargar: " + ex.getMessage());
        }
    }

    private void mostrarDialogoCalificacion(Calificacion cal) {
        JDialog dialog = new JDialog(this, cal == null ? "📝 Nueva Nota" : "✏️ Modificar Nota", true);
        dialog.setSize(450, 320);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        dialog.getContentPane().setBackground(new Color(245, 245, 250));
        dialog.setLayout(null);

        JPanel panelTitulo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(52, 73, 94),
                        getWidth(), 0, new Color(41, 128, 185));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            }
        };
        panelTitulo.setBounds(20, 10, 410, 40);
        panelTitulo.setOpaque(false);
        panelTitulo.setLayout(new BorderLayout());
        dialog.add(panelTitulo);

        JLabel lblTitulo = new JLabel(cal == null ? "📝 REGISTRAR NOTA" : "✏️ MODIFICAR NOTA");
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 14f));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelTitulo.add(lblTitulo, BorderLayout.CENTER);

        int yBase = 70;
        int labelWidth = 110;
        int campoX = 140;
        int campoWidth = 250;

        JLabel lblDesc = new JLabel("📝 Descripción:");
        lblDesc.setBounds(30, yBase, labelWidth, 25);
        lblDesc.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblDesc.setForeground(new Color(52, 73, 94));
        dialog.add(lblDesc);

        JTextField txtDesc = new JTextField();
        txtDesc.setBounds(campoX, yBase, campoWidth, 30);
        txtDesc.setFont(fuenteEmoji.deriveFont(12f));
        txtDesc.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        dialog.add(txtDesc);

        yBase += 50;

        JLabel lblNota = new JLabel("📊 Nota (0-100):");
        lblNota.setBounds(30, yBase, labelWidth, 25);
        lblNota.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblNota.setForeground(new Color(52, 73, 94));
        dialog.add(lblNota);

        JTextField txtNota = new JTextField();
        txtNota.setBounds(campoX, yBase, campoWidth, 30);
        txtNota.setFont(fuenteEmoji.deriveFont(12f));
        txtNota.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        dialog.add(txtNota);

        yBase += 50;

        JLabel lblPorc = new JLabel("📈 Porcentaje (%):");
        lblPorc.setBounds(30, yBase, labelWidth, 25);
        lblPorc.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblPorc.setForeground(new Color(52, 73, 94));
        dialog.add(lblPorc);

        JTextField txtPorc = new JTextField();
        txtPorc.setBounds(campoX, yBase, campoWidth, 30);
        txtPorc.setFont(fuenteEmoji.deriveFont(12f));
        txtPorc.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        dialog.add(txtPorc);

        if (cal != null) {
            txtDesc.setText(cal.getDescripcion());
            txtNota.setText(String.valueOf(cal.getNota()));
            txtPorc.setText(String.valueOf(cal.getPorcentaje()));
        }

        yBase += 55;

        JButton btnGuardar = new JButton("💾 Guardar");
        btnGuardar.setBounds(130, yBase, 130, 40);
        btnGuardar.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        btnGuardar.setBackground(new Color(46, 204, 113));
        btnGuardar.setForeground(Color.BLACK);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(39, 174, 96), 1),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        dialog.add(btnGuardar);

        JButton btnCancelar = new JButton("❌ Cancelar");
        btnCancelar.setBounds(280, yBase, 120, 40);
        btnCancelar.setFont(fuenteEmoji.deriveFont(13f));
        btnCancelar.setBackground(new Color(200, 200, 200));
        btnCancelar.setForeground(Color.BLACK);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        dialog.add(btnCancelar);

        btnGuardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btnGuardar.setBackground(new Color(39, 174, 96));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btnGuardar.setBackground(new Color(46, 204, 113));
            }
        });

        btnGuardar.addActionListener(e -> {
            try {
                double nota = Double.parseDouble(txtNota.getText());
                int porcentaje = Integer.parseInt(txtPorc.getText());
                if (nota < 0 || nota > 100) throw new IllegalArgumentException("Nota entre 0 y 100");
                if (porcentaje < 0 || porcentaje > 100) throw new IllegalArgumentException("Porcentaje entre 0 y 100");

                if (cal == null) {
                    Calificacion nueva = new Calificacion();
                    nueva.setIdMatricula(idMatricula);
                    nueva.setDescripcion(txtDesc.getText());
                    nueva.setNota(nota);
                    nueva.setPorcentaje(porcentaje);
                    dao.insertar(nueva);
                    JOptionPane.showMessageDialog(dialog, "✅ Nota agregada.");
                } else {
                    cal.setDescripcion(txtDesc.getText());
                    cal.setNota(nota);
                    cal.setPorcentaje(porcentaje);
                    dao.actualizar(cal);
                    JOptionPane.showMessageDialog(dialog, "✅ Nota modificada.");
                }
                cargarCalificaciones();
                dialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "❌ Error: " + ex.getMessage());
            }
        });

        btnCancelar.addActionListener(e -> dialog.dispose());

        dialog.setVisible(true);
    }
}