package main.java.ecommerce.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL 8+ driver
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ecommerce_db", // replace 'ecommerce' with your DB name
                "root", // MySQL username
                "Nandan@123" // MySQL password
            );
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("? Database connection failed!");
            e.printStackTrace();
        }
        return conn;
    }
}
