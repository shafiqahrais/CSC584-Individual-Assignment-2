package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection createConnection() {
        Connection conn = null;

        try {
            conn = DriverManager.getConnection(
                "jdbc:derby://localhost:1527/StudentProfilesDB",
                "app",
                "app"
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return conn;
    }
}