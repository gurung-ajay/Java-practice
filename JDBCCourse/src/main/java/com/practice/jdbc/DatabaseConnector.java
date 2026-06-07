package com.practice.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnector {

    private final String url;
    private final String username;
    private final String password;

    public DatabaseConnector(String url, String username, String password) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("Database URL must not be null or blank");
        }
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username must not be null or blank");
        }
        if (password == null) {
            throw new IllegalArgumentException("Password must not be null");
        }
        this.url = url;
        this.username = username;
        this.password = password;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    public String getUrl() {
        return url;
    }

    public String getUsername() {
        return username;
    }
}
