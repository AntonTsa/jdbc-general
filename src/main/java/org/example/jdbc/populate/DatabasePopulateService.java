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

    public int populate() {
        int result = 0;
        try {
            Connection connection = Database.getInstance().getConnection();
            Statement statement = connection.createStatement();
            String sql = SQLFileReader.readFile("populate_db.sql");
            result = statement.executeUpdate(sql);
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
        return result;
    }
}
