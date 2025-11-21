package org.example.jdbc.populate;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import org.example.jdbc.config.Database;
import org.example.jdbc.util.SqlFileReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class for DB population.
 */
public class DatabasePopulateService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DatabasePopulateService.class);

    /**
     * Main method for DB population.
     *
     * @param args - args
     */
    public static void main(String[] args) {
        DatabasePopulateService populateService = new DatabasePopulateService();
        LOGGER.info("Population successful! {} rows affected", populateService.populate());
    }

    /**
     * Fill database with data from file populate_db.sql.
     *
     * @return - affected rows count.
     */
    public int populate() {
        int result = 0;
        try {
            Connection connection = Database.getInstance().getConnection();
            Statement statement = connection.createStatement();
            String sql = SqlFileReader.readFile("populate_db.sql");
            result = statement.executeUpdate(sql);
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
        return result;
    }
}
