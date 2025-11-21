package org.example.jdbc;

import org.example.jdbc.init.DatabaseInitService;
import org.example.jdbc.populate.DatabasePopulateService;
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
        DatabasePopulateService populateService = new DatabasePopulateService();
        populateService.populate();

    }
}
