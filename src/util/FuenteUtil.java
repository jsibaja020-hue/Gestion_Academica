package util;

import java.awt.Font;
import java.awt.GraphicsEnvironment;

public class FuenteUtil {

    private static Font fuenteEmoji;
    private static Font fuenteEmojiNegrita;
    private static Font fuenteEmojiPequeña;
    private static Font fuenteEmojiGrande;
    private static boolean emojisSoportados = false;

    static {
        inicializarFuentes();
    }

    private static void inicializarFuentes() {

        String[] fuentesEmoji = {
                "Segoe UI Emoji",
                "Segoe UI Symbol",
                "Segoe UI",
                "Arial Unicode MS",
                "Noto Color Emoji",
                "Apple Color Emoji",
                "Symbola",
                "DejaVu Sans",
                "FreeSans",
                "Tahoma",
                "Arial"
        };

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        String[] nombresFuentesDisponibles = ge.getAvailableFontFamilyNames();

        for (String nombreFuente : fuentesEmoji) {
            try {
                Font testFont = new Font(nombreFuente, Font.PLAIN, 14);
                for (String nombre : nombresFuentesDisponibles) {
                    if (nombre.equalsIgnoreCase(nombreFuente)) {
                        fuenteEmoji = testFont;
                        System.out.println("✅ Fuente encontrada: " + nombreFuente);
                        break;
                    }
                }
                if (fuenteEmoji != null) break;
            } catch (Exception e) { }
        }

        if (fuenteEmoji == null) {
            fuenteEmoji = new Font("Segoe UI", Font.PLAIN, 14);
            System.out.println("⚠️ Usando Segoe UI como fuente predeterminada");
        }

        fuenteEmojiNegrita = fuenteEmoji.deriveFont(Font.BOLD, 14f);
        fuenteEmojiPequeña = fuenteEmoji.deriveFont(10f);
        fuenteEmojiGrande = fuenteEmoji.deriveFont(18f);

        try {
            String testEmoji = "📚";
            emojisSoportados = fuenteEmoji.canDisplayUpTo(testEmoji) == -1;
            System.out.println("📊 Emojis soportados: " + emojisSoportados);
        } catch (Exception e) {
            emojisSoportados = false;
            System.out.println("⚠️ Error al verificar soporte de emojis");
        }
    }

    public static Font obtenerFuenteEmoji() {
        return fuenteEmoji;
    }

    public static Font obtenerFuenteEmoji(float tamaño) {
        return fuenteEmoji.deriveFont(tamaño);
    }

    public static Font obtenerFuenteEmoji(int estilo, float tamaño) {
        return fuenteEmoji.deriveFont(estilo, tamaño);
    }

    public static Font obtenerFuenteEmojiNegrita() {
        return fuenteEmojiNegrita;
    }

    public static Font obtenerFuenteEmojiPequeña() {
        return fuenteEmojiPequeña;
    }

    public static Font obtenerFuenteEmojiGrande() {
        return fuenteEmojiGrande;
    }

    public static boolean soportaEmojis() {
        return emojisSoportados;
    }
}