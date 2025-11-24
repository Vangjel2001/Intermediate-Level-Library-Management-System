package controllers;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import database.Database;
import models.User;

public class UsersController implements IController<User> {

    private static final String DATABASE_URL = Database.getDatabaseUrl();

    public UsersController() throws SQLException {
        this.createTablesIfTheyDoNotExist();
    }

    @Override
    public void add(User user) throws SQLException {
        String checkQuery = "SELECT COUNT(*) FROM Users WHERE userEmail = ?";
        String insertQuery = "INSERT INTO Users (userName, userPassword, userEmail) VALUES (?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(DATABASE_URL)) {
            // Check if the email is unique
            try (PreparedStatement checkPs = connection.prepareStatement(checkQuery)) {
                checkPs.setString(1, user.getUserEmail());
                try (ResultSet rs = checkPs.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        throw new IllegalArgumentException(
                                "A user with the email '" + user.getUserEmail() + "' already exists in the database.");

                        // Throw exception if the email is not unique
                    }
                }
            }

            // Insert the user
            try (PreparedStatement insertPs = connection.prepareStatement(insertQuery)) {
                insertPs.setString(1, user.getUserName());
                insertPs.setString(2, user.getUserPassword());
                insertPs.setString(3, user.getUserEmail());

                insertPs.executeUpdate();
                System.out.println("User added successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public ArrayList<User> getAll() throws SQLException {
        ArrayList<User> users = new ArrayList<>();
        String checkTableQuery = "SELECT name FROM sqlite_master WHERE type='table' AND name='Users'";
        String query = "SELECT * FROM Users";

        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                Statement statement = connection.createStatement()) {

            // Check if the table exists
            try (ResultSet rs = statement.executeQuery(checkTableQuery)) {
                if (!rs.next()) {
                    throw new SQLException("The table 'Users' does not exist.");
                    // Throw exception if the table doesn't exist
                }
            }

            // Query the table if it exists
            try (ResultSet rs = statement.executeQuery(query)) {
                while (rs.next()) {
                    int userId = rs.getInt("userId");
                    String userName = rs.getString("userName");
                    String userPassword = rs.getString("userPassword");
                    String userEmail = rs.getString("userEmail");

                    User user = new User(userId, userName, userPassword, userEmail);
                    users.add(user);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }

        // Return null if no users were found
        return users.isEmpty() ? null : users;
    }

    @Override
    public User getById(int id) throws SQLException {
        String query = "SELECT * FROM Users WHERE userId = ?";
        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int userId = rs.getInt("userId");
                String userName = rs.getString("userName");
                String userPassword = rs.getString("userPassword");
                String userEmail = rs.getString("userEmail");

                return new User(userId, userName, userPassword, userEmail);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
        return null;
    }

    @Override
    public void update(int id, User user) throws SQLException {
        String query = """
                UPDATE Users
                SET userName = ?, userPassword = ?, userEmail = ?
                WHERE userId = ?
                """;
        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setString(1, user.getUserName());
            ps.setString(2, user.getUserPassword());
            ps.setString(3, user.getUserEmail());
            ps.setInt(4, id);

            ps.executeUpdate();
            System.out.println("User updated successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

    public void delete(int id) throws SQLException {
        String updateLibraryItemsQuery = "UPDATE LibraryItem SET userId = NULL, availabilityStatus = 1 WHERE userId = ?";
        String deleteUserQuery = "DELETE FROM Users WHERE userId = ?";

        try (Connection connection = DriverManager.getConnection(DATABASE_URL)) {
            connection.setAutoCommit(false);

            // Set userId to NULL and mark as available in LibraryItem table
            try (PreparedStatement updatePs = connection.prepareStatement(updateLibraryItemsQuery)) {
                updatePs.setInt(1, id);
                updatePs.executeUpdate();
            }

            // Delete the user
            try (PreparedStatement deletePs = connection.prepareStatement(deleteUserQuery)) {
                deletePs.setInt(1, id);
                deletePs.executeUpdate();
            }

            connection.commit();
            System.out.println("User deleted successfully, their library items were updated and set to available.");
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

    public Integer getUserIdByName(String userName) throws SQLException {
        String query = "SELECT userId FROM Users WHERE userName = ?";
        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setString(1, userName);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("userId");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
        return null;
    }

    @Override
    public void createTablesIfTheyDoNotExist() throws SQLException {
        try {
            Database.createTables();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public void dropTablesIfTheyExist() throws SQLException {
        try {
            Database.dropTables();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

}
