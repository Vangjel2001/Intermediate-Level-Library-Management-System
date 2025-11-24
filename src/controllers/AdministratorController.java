package controllers;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import database.Database;
import models.Administrator;

public class AdministratorController {
    private static final String DATABASE_URL = Database.getDatabaseUrl();

    public AdministratorController() throws SQLException {
        this.createTablesIfTheyDoNotExist();
    }

    public void addDefaultAdministrator(Administrator administrator) throws SQLException {
        String checkTableQuery = "SELECT name FROM sqlite_master WHERE type='table' AND name='Administrator'";
        String checkAdminQuery = "SELECT COUNT(*) FROM Administrator WHERE administratorName = ?";
        String addQuery = "INSERT INTO Administrator(administratorName, administratorPassword) VALUES (?, ?)";

        try (Connection connection = DriverManager.getConnection(DATABASE_URL)) {

            // Check if the table exists
            try (Statement statement = connection.createStatement();
                    ResultSet rs = statement.executeQuery(checkTableQuery)) {
                if (!rs.next()) {
                    throw new SQLException("The table 'Administrator' does not exist.");
                    // Throw Exception if the table doesn't exist
                }
            }

            // Check if the administrator already exists
            try (PreparedStatement checkAdminPs = connection.prepareStatement(checkAdminQuery)) {
                checkAdminPs.setString(1, administrator.getAdministratorName());
                try (ResultSet rs = checkAdminPs.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        throw new SQLException(
                                "Administrator '" + administrator.getAdministratorName() + "' already exists.");
                        // Throw exception if the administrator already exists
                    }
                }
            }

            // Insert the administrator
            try (PreparedStatement insertPs = connection.prepareStatement(addQuery)) {
                insertPs.setString(1, administrator.getAdministratorName());
                insertPs.setString(2, administrator.getAdministratorPassword());
                insertPs.executeUpdate();

                System.out.println("Administrator added successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

    public ArrayList<Administrator> getAllAdministrators() throws SQLException {
        ArrayList<Administrator> administrators = new ArrayList<>();
        String checkTableQuery = "SELECT name FROM sqlite_master WHERE type='table' AND name='Administrator'";
        String query = "SELECT * FROM Administrator";

        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                Statement statement = connection.createStatement()) {

            // Check if the table exists
            try (ResultSet rs = statement.executeQuery(checkTableQuery)) {
                if (!rs.next()) {
                    throw new SQLException("The table 'Administrator' does not exist.");
                    // Return null if the table doesn't exist
                }
            }

            // Query the table if it exists
            try (ResultSet rs = statement.executeQuery(query)) {
                while (rs.next()) {
                    String administratorName = rs.getString("administratorName");
                    String administratorPassword = rs.getString("administratorPassword");

                    Administrator administrator = new Administrator(administratorName, administratorPassword);
                    administrators.add(administrator);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }

        // Return null if no administrators were found
        return administrators.isEmpty() ? null : administrators;
    }

    public void updateAdministrator(String initialAdministratorName, Administrator administrator) throws SQLException {
        String query = """
                UPDATE Administrator
                SET administratorName = ?, administratorPassword = ?
                WHERE administratorName = ?
                """;
        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setString(1, administrator.getAdministratorName());
            ps.setString(2, administrator.getAdministratorPassword());
            ps.setString(3, initialAdministratorName);

            ps.executeUpdate();
            System.out.println("Administrator updated successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

    public void createTablesIfTheyDoNotExist() throws SQLException {
        try {
            Database.createTables();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

    public void dropTablesIfTheyExist() throws SQLException {
        try {
            Database.dropTables();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }
}
