package org.example.jdbc.populate;

import org.example.jdbc.config.Database;
import org.example.jdbc.util.SQLFileReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabasePopulateService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DatabasePopulateService.class);


    public void populate() {
        try {
            Connection connection = Database.getInstance().getConnection();
            Statement statement = connection.createStatement();
            String sql = SQLFileReader.readFile("populate_db.sql");
            int result = statement.executeUpdate(sql);
            LOGGER.info("Population successful! {} rows affected", result);
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
    }
}
