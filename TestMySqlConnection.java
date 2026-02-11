package com.assignment3.hertzreservation;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestMySqlConnection {
    public static void main(String[] args) throws Exception {
        Connection c = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/hertz_db",
            "root",
            "root123"
        );
        System.out.println("CONNECTED");
        c.close();
    }
}
