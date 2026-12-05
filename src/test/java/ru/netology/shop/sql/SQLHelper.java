
package ru.netology.shop.sql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLHelper {

    private static final String URL =
            "jdbc:mysql://localhost:3306/app?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
    private static final String USER = "app";
    private static final String PASSWORD = "pass";

    private SQLHelper() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void cleanDatabase() {
        try (Connection connection = getConnection();
             var statement = connection.createStatement()) {

            statement.executeUpdate("DELETE FROM order_entity");
            statement.executeUpdate("DELETE FROM payment_entity");
            statement.executeUpdate("DELETE FROM credit_request_entity");

        } catch (SQLException e) {
            throw new RuntimeException("Не удалось очистить базу данных", e);
        }
    }
}
