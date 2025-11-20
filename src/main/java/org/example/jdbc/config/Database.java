package org.example.jdbc.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Singleton for Database connection.
 */
public final class Database {
    private static final Logger LOGGER = LoggerFactory.getLogger(Database.class);
    private static Database INSTANCE;
    private Connection connection;

    private Database() {
        String dbUrl = "jdbc:h2:tcp://localhost/~/test";
        String dbUsername = "sa";
        String dbPassword = "";

        try {
            connection = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
        } catch (SQLException | NullPointerException e) {
            LOGGER.error(e.getMessage());
        }
    }

    /**
     * Method to return instance.
     *
     * @return instance
     */
    public static Database getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new Database();
        }
        return INSTANCE;
    }

    /**
     * Getter for connection.
     *
     * @return connection object
     */
    public Connection getConnection() {
        return connection;
    }
}
