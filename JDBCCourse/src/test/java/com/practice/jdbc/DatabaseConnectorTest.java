package com.practice.jdbc;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseConnectorTest {

    @Test
    void constructorStoresUrlAndUsername() {
        DatabaseConnector connector = new DatabaseConnector(
                "jdbc:postgresql://localhost:5432/demo", "postgres", "password");

        assertEquals("jdbc:postgresql://localhost:5432/demo", connector.getUrl());
        assertEquals("postgres", connector.getUsername());
    }

    @Test
    void constructorRejectsNullUrl() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new DatabaseConnector(null, "postgres", "password"));
        assertTrue(ex.getMessage().contains("URL"));
    }

    @Test
    void constructorRejectsBlankUrl() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new DatabaseConnector("   ", "postgres", "password"));
        assertTrue(ex.getMessage().contains("URL"));
    }

    @Test
    void constructorRejectsNullUsername() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new DatabaseConnector("jdbc:postgresql://localhost/db", null, "password"));
        assertTrue(ex.getMessage().contains("Username"));
    }

    @Test
    void constructorRejectsBlankUsername() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new DatabaseConnector("jdbc:postgresql://localhost/db", "", "password"));
        assertTrue(ex.getMessage().contains("Username"));
    }

    @Test
    void constructorRejectsNullPassword() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new DatabaseConnector("jdbc:postgresql://localhost/db", "postgres", null));
        assertTrue(ex.getMessage().contains("Password"));
    }

    @Test
    void constructorAcceptsEmptyPassword() {
        DatabaseConnector connector = new DatabaseConnector(
                "jdbc:postgresql://localhost/db", "postgres", "");
        assertNotNull(connector);
    }
}
