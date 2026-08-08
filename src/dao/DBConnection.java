package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static Connection connection;

    public static Connection getConnection() throws SQLException {

        if (connection == null || connection.isClosed()) {

            try {

                Class.forName("com.mysql.cj.jdbc.Driver");

                String url = "jdbc:mysql://localhost:3306/job_portal";
                String username = "root";
                String password = "2004"; // Change if your MariaDB password is different

                connection = DriverManager.getConnection(url, username, password);

            } catch (Exception e) {
                throw new SQLException("Database connection failed", e);
            }
        }

        return connection;
    }
}