package com.chiliFarmingHelperClass;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/chili_farming";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "Pogikodaw09908!";

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}