package org.example.jdbc.util;

import java.io.FileReader;
import java.util.Arrays;

/**
 * Utility to get sql queries from files.
 */
public class SqlFileReader {
    private static final String FILE_PATH = "./src/main/resources/sql/";

    /**
     * Get SQL query from file.
     *
     * @param file - filename
     * @return - sql query
     */
    public static String readFile(String file) {
        StringBuilder fileContent = new StringBuilder();
        char[] buffer = new char[256];
        int c;
        try (FileReader reader = new FileReader(FILE_PATH + file)) {
            while ((c = reader.read(buffer)) != -1) {
                if (c < 256) {
                    buffer = Arrays.copyOf(buffer, c);
                }
                fileContent.append(buffer);
            }
        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
        }
        return fileContent.toString().replace('\n', ' ');
    }
}
