package util;

import javax.swing.*;
import java.awt.*;

public class ExceptionHandler implements Thread.UncaughtExceptionHandler {

    private static ExceptionHandler instance;

    private ExceptionHandler() {}

    public static void init() {
        if (instance == null) {
            instance = new ExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(instance);
            LoggerUtil.info("✅ Manejador de excepciones iniciado");
        }
    }

    @Override
    public void uncaughtException(Thread t, Throwable e) {
        LoggerUtil.error("💥 Excepción no capturada en hilo: " + t.getName(), e);

        SwingUtilities.invokeLater(() -> {
            String mensaje = "❌ Ocurrió un error inesperado:\n\n" +
                    "📌 " + e.getMessage() + "\n\n" +
                    "📝 El error ha sido registrado en el archivo de logs.\n" +
                    "📞 Por favor, contacte al administrador si el problema persiste.";

            JOptionPane.showMessageDialog(null,
                    mensaje,
                    "⚠️ Error del Sistema",
                    JOptionPane.ERROR_MESSAGE);
        });
    }
}