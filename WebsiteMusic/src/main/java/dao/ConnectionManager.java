package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {
    // URL kết nối tới HSQLDB server với alias "examples"
    private static final String URL = "jdbc:hsqldb:hsql://localhost/examples";
    private static final String USER = "SA";   // mặc định user của HSQLDB
    private static final String PASSWORD = ""; // mặc định không có password

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Không tìm thấy driver HSQLDB!", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}