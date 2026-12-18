package com.sunrisedental.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public final class DatabaseConnection {

   
    private static final String LOCAL_URL =
            "jdbc:mysql://localhost:3306/sunrise_dental_clinic";

    private static final String LOCAL_USERNAME = "root";
    private static final String LOCAL_PASSWORD = "";

    private DatabaseConnection() {
       
    }

    public static Connection getConnection() throws SQLException {

        String url = getEnvironmentVariable("DB_URL", LOCAL_URL);

        String username = getEnvironmentVariable(
                "DB_USERNAME", LOCAL_USERNAME);

        String password = getEnvironmentVariable(
                "DB_PASSWORD", LOCAL_PASSWORD);

        return DriverManager.getConnection(url, username, password);
    }

    private static String getEnvironmentVariable(
            String name,
            String defaultValue) {

        String value = System.getenv(name);

        return (value == null || value.isBlank())
                ? defaultValue
                : value;
    }
}