package com.example.jsf_project;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

    private static final String URL = "jdbc:postgresql://localhost:5432/user_db";
    private static final String USER = "postgres";
    private static final String PASS = Key.getPass();

    public static Connection getConnection() throws SQLException {
        try {
            // This loads the PostgreSQL driver we added to pom.xml
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            throw new SQLException("PostgreSQL Driver not found!", e);
        }
    }
}