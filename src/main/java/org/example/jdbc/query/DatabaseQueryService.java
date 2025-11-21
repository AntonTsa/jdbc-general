package org.example.jdbc.query;

import org.example.jdbc.config.Database;
import org.example.jdbc.util.SQLFileReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DatabaseQueryService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseQueryService.class);

    public List<LongestProject> findLargestProject() {
        List<LongestProject> projects = new ArrayList<>();
        try {
            Connection connection = Database.getInstance().getConnection();
            Statement statement = connection.createStatement();
            String sql = SQLFileReader.readFile("find_longest_project.sql");

            ResultSet rs = statement.executeQuery(sql);

            while(rs.next()) {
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

    public List<MaxProjectsClient> findMaxProjectsClient() {
        List<MaxProjectsClient> projects = new ArrayList<>();
        try {
            Connection connection = Database.getInstance().getConnection();
            Statement statement = connection.createStatement();
            String sql = SQLFileReader.readFile("find_max_projects_client.sql");

            ResultSet rs = statement.executeQuery(sql);

            while(rs.next()) {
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

    public List<MaxSalaryWorker> findMaxSalaryWorkers() {
        List<MaxSalaryWorker> workers = new ArrayList<>();
        try {
            Connection connection = Database.getInstance().getConnection();
            Statement statement = connection.createStatement();
            String sql = SQLFileReader.readFile("find_max_salary_worker.sql");

            ResultSet rs = statement.executeQuery(sql);

            while(rs.next()) {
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

    public List<ProjectPrice> findProjectPrice() {
        List<ProjectPrice> projects = new ArrayList<>();
        try {
            Connection connection = Database.getInstance().getConnection();
            Statement statement = connection.createStatement();
            String sql = SQLFileReader.readFile("find_project_prices.sql");

            ResultSet rs = statement.executeQuery(sql);

            while(rs.next()) {
                projects.add(
                        new ProjectPrice(
                                rs.getString("NAME"),
                                rs.getInt("PRICE")
                        )
                );
            }
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
        return projects;
    }

    public List<YoungestOrEldestWorker> findYoungestOrEldestWorker() {
        List<YoungestOrEldestWorker> workers = new ArrayList<>();
        try {
            Connection connection = Database.getInstance().getConnection();
            Statement statement = connection.createStatement();
            String sql = SQLFileReader.readFile("find_youngest_eldest_workers.sql");

            ResultSet rs = statement.executeQuery(sql);

            while(rs.next()) {
                workers.add(
                        new YoungestOrEldestWorker(
                                Type.valueOf(rs.getString("TYPE")),
                                rs.getString("NAME"),
                                LocalDate.parse(rs.getString("BIRTHDAY"))
                        )
                );
            }
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
        return workers;
    }
}
