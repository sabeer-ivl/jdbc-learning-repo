package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCDemo {
    private static final String URL = "jdbc:mysql://localhost:3306/demo_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {
        // Try-with-resources ensures connection is closed automatically
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Connected To Database");
            // You can perform your database operations here
        } catch (SQLException e) {
            e.printStackTrace();
        } // connection is automatically closed here
    }
}
