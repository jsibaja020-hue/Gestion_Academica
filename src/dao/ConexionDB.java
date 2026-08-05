package dao;

import util.LoggerUtil;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionDB {
    private static final String HOST = "localhost";
    private static final String PUERTO = "3306";
    private static final String BD = "gestion_academica";
    private static final String USER = "root";
    private static final String PASSWORD = "Jsibaja0357m#";

    private static final String URL = String.format(
            "jdbc:mysql://%s:%s/%s?useSSL=false&serverTimezone=America/Bogota&allowPublicKeyRetrieval=true",
            HOST, PUERTO, BD
    );

    private static Connection connection = null;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Properties props = new Properties();
                props.setProperty("user", USER);
                props.setProperty("password", PASSWORD);
                props.setProperty("useSSL", "false");
                props.setProperty("serverTimezone", "America/Bogota");
                props.setProperty("allowPublicKeyRetrieval", "true");
                props.setProperty("autoReconnect", "true");
                connection = DriverManager.getConnection(URL, props);
                LoggerUtil.info(" Conexión exitosa a la base de datos");
            } catch (ClassNotFoundException e) {
                throw new SQLException(" Driver JDBC no encontrado", e);
            } catch (SQLException e) {
                LoggerUtil.error(" Error de conexión: " + e.getMessage(), e);
                throw e;
            }
        }
        return connection;
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                LoggerUtil.debug("Conexión cerrada.");
            } catch (SQLException e) {
                LoggerUtil.error("Error al cerrar la conexión: " + e.getMessage(), e);
            }
        }
    }

    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            LoggerUtil.info(" Conexión exitosa");
            return true;
        } catch (SQLException e) {
            LoggerUtil.error("X Error de conexión: " + e.getMessage(), e);
            return false;
        }
    }
}