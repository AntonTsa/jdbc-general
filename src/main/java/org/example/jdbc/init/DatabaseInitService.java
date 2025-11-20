package org.example.jdbc.init;

import org.example.jdbc.util.SQLFileReader;
import org.example.jdbc.config.Database;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseInitService.class);

    public void initDb() {
        try {
            Connection connection = Database.getInstance().getConnection();
            Statement statement = connection.createStatement();
            String sql = SQLFileReader.readFile("init_db.sql");
            statement.execute(sql);
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
    }

}
