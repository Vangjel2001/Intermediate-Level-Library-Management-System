package controllers;

import java.sql.*;
import java.util.ArrayList;

import database.Database;
import models.Book;
import models.DVD;
import models.LibraryItem;
import models.Magazine;

public class LibraryItemsController implements IController<LibraryItem> {

    private static final String DATABASE_URL = Database.getDatabaseUrl();

    public LibraryItemsController() throws SQLException {
        this.createTablesIfTheyDoNotExist();
    }

    @Override
    public void add(LibraryItem item) throws SQLException {
        String checkQuery = "SELECT COUNT(*) FROM LibraryItem WHERE title = ?";
        String insertQuery = "INSERT INTO LibraryItem (title, releaseYear, price, availabilityStatus, userId, ISBN, author, genre, director, issueNumber) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(DATABASE_URL)) {
            // Check if the title is unique
            try (PreparedStatement checkPs = connection.prepareStatement(checkQuery)) {
                checkPs.setString(1, item.getTitle());
                try (ResultSet rs = checkPs.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        System.out.println("A library item with the title '" + item.getTitle()
                                + "' already exists in the database.");
                        throw new IllegalArgumentException("A Library Item with that title already exists.");
                        // Exit the method if the title is not unique
                    }
                }
            }

            // Insert the library item
            try (PreparedStatement insertPs = connection.prepareStatement(insertQuery)) {
                insertPs.setString(1, item.getTitle());
                insertPs.setInt(2, item.getReleaseYear());
                insertPs.setFloat(3, item.getPrice());
                insertPs.setInt(4, item.getAvailabilityStatus() ? 1 : 0);

                if (item.getUserId() == 0) {
                    insertPs.setNull(5, Types.INTEGER);
                } else {
                    insertPs.setInt(5, item.getUserId());
                }

                if (item instanceof Book) {
                    insertPs.setString(6, ((Book) item).getISBN());
                    insertPs.setString(7, ((Book) item).getAuthor());
                    insertPs.setString(8, ((Book) item).getGenre());
                    insertPs.setNull(9, Types.VARCHAR);
                    insertPs.setNull(10, Types.VARCHAR);
                } else if (item instanceof DVD) {
                    insertPs.setNull(6, Types.VARCHAR);
                    insertPs.setNull(7, Types.VARCHAR);
                    insertPs.setNull(8, Types.VARCHAR);
                    insertPs.setString(9, ((DVD) item).getDirector());
                    insertPs.setNull(10, Types.VARCHAR);
                } else if (item instanceof Magazine) {
                    insertPs.setNull(6, Types.VARCHAR);
                    insertPs.setNull(7, Types.VARCHAR);
                    insertPs.setNull(8, Types.VARCHAR);
                    insertPs.setNull(9, Types.VARCHAR);
                    insertPs.setString(10, ((Magazine) item).getIssueNumber());
                } else {
                    throw new IllegalArgumentException("Unrecognised Library Item Type"); // Unrecognized item type
                }

                insertPs.executeUpdate();
                System.out.println("Library item added successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public ArrayList<LibraryItem> getAll() throws SQLException {
        ArrayList<LibraryItem> libraryItems = new ArrayList<>();
        String checkTableQuery = "SELECT name FROM sqlite_master WHERE type='table' AND name='LibraryItem'";
        String query = "SELECT * FROM LibraryItem";

        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                Statement statement = connection.createStatement()) {

            // Check if the table exists
            try (ResultSet rs = statement.executeQuery(checkTableQuery)) {
                if (!rs.next()) {
                    throw new SQLException("The table 'LibraryItem' does not exist.");
                    // Throw Exception if the table doesn't exist
                }
            }

            // Query the table if it exists
            try (ResultSet rs = statement.executeQuery(query)) {
                while (rs.next()) {
                    LibraryItem item;
                    int id = rs.getInt("libraryItemId");
                    String title = rs.getString("title");
                    int releaseYear = rs.getInt("releaseYear");
                    float price = rs.getFloat("price");
                    boolean isAvailable = rs.getInt("availabilityStatus") == 1;
                    int userId = rs.getObject("userId") != null ? rs.getInt("userId") : 0;

                    if (rs.getString("ISBN") != null) {
                        String author = rs.getString("author");
                        String genre = rs.getString("genre");
                        String ISBN = rs.getString("ISBN");

                        item = new Book(id, title, releaseYear, price, isAvailable, userId, author, genre, ISBN);
                    } else if (rs.getString("director") != null) {
                        String director = rs.getString("director");
                        item = new DVD(id, title, releaseYear, price, isAvailable, userId, director);
                    } else if (rs.getString("issueNumber") != null) {
                        String issueNumber = rs.getString("issueNumber");
                        item = new Magazine(id, title, releaseYear, price, isAvailable, userId, issueNumber);
                    } else {
                        continue; // Skip unrecognized items
                    }

                    libraryItems.add(item);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }

        // Return null if no library items were found
        return libraryItems.isEmpty() ? null : libraryItems;
    }

    @Override
    public LibraryItem getById(int id) throws SQLException {
        String query = "SELECT * FROM LibraryItem WHERE libraryItemId = ?";
        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                LibraryItem item;
                String title = rs.getString("title");
                int releaseYear = rs.getInt("releaseYear");
                float price = rs.getFloat("price");
                boolean isAvailable = rs.getInt("availabilityStatus") == 1;
                int userId = rs.getObject("userId") != null ? rs.getInt("userId") : 0;

                if (rs.getString("ISBN") != null) {
                    String author = rs.getString("author");
                    String genre = rs.getString("genre");
                    String ISBN = rs.getString("ISBN");
                    item = new Book(id, title, releaseYear, price, isAvailable, userId, author, genre, ISBN);
                } else if (rs.getString("director") != null) {
                    String director = rs.getString("director");
                    item = new DVD(id, title, releaseYear, price, isAvailable, userId, director);
                } else if (rs.getString("issueNumber") != null) {
                    String issueNumber = rs.getString("issueNumber");
                    item = new Magazine(id, title, releaseYear, price, isAvailable, userId, issueNumber);
                } else {
                    return null; // Unrecognized item type
                }

                return item;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
        return null;
    }

    @Override
    public void update(int id, LibraryItem item) throws SQLException {
        String query = """
                UPDATE LibraryItem
                SET title = ?, releaseYear = ?, price = ?, availabilityStatus = ?, userId = ?, ISBN = ?, author = ?, genre = ?, director = ?, issueNumber = ?
                WHERE libraryItemId = ?
                """;
        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setString(1, item.getTitle());
            ps.setInt(2, item.getReleaseYear());
            ps.setFloat(3, item.getPrice());
            ps.setInt(4, item.getAvailabilityStatus() ? 1 : 0);

            if (item.getUserId() == 0) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5, item.getUserId());
            }

            if (item instanceof Book) {
                ps.setString(6, ((Book) item).getISBN());
                ps.setString(7, ((Book) item).getAuthor());
                ps.setString(8, ((Book) item).getGenre());
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.VARCHAR);
            } else if (item instanceof DVD) {
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.VARCHAR);
                ps.setString(9, ((DVD) item).getDirector());
                ps.setNull(10, Types.VARCHAR);
            } else if (item instanceof Magazine) {
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.VARCHAR);
                ps.setString(10, ((Magazine) item).getIssueNumber());
            }

            ps.setInt(11, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String query = "DELETE FROM LibraryItem WHERE libraryItemId = ?";
        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

    public boolean borrowItem(int libraryItemId, int userId) throws SQLException {
        // First, check if the user exists and if the item is available
        String checkUserQuery = "SELECT COUNT(*) FROM Users WHERE userId = ?";
        String borrowQuery = """
                    UPDATE LibraryItem  SET availabilityStatus = 0, userId = ? WHERE libraryItemId = ? AND availabilityStatus = 1
                """;

        try (Connection connection = DriverManager.getConnection(DATABASE_URL)) {
            // Check if the user exists
            try (PreparedStatement userPs = connection.prepareStatement(checkUserQuery)) {
                userPs.setInt(1, userId);
                try (ResultSet rs = userPs.executeQuery()) {
                    if (rs.next() && rs.getInt(1) == 0) {
                        throw new IllegalArgumentException("User with ID " + userId + " does not exist.");
                    }
                }
            }

            // Attempt to borrow the item
            try (PreparedStatement borrowPs = connection.prepareStatement(borrowQuery)) {
                borrowPs.setInt(1, userId);
                borrowPs.setInt(2, libraryItemId);

                int updatedRows = borrowPs.executeUpdate();
                if (updatedRows > 0) {
                    System.out.println("Item borrowed successfully.");
                    return true;
                } else {
                    System.out.println("Item is not available for borrowing.");
                    return false;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

    // CONTINUE HERE
    public boolean returnItem(int libraryItemId) throws SQLException {
        String returnQuery = """
                    UPDATE LibraryItem SET availabilityStatus = 1, userId = NULL WHERE libraryItemId = ? AND availabilityStatus = 0
                """;

        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                PreparedStatement returnPs = connection.prepareStatement(returnQuery)) {

            returnPs.setInt(1, libraryItemId);

            int updatedRows = returnPs.executeUpdate();
            if (updatedRows > 0) {
                System.out.println("Item returned successfully.");
                return true;
            } else {
                System.out.println("Item could not be returned. It might already be available or does not exist.");
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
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
