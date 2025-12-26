package main.java.ecommerce;


import java.sql.Connection;
import main.java.ecommerce.util.DBConnection;

public class TestDBConnection {

    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            System.out.println("✅ Database connected successfully!");
        } else {
            System.out.println("❌ Database connection failed!");
        }
    }
}