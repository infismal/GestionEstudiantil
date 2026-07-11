package DataAccess;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    private static final String URL = "jdbc:sqlite:dataBase/estudiante.sqlite";
    private static Connection conn = null;

    // revisa si el método ya tiene una conexión abierta
    public static Connection connect() throws Exception {
        try {
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(URL);
            }
            return conn;
        } catch (SQLException e) {
        }
        return conn;
    }

}
