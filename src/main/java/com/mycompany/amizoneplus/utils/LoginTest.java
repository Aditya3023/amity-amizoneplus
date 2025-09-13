package com.mycompany.amizoneplus.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class LoginTest {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/amizone"; // Replace "amizone" with your DB name
        String user = "root"; // Your MySQL username
        String password = "kkrh"; // Your MySQL password

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("MySQL connected successfully!");
            conn.close(); // Close connection after test
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Connection failed!");
        }
    }
}
