package util;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LoggerUtil {
    private static final String LOG_FILE = "logs/sistema.log";
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    static {
        File logDir = new File("logs");
        if (!logDir.exists()) {
            logDir.mkdirs();
        }
    }

    public enum Nivel { INFO, WARNING, ERROR, DEBUG }

    // ============ MÉTODOS PRINCIPALES ============

    public static void info(String mensaje) {
        registrar(Nivel.INFO, mensaje);
    }

    public static void warning(String mensaje) {
        registrar(Nivel.WARNING, mensaje);
    }

    public static void error(String mensaje) {
        registrar(Nivel.ERROR, mensaje);
    }

    public static void error(String mensaje, Throwable throwable) {
        registrar(Nivel.ERROR, mensaje + " - " + throwable.getMessage());
        throwable.printStackTrace();
    }

    public static void debug(String mensaje) {
        registrar(Nivel.DEBUG, mensaje);
    }

    // ============ MÉTODOS CON USUARIO ============

    public static void infoUsuario(String usuario, String accion) {
        info("[" + usuario + "] " + accion);
    }

    public static void warningUsuario(String usuario, String accion) {
        warning("[" + usuario + "] " + accion);
    }

    public static void errorUsuario(String usuario, String accion, Throwable e) {
        error("[" + usuario + "] " + accion, e);
    }

    public static void errorUsuario(String usuario, String mensaje) {
        error("[" + usuario + "] " + mensaje);
    }


    private static synchronized void registrar(Nivel nivel, String mensaje) {
        String timestamp = DATE_FORMAT.format(new Date());
        String logLine = String.format("[%s][%s] %s", timestamp, nivel.name(), mensaje);
        System.out.println(logLine);

        try (FileWriter fw = new FileWriter(LOG_FILE, true);
             PrintWriter pw = new PrintWriter(fw)) {
            pw.println(logLine);
        } catch (Exception e) {
            System.err.println("X Error al escribir en el log: " + e.getMessage());
        }
    }

    public static void limpiarLogsAntiguos() {
        File logFile = new File(LOG_FILE);
        if (logFile.exists()) {
            long antiguedadMaxima = 30 * 24 * 60 * 60 * 1000L;
            long antiguedad = System.currentTimeMillis() - logFile.lastModified();
            if (antiguedad > antiguedadMaxima) {
                if (logFile.delete()) {
                    System.out.println(" Logs antiguos eliminados");
                }
            }
        }
    }
}