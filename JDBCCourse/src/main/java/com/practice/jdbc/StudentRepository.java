package com.practice.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentRepository {

    private final DatabaseConnector connector;

    public StudentRepository(DatabaseConnector connector) {
        if (connector == null) {
            throw new IllegalArgumentException("DatabaseConnector must not be null");
        }
        this.connector = connector;
    }

    public Optional<String> findStudentNameById(int studentId) throws SQLException {
        String sql = "SELECT sname FROM student WHERE sid = ?";
        try (Connection con = connector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.ofNullable(rs.getString("sname"));
                }
                return Optional.empty();
            }
        }
    }

    public List<String> findAllStudentNames() throws SQLException {
        String sql = "SELECT sname FROM student";
        List<String> names = new ArrayList<>();
        try (Connection con = connector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                names.add(rs.getString("sname"));
            }
        }
        return names;
    }

    public int countStudents() throws SQLException {
        String sql = "SELECT COUNT(*) FROM student";
        try (Connection con = connector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        }
    }
}
