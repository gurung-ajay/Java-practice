package com.practice.jdbc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentRepositoryTest {

    @Mock
    private DatabaseConnector connector;

    @Mock
    private Connection connection;

    @Mock
    private PreparedStatement preparedStatement;

    @Mock
    private ResultSet resultSet;

    private StudentRepository createRepository() throws SQLException {
        when(connector.getConnection()).thenReturn(connection);
        when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
        return new StudentRepository(connector);
    }

    @Test
    void constructorRejectsNullConnector() {
        assertThrows(IllegalArgumentException.class, () -> new StudentRepository(null));
    }

    // --- findStudentNameById ---

    @Test
    void findStudentNameByIdReturnsNameWhenFound() throws SQLException {
        StudentRepository repository = createRepository();
        when(preparedStatement.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getString("sname")).thenReturn("Alice");

        Optional<String> name = repository.findStudentNameById(1);

        assertTrue(name.isPresent());
        assertEquals("Alice", name.get());
        verify(preparedStatement).setInt(1, 1);
    }

    @Test
    void findStudentNameByIdReturnsEmptyWhenNotFound() throws SQLException {
        StudentRepository repository = createRepository();
        when(preparedStatement.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(false);

        Optional<String> name = repository.findStudentNameById(999);

        assertTrue(name.isEmpty());
    }

    @Test
    void findStudentNameByIdReturnsEmptyOptionalForNullName() throws SQLException {
        StudentRepository repository = createRepository();
        when(preparedStatement.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getString("sname")).thenReturn(null);

        Optional<String> name = repository.findStudentNameById(1);

        assertTrue(name.isEmpty());
    }

    @Test
    void findStudentNameByIdPropagatesSQLException() throws SQLException {
        StudentRepository repository = createRepository();
        when(preparedStatement.executeQuery()).thenThrow(new SQLException("query failed"));

        assertThrows(SQLException.class, () -> repository.findStudentNameById(1));
    }

    @Test
    void findStudentNameByIdClosesResources() throws SQLException {
        StudentRepository repository = createRepository();
        when(preparedStatement.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getString("sname")).thenReturn("Bob");

        repository.findStudentNameById(1);

        verify(resultSet).close();
        verify(preparedStatement).close();
        verify(connection).close();
    }

    // --- findAllStudentNames ---

    @Test
    void findAllStudentNamesReturnsMultipleNames() throws SQLException {
        StudentRepository repository = createRepository();
        when(preparedStatement.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(true, true, true, false);
        when(resultSet.getString("sname")).thenReturn("Alice", "Bob", "Charlie");

        List<String> names = repository.findAllStudentNames();

        assertEquals(3, names.size());
        assertEquals(List.of("Alice", "Bob", "Charlie"), names);
    }

    @Test
    void findAllStudentNamesReturnsEmptyListWhenNoStudents() throws SQLException {
        StudentRepository repository = createRepository();
        when(preparedStatement.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(false);

        List<String> names = repository.findAllStudentNames();

        assertTrue(names.isEmpty());
    }

    @Test
    void findAllStudentNamesPropagatesSQLException() throws SQLException {
        StudentRepository repository = createRepository();
        when(preparedStatement.executeQuery()).thenThrow(new SQLException("connection lost"));

        assertThrows(SQLException.class, () -> repository.findAllStudentNames());
    }

    // --- countStudents ---

    @Test
    void countStudentsReturnsCount() throws SQLException {
        StudentRepository repository = createRepository();
        when(preparedStatement.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getInt(1)).thenReturn(42);

        int count = repository.countStudents();

        assertEquals(42, count);
    }

    @Test
    void countStudentsReturnsZeroWhenNoRows() throws SQLException {
        StudentRepository repository = createRepository();
        when(preparedStatement.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(false);

        int count = repository.countStudents();

        assertEquals(0, count);
    }

    @Test
    void countStudentsPropagatesSQLException() throws SQLException {
        StudentRepository repository = createRepository();
        when(preparedStatement.executeQuery()).thenThrow(new SQLException("timeout"));

        assertThrows(SQLException.class, () -> repository.countStudents());
    }
}
