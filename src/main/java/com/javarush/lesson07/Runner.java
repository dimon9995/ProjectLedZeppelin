package com.javarush.lesson07;

import java.sql.*;
import java.util.StringJoiner;


public class Runner {

    public static final String SELECT_ALL_USERS = "SELECT * FROM users";
    public static final String INSERT_USER = """
            INSERT INTO users (id, login, password, role)
            VALUES (DEFAULT, 'Carl', 'admin', 'ADMIN'),
                   (DEFAULT, 'Alisa', 'qwerty', 'USER'),
                   (DEFAULT, 'Bob', '123', 'GUEST');
            """;
    private static final String DELETE_USERS = "DELETE FROM users WHERE id>3";

    public static void main(String[] args) throws SQLException {
        Cnn cnn = new Cnn();
        try (Connection connection = cnn.get();
             Statement statement = connection.createStatement()) {
            printAllUsers(statement);
            addUsers(statement);
            printAllUsers(statement);
            removeUsers(statement);
            printAllUsers(statement);

        }
    }

    private static void printAllUsers(Statement statement) throws SQLException {
        ResultSet resultSet = statement.executeQuery(SELECT_ALL_USERS);
        ResultSetMetaData metaData = resultSet.getMetaData();
        int columnCount = metaData.getColumnCount();
        for (int column = 1; column <= columnCount; column++) {
            String columnName = metaData.getColumnName(column);
            String columnTypeName = metaData.getColumnTypeName(column);
            System.out.printf("%10s:%-10s", columnName, columnTypeName);
        }
        System.out.println("\n" + "=".repeat(20 * columnCount));
        while (resultSet.next()) {
            Long id = resultSet.getLong("id");
            String login = resultSet.getString("login");
            String password = resultSet.getString("password");
            String role = resultSet.getString("role");
            System.out.printf("%20d%20s%20s%20s%n", id, login, password, role);
        }
        System.out.println("-");
    }

    private static void addUsers(Statement statement) throws SQLException {
        int rowCount = statement.executeUpdate(INSERT_USER, Statement.RETURN_GENERATED_KEYS);
        ResultSet ids = statement.getGeneratedKeys();
        StringJoiner rowId = new StringJoiner(",");
        while (ids.next()) {
            long id = ids.getLong(1);
            rowId.add(Long.toString(id));
        }
        System.out.println("ID: " + rowId);
        System.out.println("rowCount=" + rowCount);
    }

    private static void removeUsers(Statement statement) throws SQLException {
        boolean foundResultSet = statement.execute(DELETE_USERS);
        if (!foundResultSet) {
            System.out.println("deletedRowsCount=" + statement.getUpdateCount());
        } else {
            ResultSet resultSet = statement.getResultSet();
        }
    }
}
