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
        LOGGER.info("Application started...");
        DatabaseInitService initService = new DatabaseInitService();
        initService.initDb();
        LOGGER.info("Database initialized");

    }
}
