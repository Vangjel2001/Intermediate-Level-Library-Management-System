package administratorLibraryItemsView;

import controllers.LibraryItemsController;
import models.Book;
import models.DVD;
import models.LibraryItem;
import models.Magazine;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LibraryItemDeleteFrame extends JFrame implements ActionListener {

    // Class properties

    private JLabel errorMessageLabel;

    private LibraryItemsController libraryItemsController;

    private LibraryItem libraryItemToBeDeleted;

    private JButton deleteButton;
    private JButton cancelButton;

    public LibraryItemDeleteFrame(LibraryItem libraryItemToBeDeleted) {
        this.libraryItemToBeDeleted = libraryItemToBeDeleted;

        try {
            this.libraryItemsController = new LibraryItemsController();
        } catch (Exception e) {
            e.printStackTrace();
        }

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 700);

        this.setTitle("Delete Library Item");
        this.getContentPane().setBackground(Color.WHITE);

        this.setLayout(new GridBagLayout());

        // Positioning constraints for each component that will be displayed in the
        // window/frame layout
        GridBagConstraints gbc = new GridBagConstraints();
        // Top, Left, Bottom, Right margins for each window element (button, label, text
        // field etc..)
        gbc.insets = new Insets(10, 10, 10, 0);

        // Create Font styles for the frame components
        Font regularFont = new Font("Helvetica Neue", Font.PLAIN, 16);
        Font buttonFont = new Font("Helvetica Neue", Font.PLAIN, 13);

        this.deleteButton = new JButton("Delete");
        this.cancelButton = new JButton("Cancel");

        // Organizing components
        gbc.gridx = -1;
        gbc.gridy = -1;
        gbc.gridwidth = 2;

        // Add an error message above the form if the form validation fails
        this.errorMessageLabel = new JLabel();
        this.errorMessageLabel.setForeground(Color.RED);

        gbc.gridx++;
        gbc.gridy++;
        this.add(this.errorMessageLabel, gbc);

        // Row 0
        gbc.gridy++;
        gbc.gridx = 0;

        gbc.gridwidth = 2;

        JLabel deletePageLabel1 = new JLabel("Are you sure you want to delete the Library");
        deletePageLabel1.setFont(new Font("Helvetica Neue", Font.BOLD, 24));

        this.add(deletePageLabel1, gbc);

        // Row 1
        gbc.gridy++;
        JLabel deletePageLabel2 = new JLabel("Item with the following information?");
        deletePageLabel2.setFont(new Font("Helvetica Neue", Font.BOLD, 24));
        this.add(deletePageLabel2, gbc);
        gbc.insets = new Insets(10, 10, 10, 10);

        // Row 2
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 1;

        gbc.insets = new Insets(20, 10, 10, 10);

        JLabel libraryItemIdLabel = new JLabel("Library Item ID:");
        libraryItemIdLabel.setFont(regularFont);

        this.add(libraryItemIdLabel, gbc);

        gbc.gridx = 1;

        JLabel libraryItemIdValueLabel = new JLabel(String.valueOf(libraryItemToBeDeleted.getLibraryItemId()));
        libraryItemIdValueLabel.setFont(regularFont);

        this.add(libraryItemIdValueLabel, gbc);

        // Row 3
        gbc.gridy++;
        gbc.gridx = 0;

        JLabel libraryItemTitleLabel = new JLabel("Title:");
        libraryItemTitleLabel.setFont(regularFont);

        this.add(libraryItemTitleLabel, gbc);

        gbc.gridx = 1;

        JLabel libraryItemTitleValueLabel = new JLabel(libraryItemToBeDeleted.getTitle());
        libraryItemTitleValueLabel.setFont(regularFont);

        this.add(libraryItemTitleValueLabel, gbc);

        // Row 4
        gbc.gridy++;
        gbc.gridx = 0;

        JLabel releaseYearLabel = new JLabel("Release Year: ");
        releaseYearLabel.setFont(regularFont);

        this.add(releaseYearLabel, gbc);

        gbc.gridx = 1;

        JLabel releaseYearValueLabel = new JLabel(String.valueOf(libraryItemToBeDeleted.getReleaseYear()));
        releaseYearValueLabel.setFont(regularFont);

        this.add(releaseYearValueLabel, gbc);

        // Row 5
        gbc.gridy++;
        gbc.gridx = 0;

        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setFont(regularFont);

        this.add(priceLabel, gbc);

        gbc.gridx = 1;

        JLabel priceValueLabel = new JLabel(String.valueOf(libraryItemToBeDeleted.getPrice()));
        priceValueLabel.setFont(regularFont);

        this.add(priceValueLabel, gbc);

        // Row 6
        gbc.gridy++;
        gbc.gridx = 0;

        JLabel availabilityStatusLabel = new JLabel("Available:");
        availabilityStatusLabel.setFont(regularFont);

        this.add(availabilityStatusLabel, gbc);

        gbc.gridx = 1;

        String availabilityStatusTxt;

        if (libraryItemToBeDeleted.getAvailabilityStatus() == true) {
            availabilityStatusTxt = "Yes";
        } else {
            availabilityStatusTxt = "No";
        }

        JLabel availabilityStatusValueLabel = new JLabel(availabilityStatusTxt);
        availabilityStatusValueLabel.setFont(regularFont);

        this.add(availabilityStatusValueLabel, gbc);

        // Row 7
        gbc.gridy++;
        gbc.gridx = 0;

        JLabel userIdLabel = new JLabel("User ID:");
        userIdLabel.setFont(regularFont);

        this.add(userIdLabel, gbc);

        gbc.gridx = 1;

        JLabel userIdValueLabel = new JLabel(String.valueOf(libraryItemToBeDeleted.getUserId()));
        userIdValueLabel.setFont(regularFont);

        this.add(userIdValueLabel, gbc);

        // Create extra rows to display more information about the LibraryItem based on
        // its specific type

        if (libraryItemToBeDeleted instanceof Book) {

            // Extra Row 1
            gbc.gridy++;
            gbc.gridx = 0;

            JLabel authorLabel = new JLabel("Author:");
            authorLabel.setFont(regularFont);

            this.add(authorLabel, gbc);

            gbc.gridx = 1;

            JLabel authorValueLabel = new JLabel(((Book) libraryItemToBeDeleted).getAuthor());
            authorValueLabel.setFont(regularFont);

            this.add(authorValueLabel, gbc);

            // Extra Row 2
            gbc.gridy++;
            gbc.gridx = 0;

            JLabel genreLabel = new JLabel("Genre:");
            genreLabel.setFont(regularFont);

            this.add(genreLabel, gbc);

            gbc.gridx = 1;

            JLabel genreValueLabel = new JLabel(((Book) libraryItemToBeDeleted).getGenre());
            genreValueLabel.setFont(regularFont);

            this.add(genreValueLabel, gbc);

            // Extra Row 3
            gbc.gridy++;
            gbc.gridx = 0;

            JLabel ISBNLabel = new JLabel("ISBN:");
            ISBNLabel.setFont(regularFont);

            this.add(ISBNLabel, gbc);

            gbc.gridx = 1;

            JLabel ISBNValueLabel = new JLabel(((Book) libraryItemToBeDeleted).getISBN());
            ISBNValueLabel.setFont(regularFont);

            this.add(ISBNValueLabel, gbc);

        } else if (libraryItemToBeDeleted instanceof Magazine) {

            // Extra Row
            gbc.gridy++;
            gbc.gridx = 0;

            JLabel issueNumberLabel = new JLabel("Issue Number:");
            issueNumberLabel.setFont(regularFont);

            this.add(issueNumberLabel, gbc);

            gbc.gridx = 1;

            JLabel issueNumberValueLabel = new JLabel(((Magazine) libraryItemToBeDeleted).getIssueNumber());
            issueNumberValueLabel.setFont(regularFont);

            this.add(issueNumberValueLabel, gbc);
        } else {

            // Extra Row
            gbc.gridy++;
            gbc.gridx = 0;

            JLabel directorLabel = new JLabel("DVD Director:");
            directorLabel.setFont(regularFont);

            this.add(directorLabel, gbc);

            gbc.gridx = 1;

            JLabel directorValueLabel = new JLabel(((DVD) libraryItemToBeDeleted).getDirector());
            directorValueLabel.setFont(regularFont);

            this.add(directorValueLabel, gbc);
        }

        // Last Row
        gbc.gridy++;
        gbc.gridx = 0;

        // Style the cancel button
        this.cancelButton.setFont(buttonFont);
        this.cancelButton.setBackground(new Color(0xFF3333));
        this.cancelButton.setFocusable(false);

        this.add(this.cancelButton, gbc);

        gbc.gridx = 1;

        // Style the delete button
        this.deleteButton.setFont(buttonFont);
        this.deleteButton.setBackground(new Color(0xFFB266));
        this.deleteButton.setFocusable(false);

        this.add(this.deleteButton, gbc);

        this.deleteButton.addActionListener(this);
        this.cancelButton.addActionListener(this);

        // Make the frame visible
        this.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.deleteButton) {
            try {
                this.libraryItemsController.delete(this.libraryItemToBeDeleted.getLibraryItemId());
                new LibraryItemTableFrame();
                this.dispose();
            } catch (Exception ex) {
                this.errorMessageLabel.setText(ex.getMessage());
            }
        } else if (e.getSource() == this.cancelButton) {
            // If the cancel button is pressed, close this window and send the user to the
            // table frame
            this.dispose();
            new LibraryItemTableFrame();
        }
    }
}
