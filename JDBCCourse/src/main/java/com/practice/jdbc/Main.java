package com.practice.jdbc;

import java.sql.SQLException;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/demo";
        String username = "postgres";
        String password = "password";

        DatabaseConnector connector = new DatabaseConnector(url, username, password);
        StudentRepository repository = new StudentRepository(connector);

        try {
            Optional<String> name = repository.findStudentNameById(1);
            if (name.isPresent()) {
                System.out.println("Name of a student is " + name.get());
            } else {
                System.out.println("No student found with id 1");
            }
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }
}
