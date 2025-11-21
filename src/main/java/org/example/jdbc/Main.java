package org.example.jdbc;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializer;
import org.example.jdbc.init.DatabaseInitService;
import org.example.jdbc.populate.DatabasePopulateService;
import org.example.jdbc.query.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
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
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class,
                        (JsonSerializer<LocalDate>) (src, typeOfSrc, ctx) -> new JsonPrimitive(src.toString()))
                .setPrettyPrinting()
                .create();
        LOGGER.info("Application is running");
        DatabaseInitService initService = new DatabaseInitService();
        initService.initDb();
        LOGGER.info("Database initialized");
        DatabasePopulateService populateService = new DatabasePopulateService();
        int populated = populateService.populate();
        LOGGER.info("Population successful! {} rows affected", populated);

        DatabaseQueryService queryService = new DatabaseQueryService();
        List<LongestProject> longestProjects = queryService.findLargestProject();
        LOGGER.info("Longest Projects: \n{}",
                longestProjects.stream()
                        .map(gson::toJson)
                        .collect(Collectors.joining("\n\t")));

        List<MaxProjectsClient> maxProjectsClients = queryService.findMaxProjectsClient();
        LOGGER.info("Clients with Most Projects:\n{}",
                maxProjectsClients.stream()
                        .map(gson::toJson)
                        .collect(Collectors.joining("\n")));

        List<MaxSalaryWorker> maxSalaryWorkers = queryService.findMaxSalaryWorkers();
        LOGGER.info("Workers with Max Salary:\n{}",
                maxSalaryWorkers.stream()
                        .map(gson::toJson)
                        .collect(Collectors.joining("\n")));

        List<ProjectPrice> projectPrices = queryService.findProjectPrice();
        LOGGER.info("Projects with their Prices:\n{}",
                projectPrices.stream()
                        .map(gson::toJson)
                        .collect(Collectors.joining("\n")));

        List<YoungestOrEldestWorker> youngestOrEldestWorkers = queryService.findYoungestOrEldestWorker();
        LOGGER.info("Youngest and Eldest Workers:\n{}",
                youngestOrEldestWorkers.stream()
                        .map(gson::toJson)
                        .collect(Collectors.joining("\n")));

    }


}
