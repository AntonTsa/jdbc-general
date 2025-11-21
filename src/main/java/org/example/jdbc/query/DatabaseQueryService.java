package org.example.jdbc.query;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializer;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.example.jdbc.config.Database;
import org.example.jdbc.query.dto.LongestProject;
import org.example.jdbc.query.dto.MaxProjectsClient;
import org.example.jdbc.query.dto.MaxSalaryWorker;
import org.example.jdbc.query.dto.ProjectPrice;
import org.example.jdbc.query.dto.Type;
import org.example.jdbc.query.dto.YoungestOrEldestWorker;
import org.example.jdbc.util.SqlFileReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service with all queries to DB.
 */
public class DatabaseQueryService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseQueryService.class);
    private static final Gson GSON = new GsonBuilder()
            .registerTypeAdapter(LocalDate.class,
                    (JsonSerializer<LocalDate>) (src, typeOfSrc, ctx)
                            -> new JsonPrimitive(src.toString()))
            .setPrettyPrinting()
            .create();

    /**
     * Main method for querying DB.
     *
     * @param args - args
     */
    public static void main(String[] args) {
        DatabaseQueryService queryService = new DatabaseQueryService();
        log("Longest Projects: \n{}", queryService.findLongestProject());
        log("Clients with Most Projects:\n{}", queryService.findMaxProjectsClient());
        log("Workers with Max Salary:\n{}", queryService.findMaxSalaryWorkers());
        log("Projects with their Prices:\n{}", queryService.findProjectPrice());
        log("Youngest and Eldest Workers:\n{}", queryService.findYoungestOrEldestWorker());

    }

    private static void log(String message, List<?> objects) {
        LOGGER.info(message,
                objects.stream()
                        .map(GSON::toJson)
                        .collect(Collectors.joining("\n")));
    }

    /**
     * Method for finding the longest project. Take sql query from
     * find_longest_project.sql file.
     *
     * @return - list with results of type LongestProject
     */
    public List<LongestProject> findLongestProject() {
        List<LongestProject> projects = new ArrayList<>();
        try (ResultSet rs = getResultSet("find_longest_project.sql")) {
            while (rs.next()) {
                projects.add(
                        new LongestProject(
                                rs.getString("NAME"),
                                rs.getInt("MONTH_COUNT")
                        )
                );
            }
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
        return projects;
    }

    /**
     * Method for finding client with maximum amount of projects. Take sql query from
     * find_max_projects_client.sql file.
     *
     * @return - list with results of type MaxProjectsClient
     */
    public List<MaxProjectsClient> findMaxProjectsClient() {
        List<MaxProjectsClient> projects = new ArrayList<>();
        try (ResultSet rs = getResultSet("find_max_projects_client.sql")) {
            while (rs.next()) {
                projects.add(
                        new MaxProjectsClient(
                                rs.getString("NAME"),
                                rs.getInt("PROJECT_COUNT")
                        )
                );
            }
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
        return projects;
    }

    /**
     * Method for finding worker with maximum salary. Take sql query from
     * find_max_salary_worker.sql file.
     *
     * @return - list with results of type MaxSalaryWorker
     */
    public List<MaxSalaryWorker> findMaxSalaryWorkers() {
        List<MaxSalaryWorker> workers = new ArrayList<>();
        try (ResultSet rs = getResultSet("find_max_salary_worker.sql")) {
            while (rs.next()) {
                workers.add(
                        new MaxSalaryWorker(
                                rs.getString("NAME"),
                                rs.getInt("SALARY")
                        )
                );
            }
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
        return workers;
    }

    /**
     * Method for finding projects with their total price. Take sql query from
     * find_project_prices.sql file.
     *
     * @return - list with results of type ProjectPrice
     */
    public List<ProjectPrice> findProjectPrice() {
        List<ProjectPrice> projects = new ArrayList<>();
        try (ResultSet rs = getResultSet("find_project_prices.sql")) {
            while (rs.next()) {
                projects.add(
                        new ProjectPrice(
                                rs.getString("NAME"),
                                rs.getInt("PRICE")
                        )
                );
            }
        } catch (SQLException | NullPointerException e) {
            LOGGER.error(e.getMessage());
        }
        return projects;
    }

    /**
     * Method for finding youngest and eldest workers. Take sql query from
     * find_youngest_eldest_workers.sql file.
     *
     * @return - list with results of type YoungestOrEldestWorker
     */
    public List<YoungestOrEldestWorker> findYoungestOrEldestWorker() {
        List<YoungestOrEldestWorker> workers = new ArrayList<>();
        try (ResultSet rs = getResultSet("find_youngest_eldest_workers.sql")) {
            while (rs.next()) {
                workers.add(
                        new YoungestOrEldestWorker(
                                Type.valueOf(rs.getString("TYPE")),
                                rs.getString("NAME"),
                                LocalDate.parse(rs.getString("BIRTHDAY"))
                        )
                );
            }
        } catch (SQLException | NullPointerException e) {
            LOGGER.error(e.getMessage());
        }
        return workers;
    }

    private ResultSet getResultSet(String file) {
        ResultSet resultSet = null;
        try {
            Connection connection = Database.getInstance().getConnection();
            Statement statement = connection.createStatement();
            String sql = SqlFileReader.readFile(file);
            resultSet = statement.executeQuery(sql);
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
        return resultSet;
    }
}
