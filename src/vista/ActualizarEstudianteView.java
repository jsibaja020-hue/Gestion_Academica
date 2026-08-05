package vista;

import controlador.SesionController;
import dao.EstudianteDAO;
import modelo.Estudiante;
import util.FuenteUtil;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ActualizarEstudianteView extends JDialog {

    private JTextField txtTelefono, txtDireccion;
    private Font fuenteEmoji;
    private boolean actualizadoExitoso = false;

    public ActualizarEstudianteView() {
        fuenteEmoji = FuenteUtil.obtenerFuenteEmoji();
        setTitle("✏️ Actualizar mis datos");
        setSize(450, 280);
        setLocationRelativeTo(null);
        setModal(true);
        setResizable(false);
        getContentPane().setBackground(new Color(245, 245, 250));

        setLayout(null);

        JPanel panelTitulo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(52, 152, 219),
                        getWidth(), 0, new Color(41, 128, 185));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            }
        };
        panelTitulo.setBounds(20, 10, 410, 40);
        panelTitulo.setOpaque(false);
        panelTitulo.setLayout(new BorderLayout());
        add(panelTitulo);

        JLabel lblTitulo = new JLabel("✏️ ACTUALIZAR DATOS PERSONALES");
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 14f));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelTitulo.add(lblTitulo, BorderLayout.CENTER);

        JLabel lblTel = new JLabel("📱 Teléfono:");
        lblTel.setBounds(30, 70, 100, 25);
        lblTel.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblTel.setForeground(new Color(52, 73, 94));
        add(lblTel);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(140, 70, 250, 30);
        txtTelefono.setFont(fuenteEmoji.deriveFont(12f));
        txtTelefono.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        add(txtTelefono);

        JLabel lblDir = new JLabel("📍 Dirección:");
        lblDir.setBounds(30, 115, 100, 25);
        lblDir.setFont(fuenteEmoji.deriveFont(Font.BOLD, 12f));
        lblDir.setForeground(new Color(52, 73, 94));
        add(lblDir);

        txtDireccion = new JTextField();
        txtDireccion.setBounds(140, 115, 250, 30);
        txtDireccion.setFont(fuenteEmoji.deriveFont(12f));
        txtDireccion.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        add(txtDireccion);

        JButton btnGuardar = new JButton("💾 Guardar");
        btnGuardar.setBounds(120, 175, 130, 40);
        btnGuardar.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        btnGuardar.setBackground(new Color(46, 204, 113));
        btnGuardar.setForeground(Color.BLACK);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(39, 174, 96), 1),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnGuardar);

        JButton btnCancelar = new JButton("❌ Cancelar");
        btnCancelar.setBounds(270, 175, 120, 40);
        btnCancelar.setFont(fuenteEmoji.deriveFont(13f));
        btnCancelar.setBackground(new Color(200, 200, 200));
        btnCancelar.setForeground(Color.BLACK);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnCancelar);

        btnGuardar.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btnGuardar.setBackground(new Color(39, 174, 96));
            }
            public void mouseExited(MouseEvent e) {
                btnGuardar.setBackground(new Color(46, 204, 113));
            }
        });

        try {
            int id = SesionController.getUsuarioActual().getIdPersona();
            EstudianteDAO dao = new EstudianteDAO();
            Estudiante est = dao.buscarPorId(id);
            if (est != null) {
                txtTelefono.setText(est.getTelefono());
                txtDireccion.setText(est.getDireccion());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage());
        }

        btnGuardar.addActionListener(e -> {
            try {
                int id = SesionController.getUsuarioActual().getIdPersona();
                EstudianteDAO dao = new EstudianteDAO();
                Estudiante est = dao.buscarPorId(id);
                if (est != null) {
                    est.setTelefono(txtTelefono.getText());
                    est.setDireccion(txtDireccion.getText());
                    dao.actualizar(est);
                    actualizadoExitoso = true;
                    JOptionPane.showMessageDialog(this, "✅ Datos actualizados correctamente.");
                    dispose();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
            }
        });

        btnCancelar.addActionListener(e -> {
            dispose();
        });

        setVisible(true);
    }

    @Override
    public void dispose() {
        super.dispose();
    }
}