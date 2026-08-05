package util;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class UIUtil {

    // ============ EMOJIS ============
    public static final String EMOJI_ESTUDIANTE = "👨‍🎓";
    public static final String EMOJI_PROFESOR = "👨‍🏫";
    public static final String EMOJI_CURSO = "📚";
    public static final String EMOJI_MATRICULA = "📝";
    public static final String EMOJI_CALIFICACION = "📊";
    public static final String EMOJI_USUARIO = "👤";
    public static final String EMOJI_ADMIN = "👑";
    public static final String EMOJI_CERRAR = "🚪";
    public static final String EMOJI_GUARDAR = "💾";
    public static final String EMOJI_EDITAR = "✏️";
    public static final String EMOJI_ELIMINAR = "🗑️";
    public static final String EMOJI_AGREGAR = "➕";
    public static final String EMOJI_BUSCAR = "🔍";
    public static final String EMOJI_LIMPIAR = "🧹";
    public static final String EMOJI_REFRESCAR = "🔄";
    public static final String EMOJI_EXITO = "✅";
    public static final String EMOJI_ERROR = "❌";
    public static final String EMOJI_ADVERTENCIA = "⚠️";
    public static final String EMOJI_INFORMACION = "ℹ️";
    public static final String EMOJI_FECHA = "📅";
    public static final String EMOJI_HORA = "🕐";
    public static final String EMOJI_LLAVE = "🔑";
    public static final String EMOJI_CANDADO = "🔒";

    // ============ BOTONES ============

    public static JButton crearBoton(String texto, Color color) {
        Font fuente = FuenteUtil.obtenerFuenteEmoji(12f);
        return crearBoton(texto, color, fuente);
    }

    public static JButton crearBoton(String texto, Color color, Font fuente) {
        JButton boton = new JButton(texto);
        boton.setFont(fuente);
        boton.setBackground(color);
        boton.setForeground(Color.BLACK);
        boton.setFocusPainted(false);
        boton.setBorder(crearBordeBoton(color));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setOpaque(true);

        Color hover = color.brighter();
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                boton.setBackground(hover);
                boton.setBorder(crearBordeBotonHover(color));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                boton.setBackground(color);
                boton.setBorder(crearBordeBoton(color));
            }
        });
        return boton;
    }

    public static JButton crearBotonGrande(String texto, Color color) {
        Font fuente = FuenteUtil.obtenerFuenteEmoji(Font.BOLD, 14f);
        JButton boton = crearBoton(texto, color, fuente);
        boton.setPreferredSize(new Dimension(200, 50));
        return boton;
    }

    // ============ LABELS ============

    public static JLabel crearLabel(String texto, float tamaño) {
        JLabel label = new JLabel(texto);
        label.setFont(FuenteUtil.obtenerFuenteEmoji(tamaño));
        return label;
    }

    public static JLabel crearLabel(String texto) {
        return crearLabel(texto, 14f);
    }

    public static JLabel crearLabelNegrita(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(FuenteUtil.obtenerFuenteEmoji(Font.BOLD, 14f));
        return label;
    }

    public static JLabel crearLabelConEmoji(String emoji, String texto) {
        return crearLabelConEmoji(emoji, texto, 14f);
    }

    public static JLabel crearLabelConEmoji(String emoji, String texto, float tamaño) {
        JLabel label = new JLabel(emoji + " " + texto);
        label.setFont(FuenteUtil.obtenerFuenteEmoji(tamaño));
        return label;
    }

    // ============ PANELES ============

    public static JPanel crearPanelTitulo(String texto, Color color) {
        Font fuente = FuenteUtil.obtenerFuenteEmoji(16f);
        return crearPanelTitulo(texto, color, fuente);
    }

    public static JPanel crearPanelTitulo(String texto, Color color, Font fuente) {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, color, getWidth(), 0, color.brighter());
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            }
        };
        panel.setPreferredSize(new Dimension(0, 45));
        panel.setOpaque(false);
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        JLabel lblTitulo = new JLabel(texto);
        lblTitulo.setFont(fuente.deriveFont(Font.BOLD, 16f));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(lblTitulo, BorderLayout.CENTER);
        return panel;
    }

    public static JPanel crearPanelBusqueda(String titulo) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panel.setBackground(new Color(245, 245, 250));
        Font tituloFont = FuenteUtil.obtenerFuenteEmoji(Font.BOLD, 12f);
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                EMOJI_BUSCAR + " " + titulo,
                TitledBorder.LEFT, TitledBorder.TOP, tituloFont
        ));
        return panel;
    }

    // ============ BORDES ============

    public static Border crearBordeCampo() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        );
    }

    public static Border crearBordeCombo() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(2, 5, 2, 5)
        );
    }

    public static Border crearBordeBoton(Color color) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.darker(), 1),
                BorderFactory.createEmptyBorder(8, 20, 8, 20)
        );
    }

    public static Border crearBordeBotonHover(Color color) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.brighter(), 2),
                BorderFactory.createEmptyBorder(8, 20, 8, 20)
        );
    }

    // ============ SCROLL PANE ============

    public static JScrollPane crearScrollPane(Component componente) {
        JScrollPane scroll = new JScrollPane(componente);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        return scroll;
    }

    // ============ STAT PANEL ============

    public static JPanel crearStatPanel(String icono, String titulo, String valor) {
        Font fuente = FuenteUtil.obtenerFuenteEmoji(14f);
        return crearStatPanel(icono, titulo, valor, fuente);
    }

    public static JPanel crearStatPanel(String icono, String titulo, String valor, Font fuente) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(new Color(248, 249, 250));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel lblIcono = new JLabel(icono);
        lblIcono.setFont(fuente.deriveFont(28f));
        lblIcono.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(lblIcono, BorderLayout.CENTER);

        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setBackground(new Color(248, 249, 250));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(fuente.deriveFont(10f));
        lblTitulo.setForeground(Color.GRAY);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        textPanel.add(lblTitulo);

        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(fuente.deriveFont(Font.BOLD, 18f));
        lblValor.setForeground(new Color(52, 73, 94));
        lblValor.setHorizontalAlignment(SwingConstants.CENTER);
        textPanel.add(lblValor);

        panel.add(textPanel, BorderLayout.SOUTH);
        return panel;
    }
}