package com.javarush.lesson08;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PreparedStatementDemo {

    public static final String SELECT_FROM_USERS_BY_ID = "SELECT * FROM users WHERE id=?";

    public static void main(String[] args) throws SQLException {
        CnnPool cnnPool = new CnnPool(1);
        Connection connection = cnnPool.getConnection();
        try (connection;
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_FROM_USERS_BY_ID)) {
            preparedStatement.setLong(1, 1L);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                long id = resultSet.getLong("id");
                String login = resultSet.getString("login");
                System.out.println(id + " " + login);
            }
        }
        cnnPool.destroy();
    }
}
