package administratorLibraryItemsView;

import controllers.LibraryItemsController;
import controllers.UsersController;
import models.*;

import javax.swing.*;

import administrator.HomePageFrame;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class LibraryItemTableFrame extends JFrame implements ActionListener {

    // Label to show error messages
    private JLabel errorMessageLabel;

    // Buttons to add different types of library items
    private JButton addBookButton;
    private JButton addMagazineButton;
    private JButton addDVDButton;

    // Buttons to perform database operations with library items
    private JButton deleteButton;
    private JButton updateButton;

    private JButton borrowButton;

    private JButton returnButton;

    // Array List to store items that are retrieved from the database
    private ArrayList<LibraryItem> libraryItems;

    // Controllers
    private UsersController usersController;

    private LibraryItemsController libraryItemsController;

    public LibraryItemTableFrame() {

        // Add an error message above the form if the form validation fails
        this.errorMessageLabel = new JLabel();
        this.errorMessageLabel.setForeground(Color.RED);

        try {
            this.libraryItemsController = new LibraryItemsController();
        } catch (Exception e) {
            e.printStackTrace();
            this.errorMessageLabel.setText(e.getMessage());
        }

        this.libraryItems = new ArrayList<LibraryItem>();

        try {
            this.libraryItems = this.libraryItemsController.getAll();
        } catch (Exception e) {
            e.printStackTrace();
            this.errorMessageLabel.setText(e.getMessage());
        }

        try {
            this.usersController = new UsersController();
        } catch (Exception e) {
            e.printStackTrace();
            this.errorMessageLabel.setText(e.getMessage());
        }

        // Set frame properties
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(2000, 800);

        this.setTitle("Library Items");
        this.getContentPane().setBackground(Color.WHITE);

        // Set a Grid (row and column) layout
        this.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(20, 10, 10, 10);

        // Create different fonts
        Font tableHeadFont = new Font("Helvetica Neue", Font.BOLD, 12);
        Font tableBodyFont = new Font("Helvetica Neue", Font.PLAIN, 12);
        Font buttonFont = new Font("Helvetica Neue", Font.PLAIN, 12);

        // Initialize and style Add Buttons
        this.addBookButton = new JButton("Add Book");

        this.addBookButton.setFocusable(false);
        this.addBookButton.setBackground(new Color(0xFFB266));
        this.addBookButton.setFont(buttonFont);

        this.addMagazineButton = new JButton("Add Magazine");

        this.addMagazineButton.setFocusable(false);
        this.addMagazineButton.setBackground(new Color(0xFFB266));
        this.addMagazineButton.setFont(buttonFont);

        this.addDVDButton = new JButton("Add DVD");

        this.addDVDButton.setFocusable(false);
        this.addDVDButton.setBackground(new Color(0xFFB266));
        this.addDVDButton.setFont(buttonFont);

        // Table head
        JLabel tableLabel = new JLabel("Library Items");
        tableLabel.setFont(new Font("Helvetica Neue", Font.BOLD, 24));

        JLabel actionsLabel = new JLabel("Actions");
        actionsLabel.setFont(tableHeadFont);

        JLabel libraryItemIdLabel = new JLabel("ID");
        libraryItemIdLabel.setFont(tableHeadFont);

        JLabel titleLabel = new JLabel("Title");
        titleLabel.setFont(tableHeadFont);

        JLabel releaseYearLabel = new JLabel("Release Year");
        releaseYearLabel.setFont(tableHeadFont);

        JLabel priceLabel = new JLabel("Price");
        priceLabel.setFont(tableHeadFont);

        JLabel availableLabel = new JLabel("Available");
        availableLabel.setFont(tableHeadFont);

        JLabel userIdLabel = new JLabel("User ID");
        userIdLabel.setFont(tableHeadFont);

        JLabel authorLabel = new JLabel("Author");
        authorLabel.setFont(tableHeadFont);

        JLabel genreLabel = new JLabel("Genre");
        genreLabel.setFont(tableHeadFont);

        JLabel ISBNLabel = new JLabel("ISBN");
        ISBNLabel.setFont(tableHeadFont);

        JLabel issueNumberLabel = new JLabel("Issue Number");
        issueNumberLabel.setFont(tableHeadFont);

        JLabel dvdDirectorLabel = new JLabel("DVD Director");
        dvdDirectorLabel.setFont(tableHeadFont);

        JLabel typeLabel = new JLabel("Type");
        typeLabel.setFont(tableHeadFont);

        // Table body labels
        JLabel libraryItemIdLabelValue;
        JLabel titleLabelValue;
        JLabel releaseYearLabelValue;
        JLabel priceLabelValue;
        JLabel availableLabelValue;
        JLabel userIdLabelValue;
        JLabel authorLabelValue;
        JLabel genreLabelValue;
        JLabel ISBNLabelValue;
        JLabel issueNumberLabelValue;
        JLabel dvdDirectorLabelValue;
        JLabel typeLabelValue;

        // Organizing components
        gbc.gridx = -1;
        gbc.gridy = -1;
        gbc.gridwidth = 2;

        // Row 0
        gbc.gridx++;
        gbc.gridy++;
        this.add(this.errorMessageLabel, gbc);

        // Row 1
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 16;

        gbc.insets = new Insets(10, 10, 40, 20);

        this.add(tableLabel, gbc);

        if (this.libraryItems != null) {
            gbc.gridwidth = 1;
            gbc.insets = new Insets(10, 5, 10, 5);
            // Row 2 - Table Head
            gbc.gridy++;

            gbc.gridx = 0;
            this.add(libraryItemIdLabel, gbc);

            gbc.gridx = 1;
            this.add(titleLabel, gbc);

            gbc.gridx = 2;
            this.add(releaseYearLabel, gbc);

            gbc.gridx = 3;
            this.add(priceLabel, gbc);

            gbc.gridx = 4;
            this.add(availableLabel, gbc);

            gbc.gridx = 5;
            this.add(userIdLabel, gbc);

            gbc.gridx = 6;
            this.add(authorLabel, gbc);

            gbc.gridx = 7;
            this.add(genreLabel, gbc);

            gbc.gridx = 8;
            this.add(ISBNLabel, gbc);

            gbc.gridx = 9;
            this.add(issueNumberLabel, gbc);

            gbc.gridx = 10;
            this.add(dvdDirectorLabel, gbc);

            gbc.gridx = 11;
            this.add(typeLabel, gbc);

            gbc.gridwidth = 2;

            gbc.gridx = 13;
            this.add(actionsLabel, gbc);

            gbc.gridwidth = 1;

            // Table Body
            for (LibraryItem libraryItem : this.libraryItems) {
                // Row = Row + 1
                gbc.gridy++;

                // library item id
                gbc.gridx = 0;

                libraryItemIdLabelValue = new JLabel(String.valueOf(libraryItem.getLibraryItemId()));
                libraryItemIdLabelValue.setFont(tableBodyFont);

                this.add(libraryItemIdLabelValue, gbc);

                // title
                gbc.gridx++;

                titleLabelValue = new JLabel(libraryItem.getTitle());
                titleLabelValue.setFont(tableBodyFont);

                this.add(titleLabelValue, gbc);

                // release year
                gbc.gridx++;

                releaseYearLabelValue = new JLabel(String.valueOf(libraryItem.getReleaseYear()));
                releaseYearLabelValue.setFont(tableBodyFont);

                this.add(releaseYearLabelValue, gbc);

                // price
                gbc.gridx++;

                priceLabelValue = new JLabel("$" + String.valueOf(libraryItem.getPrice()));
                priceLabelValue.setFont(tableBodyFont);

                this.add(priceLabelValue, gbc);

                // available
                gbc.gridx++;

                if (libraryItem.getAvailabilityStatus()) {

                    availableLabelValue = new JLabel("Yes");
                    availableLabelValue.setFont(tableBodyFont);
                }

                else {
                    availableLabelValue = new JLabel("No");
                    availableLabelValue.setFont(tableBodyFont);
                }

                this.add(availableLabelValue, gbc);

                // userId
                gbc.gridx++;

                userIdLabelValue = new JLabel(String.valueOf(libraryItem.getUserId()));
                userIdLabelValue.setFont(tableBodyFont);

                this.add(userIdLabelValue, gbc);

                if (libraryItem instanceof Book book) {
                    authorLabelValue = new JLabel(book.getAuthor());
                    authorLabelValue.setFont(tableBodyFont);
                }

                else {
                    authorLabelValue = new JLabel("None");
                    authorLabelValue.setFont(tableBodyFont);
                }

                // author
                gbc.gridx++;
                this.add(authorLabelValue, gbc);

                if (libraryItem instanceof Book book) {

                    genreLabelValue = new JLabel(book.getGenre());
                    genreLabelValue.setFont(tableBodyFont);
                }

                else {
                    genreLabelValue = new JLabel("None");
                    genreLabelValue.setFont(tableBodyFont);
                }

                // genre
                gbc.gridx++;
                this.add(genreLabelValue, gbc);

                if (libraryItem instanceof Book book) {
                    ISBNLabelValue = new JLabel(book.getISBN());
                    ISBNLabelValue.setFont(tableBodyFont);
                }

                else {
                    ISBNLabelValue = new JLabel("None");
                    ISBNLabelValue.setFont(tableBodyFont);
                }

                // ISBN
                gbc.gridx++;
                this.add(ISBNLabelValue, gbc);

                if (libraryItem instanceof Magazine magazine) {

                    issueNumberLabelValue = new JLabel(magazine.getIssueNumber());
                    issueNumberLabelValue.setFont(tableBodyFont);
                }

                else {
                    issueNumberLabelValue = new JLabel("None");
                    issueNumberLabelValue.setFont(tableBodyFont);
                }

                // issue Number
                gbc.gridx++;
                this.add(issueNumberLabelValue, gbc);

                if (libraryItem instanceof DVD dvd) {

                    dvdDirectorLabelValue = new JLabel(dvd.getDirector());
                    dvdDirectorLabelValue.setFont(tableBodyFont);

                }

                else {
                    dvdDirectorLabelValue = new JLabel("None");
                    dvdDirectorLabelValue.setFont(tableBodyFont);
                }
                // director
                gbc.gridx++;
                this.add(dvdDirectorLabelValue, gbc);

                if (libraryItem instanceof Book) {

                    typeLabelValue = new JLabel("Book");
                    typeLabelValue.setFont(tableBodyFont);

                } else if (libraryItem instanceof Magazine) {
                    typeLabelValue = new JLabel("Magazine");
                    typeLabelValue.setFont(tableBodyFont);
                } else if (libraryItem instanceof DVD) {
                    typeLabelValue = new JLabel("DVD");
                    typeLabelValue.setFont(tableBodyFont);
                } else {
                    typeLabelValue = new JLabel("None");
                    typeLabelValue.setFont(tableBodyFont);
                }
                // typeValue
                gbc.gridx++;
                this.add(typeLabelValue, gbc);

                // Add the Update Button
                gbc.gridx++;

                this.updateButton = new JButton("Update");

                // Style the button
                updateButton.setFocusable(false);
                updateButton.setFont(buttonFont);
                updateButton.setBackground(new Color(0xFFFF33));

                // Setup the update button functionality in the method below the constructor
                this.add(this.updateButton, gbc);

                this.setupUpdateButton(libraryItem);

                // Add the Delete button
                gbc.gridx++;

                this.deleteButton = new JButton("Delete");

                // Style the delete button
                deleteButton.setFocusable(false);
                deleteButton.setFont(buttonFont);
                deleteButton.setBackground(new Color(0xFF3333));

                // Setup the delete button functionality in the method below the constructor

                // Add the delete button
                this.add(this.deleteButton, gbc);

                this.setupDeleteButton(deleteButton, libraryItem);

                // Add and Style Borrow and Return Buttons
                gbc.gridx++;
                this.borrowButton = new JButton("Borrow");
                borrowButton.setFocusable(false);
                borrowButton.setFont(buttonFont);
                borrowButton.setBackground(new Color(0x99FF33));

                this.add(this.borrowButton, gbc);
                setupBorrowButton(borrowButton, libraryItem);

                gbc.gridx++;
                this.returnButton = new JButton("Return");
                returnButton.setFocusable(false);
                returnButton.setFont(buttonFont);
                returnButton.setBackground(new Color(0xE5CCFF));

                this.add(this.returnButton, gbc);
                setupReturnButton(returnButton, libraryItem);

            }
        }
        gbc.insets = new Insets(30, 10, 10, 20);

        // Below the table add the Add buttons
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 5;
        this.add(this.addBookButton, gbc);

        // Add ActionListener to the Add buttons
        this.addBookButton.addActionListener(this);

        gbc.gridx = 5;
        gbc.gridwidth = 6;
        this.add(this.addMagazineButton, gbc);

        this.addMagazineButton.addActionListener(this);

        gbc.gridx = 11;
        gbc.gridwidth = 5;
        this.add(this.addDVDButton, gbc);

        this.addDVDButton.addActionListener(this);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 16;

        // Add the Back button
        JButton backButton = new JButton("Back");
        backButton.setFocusable(false);
        backButton.setFont(buttonFont);
        backButton.setBackground(new Color(0xFF3333));

        this.add(backButton, gbc);

        backButton.addActionListener(this);

        // Make the frame/window visible
        this.setVisible(true);
    }

    private void setupDeleteButton(JButton deleteButton, LibraryItem libraryItem) {
        deleteButton.addActionListener(e -> {
            this.dispose(); // Close this window
            new LibraryItemDeleteFrame(libraryItem); // Open the delete frame/window
        });
    }

    // Setup update functionality based on the library item type
    private void setupUpdateButton(LibraryItem libraryItem) {
        updateButton.addActionListener(e -> {
            if (libraryItem instanceof Book) {
                new LibraryItemFormFrame(libraryItem, "Book");
            } else if (libraryItem instanceof Magazine) {
                new LibraryItemFormFrame(libraryItem, "Magazine");
            } else {
                new LibraryItemFormFrame(libraryItem, "DVD");
            }

            this.dispose();
        });
    }

    // Setup borrowing functionality
    private void setupBorrowButton(JButton borrowButton, LibraryItem libraryItem) {
        // Prevent borrowing of a borrowed item
        borrowButton.addActionListener(e -> {
            if (!libraryItem.getAvailabilityStatus()) {
                JOptionPane.showMessageDialog(this,
                        "This item is not available for borrowing.",
                        "Item Unavailable",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Get all users
            ArrayList<User> users = new ArrayList<User>();
            try {
                users = usersController.getAll();
            } catch (Exception ex) {
                this.errorMessageLabel.setText(ex.getMessage());
            }

            // Stop if there are no users
            if (users == null || users.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "No users found in the system.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create array of usernames using stream
            String[] userNames = users.stream()
                    .map(User::getUserName)
                    .toArray(String[]::new);

            // Show user selection dialog
            String selectedUserName = (String) JOptionPane.showInputDialog(
                    this,
                    "Select a user to borrow the item:",
                    "Borrow Item",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    userNames,
                    userNames[0]);

            if (selectedUserName != null) {
                // Get userId using getUserIdByName

                Integer userId = null;

                try {
                    userId = usersController.getUserIdByName(selectedUserName);
                } catch (Exception ex) {
                    this.errorMessageLabel.setText(ex.getMessage());
                }

                if (userId != null) {

                    boolean success = false;
                    try {
                        success = libraryItemsController.borrowItem(libraryItem.getLibraryItemId(), userId);
                    } catch (Exception ex) {
                        this.errorMessageLabel.setText(ex.getMessage());
                    }

                    if (success) {
                        JOptionPane.showMessageDialog(this,
                                "Item borrowed successfully!",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE);
                        // Refresh the frame to show updated table
                        this.dispose();
                        new LibraryItemTableFrame();
                    } else {
                        JOptionPane.showMessageDialog(this,
                                "Failed to borrow the item. Please try again.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Could not find the selected user in the system.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    // Set up the return functionality
    private void setupReturnButton(JButton returnButton, LibraryItem libraryItem) {
        // Prevent the return of available/unborrowed items
        returnButton.addActionListener(e -> {
            if (libraryItem.getAvailabilityStatus()) {
                JOptionPane.showMessageDialog(this,
                        "This item is already available.",
                        "Item Available",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to return this item?",
                    "Confirm Return",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {

                boolean success = false;

                try {
                    success = libraryItemsController.returnItem(libraryItem.getLibraryItemId());
                } catch (Exception ex) {
                    this.errorMessageLabel.setText(ex.getMessage());
                }

                if (success) {
                    JOptionPane.showMessageDialog(this,
                            "Item returned successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    // Refresh the frame to show updated status
                    this.dispose();
                    new LibraryItemTableFrame();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Failed to return the item. Please try again.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    // Set up add functionality based on library item type, also set up the back
    // button functionality
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.addBookButton) {
            new LibraryItemFormFrame(null, "Book");
        } else if (e.getSource() == this.addMagazineButton) {
            new LibraryItemFormFrame(null, "Magazine");
        } else if (e.getSource() == this.addDVDButton) {
            new LibraryItemFormFrame(null, "DVD");
        } else {
            new HomePageFrame();
        }

        this.dispose();
    }
}
