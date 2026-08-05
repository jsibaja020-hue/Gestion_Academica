package vista;

import controlador.SesionController;
import dao.UsuarioDAO;
import modelo.Usuario;
import util.FuenteUtil;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SeguridadView extends JDialog {

    private JComboBox<String> comboPreguntas;
    private JPasswordField txtRespuesta;
    private JLabel lblEstado;
    private JLabel lblMensajeInfo;
    private Font fuenteEmoji;
    private JButton btnGuardar;
    private JButton btnCancelar;
    private boolean configuradoExitoso = false;

    public SeguridadView() {
        fuenteEmoji = FuenteUtil.obtenerFuenteEmoji();
        setTitle("🔐 Configurar Pregunta de Seguridad");
        setSize(520, 420);
        setLocationRelativeTo(null);
        setModal(true);
        setResizable(false);
        getContentPane().setBackground(new Color(245, 245, 250));

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(245, 245, 250));
        setContentPane(panel);

        JPanel panelTitulo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(142, 68, 173),
                        getWidth(), 0, new Color(155, 89, 182));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            }
        };
        panelTitulo.setBounds(20, 15, 480, 45);
        panelTitulo.setOpaque(false);
        panelTitulo.setLayout(new BorderLayout());
        panelTitulo.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        panel.add(panelTitulo);

        JLabel lblTitulo = new JLabel("🔐 CONFIGURAR PREGUNTA DE SEGURIDAD");
        lblTitulo.setFont(fuenteEmoji.deriveFont(Font.BOLD, 16f));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelTitulo.add(lblTitulo, BorderLayout.CENTER);

        JLabel lblInfo = new JLabel("📌 Esta pregunta te permitirá recuperar tu contraseña si la olvidas");
        lblInfo.setBounds(30, 75, 460, 25);
        lblInfo.setFont(fuenteEmoji.deriveFont(12f));
        lblInfo.setForeground(new Color(100, 100, 100));
        lblInfo.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(lblInfo);

        JPanel panelEstado = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelEstado.setBounds(30, 110, 460, 30);
        panelEstado.setBackground(new Color(245, 245, 250));
        panel.add(panelEstado);

        JLabel lblIconoEstado = new JLabel("🔵");
        lblIconoEstado.setFont(fuenteEmoji.deriveFont(16f));
        panelEstado.add(lblIconoEstado);

        lblEstado = new JLabel("Estado: No configurada");
        lblEstado.setFont(fuenteEmoji.deriveFont(13f));
        lblEstado.setForeground(new Color(52, 73, 94));
        panelEstado.add(lblEstado);

        JSeparator separador = new JSeparator();
        separador.setBounds(30, 148, 460, 2);
        separador.setForeground(new Color(200, 200, 200));
        panel.add(separador);

        JLabel lblPregunta = new JLabel("📝 Pregunta:");
        lblPregunta.setBounds(30, 170, 120, 25);
        lblPregunta.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        lblPregunta.setForeground(new Color(52, 73, 94));
        panel.add(lblPregunta);

        comboPreguntas = new JComboBox<>();
        comboPreguntas.setFont(fuenteEmoji.deriveFont(13f));
        comboPreguntas.setBackground(Color.WHITE);
        comboPreguntas.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
        comboPreguntas.addItem("📌 ¿Cuál es tu color favorito?");
        comboPreguntas.addItem("📌 ¿Cuál es tu comida favorita?");
        comboPreguntas.addItem("📌 ¿Cuál es el nombre de tu mascota?");
        comboPreguntas.addItem("📌 ¿En qué ciudad naciste?");
        comboPreguntas.addItem("📌 ¿Cuál es tu película favorita?");
        comboPreguntas.addItem("📌 ¿Cuál es el nombre de tu mejor amigo?");
        comboPreguntas.addItem("📌 ¿Cuál es tu libro favorito?");
        comboPreguntas.addItem("📌 ¿Cuál es tu deporte favorito?");
        comboPreguntas.setBounds(160, 168, 340, 32);
        panel.add(comboPreguntas);

        JLabel lblRespuesta = new JLabel("🔑 Respuesta:");
        lblRespuesta.setBounds(30, 220, 120, 25);
        lblRespuesta.setFont(fuenteEmoji.deriveFont(Font.BOLD, 13f));
        lblRespuesta.setForeground(new Color(52, 73, 94));
        panel.add(lblRespuesta);

        txtRespuesta = new JPasswordField();
        txtRespuesta.setBounds(160, 218, 340, 32);
        txtRespuesta.setFont(fuenteEmoji.deriveFont(13f));
        txtRespuesta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        txtRespuesta.setToolTipText("Ingresa tu respuesta (no se mostrará en pantalla)");
        panel.add(txtRespuesta);

        lblMensajeInfo = new JLabel("💡 La respuesta no distingue entre mayúsculas y minúsculas");
        lblMensajeInfo.setBounds(160, 258, 340, 20);
        lblMensajeInfo.setFont(fuenteEmoji.deriveFont(11f));
        lblMensajeInfo.setForeground(new Color(150, 150, 150));
        panel.add(lblMensajeInfo);

        btnGuardar = new JButton("💾 Guardar Configuración");
        btnGuardar.setBounds(120, 310, 200, 45);
        btnGuardar.setFont(fuenteEmoji.deriveFont(Font.BOLD, 14f));
        btnGuardar.setBackground(new Color(46, 204, 113));
        btnGuardar.setForeground(Color.BLACK);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(39, 174, 96), 1),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(btnGuardar);

        btnCancelar = new JButton("❌ Cancelar");
        btnCancelar.setBounds(340, 310, 140, 45);
        btnCancelar.setFont(fuenteEmoji.deriveFont(14f));
        btnCancelar.setBackground(new Color(200, 200, 200));
        btnCancelar.setForeground(Color.BLACK);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(btnCancelar);

        btnGuardar.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btnGuardar.setBackground(new Color(39, 174, 96));
                btnGuardar.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(39, 174, 96), 2),
                        BorderFactory.createEmptyBorder(5, 15, 5, 15)
                ));
            }
            public void mouseExited(MouseEvent e) {
                btnGuardar.setBackground(new Color(46, 204, 113));
                btnGuardar.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(39, 174, 96), 1),
                        BorderFactory.createEmptyBorder(5, 15, 5, 15)
                ));
            }
        });

        btnCancelar.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btnCancelar.setBackground(new Color(220, 220, 220));
            }
            public void mouseExited(MouseEvent e) {
                btnCancelar.setBackground(new Color(200, 200, 200));
            }
        });

        cargarDatosActuales();

        btnGuardar.addActionListener(e -> guardarConfiguracion());

        txtRespuesta.addActionListener(e -> guardarConfiguracion());

        btnCancelar.addActionListener(e -> {
            dispose();
        });

        setVisible(true);
    }

    private void cargarDatosActuales() {
        try {
            Usuario usuario = SesionController.getUsuarioActual();
            if (usuario != null && usuario.getPreguntaSeguridad() != null && !usuario.getPreguntaSeguridad().isEmpty()) {
                String preguntaActual = usuario.getPreguntaSeguridad();
                for (int i = 0; i < comboPreguntas.getItemCount(); i++) {
                    String item = comboPreguntas.getItemAt(i);
                    if (item.contains(preguntaActual) || preguntaActual.contains(item.replace("📌 ", ""))) {
                        comboPreguntas.setSelectedIndex(i);
                        break;
                    }
                }
                txtRespuesta.setText(usuario.getRespuestaSeguridad());
                lblEstado.setText("✅ Estado: Configurada");
                lblEstado.setForeground(new Color(46, 204, 113));
                Component parent = lblEstado.getParent();
                if (parent instanceof JPanel) {
                    Component[] comps = ((JPanel) parent).getComponents();
                    if (comps.length > 0 && comps[0] instanceof JLabel) {
                        ((JLabel) comps[0]).setText("✅");
                        ((JLabel) comps[0]).setForeground(new Color(46, 204, 113));
                    }
                }
            }
        } catch (Exception e) { }
    }

    private void guardarConfiguracion() {
        String pregunta = ((String) comboPreguntas.getSelectedItem()).replace("📌 ", "").trim();
        String respuesta = new String(txtRespuesta.getPassword()).trim();

        if (respuesta.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "⚠️ La respuesta no puede estar vacía.\nPor favor, ingresa una respuesta.",
                    "Campo Requerido",
                    JOptionPane.WARNING_MESSAGE);
            txtRespuesta.requestFocus();
            return;
        }

        if (respuesta.length() < 2) {
            JOptionPane.showMessageDialog(this,
                    "⚠️ La respuesta debe tener al menos 2 caracteres.",
                    "Respuesta Corta",
                    JOptionPane.WARNING_MESSAGE);
            txtRespuesta.requestFocus();
            return;
        }

        try {
            Usuario usuario = SesionController.getUsuarioActual();
            if (usuario == null) {
                JOptionPane.showMessageDialog(this,
                        "❌ No hay sesión activa.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            UsuarioDAO dao = new UsuarioDAO();
            dao.actualizarPreguntaSeguridad(usuario.getIdUsuario(), pregunta, respuesta);

            usuario.setPreguntaSeguridad(pregunta);
            usuario.setRespuestaSeguridad(respuesta);

            configuradoExitoso = true;

            JOptionPane.showMessageDialog(this,
                    "✅ ¡Pregunta de seguridad configurada exitosamente!\n\n" +
                            "📝 Pregunta: " + pregunta + "\n" +
                            "🔑 Respuesta: " + respuesta + "\n\n" +
                            "⚠️ Recuerda tu respuesta, la necesitarás si olvidas tu contraseña.",
                    "Configuración Exitosa",
                    JOptionPane.INFORMATION_MESSAGE);

            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "❌ Error al guardar la configuración:\n" + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void dispose() {
        super.dispose();
    }
}