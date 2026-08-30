package util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/online_reservation";

    private static String USER;
    private static String PASSWORD;

    static {
        Properties properties = new Properties();

        try (FileInputStream fis =
                     new FileInputStream("db.properties")) {

            properties.load(fis);

            USER = properties.getProperty("db.user");
            PASSWORD = properties.getProperty("db.password");

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to load database configuration.",
                    e
            );
        }
    }

    public static Connection getConnection()
            throws SQLException {

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }
}