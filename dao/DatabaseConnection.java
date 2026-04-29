package OnlineExamSwing.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Update these credentials if your local MySQL uses a different username/password
    private static final String URL = "jdbc:mysql://localhost:3306/online_exam";
    private static final String USER = "root"; 
    private static final String PASSWORD = "krishna1708@"; 

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load the MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }
}