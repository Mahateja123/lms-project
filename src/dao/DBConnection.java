package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static Connection conn = null;
    private static String url = "jdbc:mysql://localhost:3306/lms_db?useSSL=false&serverTimezone=UTC";
    private static String user = "root"; // change if needed
    private static String password = "Mahateja@123"; // change

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(url, user, password);
                System.out.println("Database Connected");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
