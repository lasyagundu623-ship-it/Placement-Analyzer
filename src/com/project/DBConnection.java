package com.project;

import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/placementdb",
                "placementuser", // new user
                "MyPass123"      // new password
            );
        } catch(Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}