package org.example.jdbc.init;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import org.example.jdbc.config.Database;
import org.example.jdbc.util.SqlFileReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service for DB Initialization.
 */
public class DatabaseInitService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseInitService.class);

    /**
     * Main method for DB init.
     *
     * @param args - args
     */
    public static void main(String[] args) {
        DatabaseInitService initService = new DatabaseInitService();
        initService.initDb();
        LOGGER.info("Database initialized");
    }

    /**
     * Method that does the initialization using file init_db.sql.
     */
    public void initDb() {
        try {
            Connection connection = Database.getInstance().getConnection();
            Statement statement = connection.createStatement();
            String sql = SqlFileReader.readFile("init_db.sql");
            statement.execute(sql);
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
    }
}
