import util.ExceptionHandler;
import util.LoggerUtil;
import vista.LoginView;
import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");
        System.setProperty("sun.jnu.encoding", "UTF-8");

        ExceptionHandler.init();
        LoggerUtil.limpiarLogsAntiguos();
        LoggerUtil.info(" Sistema de Gestión Académica iniciado");

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            LoggerUtil.info(" Look & Feel configurado correctamente");
        } catch (Exception e) {
            LoggerUtil.warning("No se pudo establecer el Look & Feel: " + e.getMessage());
        }

        SwingUtilities.invokeLater(() -> {
            try {
                Font defaultFont = new Font("Segoe UI", Font.PLAIN, 12);
                UIManager.put("Label.font", defaultFont);
                UIManager.put("Button.font", defaultFont);
                UIManager.put("TextField.font", defaultFont);
                UIManager.put("TextArea.font", defaultFont);
                UIManager.put("Table.font", defaultFont);
                UIManager.put("TableHeader.font", defaultFont.deriveFont(Font.BOLD));
            } catch (Exception e) {
                LoggerUtil.warning("Error configurando fuentes: " + e.getMessage());
            }

            new LoginView().setVisible(true);
            LoggerUtil.info(" Pantalla de login mostrada");
        });
    }
}