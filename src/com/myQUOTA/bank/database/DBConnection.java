package com.myQUOTA.bank.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:postgresql://ep-jolly-block-atsgq8ue-pooler.c-9.us-east-1.aws.neon.tech/neondb?sslmode=require&channel_binding=require";

    private static final String USER = "neondb_owner";

    private static final String PASSWORD = "npg_2lTz1SaoyqkF";

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException("Database Connection Failed", e);
        }

    }
}