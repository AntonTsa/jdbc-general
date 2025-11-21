package org.example.jdbc;

import org.example.jdbc.query.DatabaseQueryService;
import org.example.jdbc.query.LongestProject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.stream.Collectors;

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
//        DatabaseInitService initService = new DatabaseInitService();
//        initService.initDb();
//        LOGGER.info("Database initialized");
//        DatabasePopulateService populateService = new DatabasePopulateService();
//        int populated = populateService.populate();
//        LOGGER.info("Population successful! {} rows affected", populated);

        DatabaseQueryService queryService = new DatabaseQueryService();
        List<LongestProject> longestProjects = queryService.findLargestProject();

        LOGGER.info("Largest Projects:\n{}",
                longestProjects.stream()
                        .map(Object::toString)
                        .collect(Collectors.joining("\n")));




    }
}
