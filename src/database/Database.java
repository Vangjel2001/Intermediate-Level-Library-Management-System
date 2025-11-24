package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private static final String DATABASE_URL = "jdbc:sqlite:library.db";

    public static String getDatabaseUrl() {
        return DATABASE_URL;
    }

    public static void createTables() throws SQLException {
        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                Statement statement = connection.createStatement()) {

            // SQL queries to create tables separately
            String createUsersTable = """
                        CREATE TABLE IF NOT EXISTS Users (
                            userId INTEGER NOT NULL PRIMARY KEY,
                            userName TEXT NOT NULL,
                            userPassword TEXT NOT NULL,
                            userEmail TEXT NOT NULL UNIQUE
                        );
                    """;

            String createLibraryItemTable = """
                        CREATE TABLE IF NOT EXISTS LibraryItem (
                            libraryItemId INTEGER NOT NULL PRIMARY KEY,
                            ISBN TEXT UNIQUE,
                            title TEXT NOT NULL UNIQUE,
                            author TEXT,
                            availabilityStatus INTEGER NOT NULL,
                            genre TEXT,
                            price REAL NOT NULL,
                            issueNumber TEXT UNIQUE,
                            director TEXT,
                            releaseYear INTEGER NOT NULL,
                            userId INTEGER,
                            FOREIGN KEY (userId) REFERENCES Users(userId)
                        );
                    """;

            String createAdministratorTable = """
                        CREATE TABLE IF NOT EXISTS Administrator (
                            administratorName TEXT NOT NULL,
                            administratorPassword TEXT NOT NULL
                        );
                    """;

            // Execute each CREATE TABLE statement separately
            statement.executeUpdate(createUsersTable);
            statement.executeUpdate(createLibraryItemTable);
            statement.executeUpdate(createAdministratorTable);

        } catch (SQLException e) {
            e.printStackTrace(); // Print the stack trace for any SQL errors and throw an exception.
            throw e;
        }
    }

    public static void dropTables() throws SQLException {
        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                Statement statement = connection.createStatement()) {

            String dropLibraryItemTable = "DROP TABLE IF EXISTS LibraryItem;";
            String dropUserTable = "DROP TABLE IF EXISTS Users;";
            String dropAdministratorTable = "DROP TABLE IF EXISTS Administrator;";

            statement.executeUpdate(dropLibraryItemTable);
            statement.executeUpdate(dropUserTable);
            statement.executeUpdate(dropAdministratorTable);

        } catch (SQLException e) {
            e.printStackTrace(); // Print the stack trace for any SQL errors and throw an exception.
            throw e;
        }
    }
}
