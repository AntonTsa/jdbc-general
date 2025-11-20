package org.example.jdbc;

import java.sql.Connection;
import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main Class.
 */
public class Main {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    /**
     * Main method.
     *
     * @param args - args
     */
    public static void main(String[] args) {
        System.out.println("Hello World");
        Connection connection = Database.getInstance().getConnection();

        try {
            connection.beginRequest();
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
    }
}
