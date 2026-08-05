package util;

import java.awt.Color;

public class ColoresUtil {

    // ============ COLORES PRINCIPALES ============
    public static final Color AZUL = new Color(52, 152, 219);
    public static final Color AZUL_OSCURO = new Color(41, 128, 185);
    public static final Color AZUL_MAYOR = new Color(44, 62, 80);

    public static final Color VERDE = new Color(46, 204, 113);
    public static final Color VERDE_OSCURO = new Color(39, 174, 96);

    public static final Color ROJO = new Color(231, 76, 60);
    public static final Color ROJO_OSCURO = new Color(192, 57, 43);

    public static final Color AMARILLO = new Color(241, 196, 15);
    public static final Color AMARILLO_OSCURO = new Color(243, 156, 18);

    public static final Color MORADO = new Color(155, 89, 182);
    public static final Color MORADO_OSCURO = new Color(142, 68, 173);

    public static final Color NARANJA = new Color(243, 156, 18);
    public static final Color TURQUESA = new Color(22, 160, 133);
    public static final Color GRIS = new Color(149, 165, 166);
    public static final Color GRIS_OSCURO = new Color(52, 73, 94);

    // ============ COLORES BÁSICOS ============
    public static final Color BLANCO = Color.WHITE;
    public static final Color NEGRO = Color.BLACK;

    // ============ FONDOS ============
    public static final Color FONDO = new Color(240, 248, 255);
    public static final Color FONDO_CARD = new Color(255, 255, 255);
    public static final Color FONDO_HEADER = new Color(44, 62, 80);

    // ============ COLORES POR ROL ============
    public static final Color ROL_ADMIN = new Color(231, 76, 60);
    public static final Color ROL_PROFESOR = new Color(46, 204, 113);
    public static final Color ROL_ESTUDIANTE = new Color(52, 152, 219);

    // ============ BOTONES ============
    public static final Color BOTON_ESTUDIANTE = AZUL;
    public static final Color BOTON_PROFESOR = VERDE;
    public static final Color BOTON_CURSO = AMARILLO;
    public static final Color BOTON_MATRICULA = MORADO;
    public static final Color BOTON_CALIFICACION = ROJO;
    public static final Color BOTON_USUARIO = GRIS_OSCURO;
    public static final Color BOTON_REPORTE = TURQUESA;
    public static final Color BOTON_SALIR = ROJO_OSCURO;

    // ============ ESTADOS ============
    public static final Color EXITO = VERDE;
    public static final Color ERROR = ROJO;
    public static final Color ADVERTENCIA = AMARILLO;
    public static final Color INFORMACION = AZUL;

    // ============ UTILIDADES ============
    public static Color withAlpha(Color color, int alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
    }

    public static Color darker(Color color, float factor) {
        return new Color(
                Math.max(0, (int)(color.getRed() * (1 - factor))),
                Math.max(0, (int)(color.getGreen() * (1 - factor))),
                Math.max(0, (int)(color.getBlue() * (1 - factor)))
        );
    }

    public static Color lighter(Color color, float factor) {
        return new Color(
                Math.min(255, (int)(color.getRed() + (255 - color.getRed()) * factor)),
                Math.min(255, (int)(color.getGreen() + (255 - color.getGreen()) * factor)),
                Math.min(255, (int)(color.getBlue() + (255 - color.getBlue()) * factor))
        );
    }
}