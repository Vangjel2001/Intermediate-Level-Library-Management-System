package administratorLibraryItemsView;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import controllers.LibraryItemsController;
import models.Book;
import models.DVD;
import models.LibraryItem;
import models.Magazine;

public class LibraryItemFormFrame extends JFrame implements ActionListener {

    // Shows error messages above the form
    private JLabel errorMessageLabel;

    // Shows the library item type
    private String libraryItemType;

    // Buttons to submit the form or go back to the table frame/window
    private JButton submitButton;
    private JButton cancelButton;

    // Shows wether this form serves to add a or update a library item
    private boolean updatingMode;

    // Instance variables for the form labels

    // Library Item common labels
    private JLabel titleLabel;
    private JLabel releaseYearLabel;
    private JLabel priceLabel;

    // Book labels
    private JLabel authorLabel;
    private JLabel genreLabel;
    private JLabel ISBNLabel;

    // Magazine Labels
    private JLabel issueNumberLabel;

    // DVD Labels
    private JLabel directorLabel;

    // Instance variables for the form text fields

    // Library Item common fields
    private JTextField titleTextField;
    private JTextField releaseYearTextField;
    private JTextField priceTextField;

    // Book fields
    private JTextField authorTextField;
    private JTextField genreTextField;
    private JTextField ISBNTextField;

    // Magazine fields
    private JTextField issueNumberTextField;

    // DVD fields
    private JTextField directorTextField;

    private int libraryItemId;
    private LibraryItem libraryItem;

    private LibraryItemsController libraryItemsController;

    public LibraryItemFormFrame(LibraryItem libraryItem, String libraryItemType) {

        this.libraryItem = libraryItem;
        this.libraryItemType = libraryItemType;

        // Create Font styles for the frame components
        Font regularFont = new Font("Helvetica Neue", Font.PLAIN, 16);
        Font buttonFont = new Font("Helvetica Neue", Font.PLAIN, 13);

        if (this.libraryItemType == "Book") {
            this.authorLabel = new JLabel("Author*");
            this.authorLabel.setFont(regularFont);

            this.genreLabel = new JLabel("Genre*");
            this.genreLabel.setFont(regularFont);

            this.ISBNLabel = new JLabel("ISBN*");
            this.ISBNLabel.setFont(regularFont);

            this.authorTextField = new JTextField(25);
            this.authorTextField.setFont(regularFont);

            this.genreTextField = new JTextField(25);
            this.genreTextField.setFont(regularFont);

            this.ISBNTextField = new JTextField(25);
            this.ISBNTextField.setFont(regularFont);
        } else if (this.libraryItemType == "Magazine") {

            this.issueNumberLabel = new JLabel("Issue Number*");
            this.issueNumberLabel.setFont(regularFont);

            this.issueNumberTextField = new JTextField(25);
            this.issueNumberTextField.setFont(regularFont);

        } else {

            this.directorLabel = new JLabel("Director*");
            this.directorLabel.setFont(regularFont);

            this.directorTextField = new JTextField(25);
            this.directorTextField.setFont(regularFont);
        }

        // Check if the form window has been opened to update or to add a library item
        // and set
        // the class field values accordingly

        if (this.libraryItem == null) {
            this.libraryItemId = 0;
            this.updatingMode = false;

            if (this.libraryItemType == "Book") {
                this.libraryItem = new Book("sampleTitle", 2000, 10, true, "sampleAuthor", "sampleGenre",
                        "0000000000000");
            } else if (this.libraryItemType == "Magazine") {
                this.libraryItem = new Magazine("sampleTitle", 1990, 10, true, "10");
            } else {
                this.libraryItem = new DVD("sampleTitle", 1985, 8, true, "sampleDirector");
            }

        } else {
            this.libraryItemId = this.libraryItem.getLibraryItemId();
            this.updatingMode = true;
        }

        try {
            // Invoking the LibraryItemsController Constructor
            this.libraryItemsController = new LibraryItemsController();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // The window will completely close when the 'X' button is clicked instead of
        // running in the background
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Setting an appropriate window size
        this.setSize(1000, 1000);

        // Setting the window's title and background color
        if (updatingMode) {
            this.setTitle("Update Library Item");
        } else {
            this.setTitle("Add Library Item");
        }

        this.getContentPane().setBackground(Color.WHITE);

        // Organizing the window layout in a row and column format
        this.setLayout(new GridBagLayout());

        // Positioning constraints for each component that will be displayed in the
        // window/frame layout
        GridBagConstraints gbc = new GridBagConstraints();
        // Top, Left, Bottom, Right margins for each window element (button, label, text
        // field etc..)
        gbc.insets = new Insets(10, 10, 10, 10); // Top, Left, Bottom, Right margins

        // Create Labels

        String formLabelTxt;

        if (updatingMode) {
            formLabelTxt = "Update ";
        } else {
            formLabelTxt = "Add ";
        }

        if (this.libraryItemType == "Book") {
            formLabelTxt += "Book";
        } else if (this.libraryItemType == "Magazine") {
            formLabelTxt += "Magazine";
        } else {
            formLabelTxt += "DVD";
        }

        JLabel formLabel = new JLabel(formLabelTxt);
        formLabel.setFont(new Font("Helvetica Neue", Font.BOLD, 24));

        // Common Library Item title, releaseYear, price labels and text fields
        this.titleLabel = new JLabel("Title*");
        this.titleLabel.setFont(regularFont);

        this.releaseYearLabel = new JLabel("Release Year*");
        this.releaseYearLabel.setFont(regularFont);

        this.priceLabel = new JLabel("Price*");
        this.priceLabel.setFont(regularFont);

        this.titleTextField = new JTextField(25);
        this.titleTextField.setFont(regularFont);

        this.releaseYearTextField = new JTextField(25);
        this.releaseYearTextField.setFont(regularFont);

        this.priceTextField = new JTextField(25);
        this.priceTextField.setFont(regularFont);

        // Form submit Button is initially disabled because the form is unfilled
        String submitButtonTxt = formLabelTxt;

        this.submitButton = new JButton(submitButtonTxt);
        this.submitButton.setEnabled(false);

        // Style the submit button
        this.submitButton.setFont(buttonFont);
        this.submitButton.setBackground(new Color(0xFFB266));
        this.submitButton.setFocusable(false);

        this.cancelButton = new JButton("Cancel");

        // Styling the cancel button
        this.cancelButton.setFont(buttonFont);
        this.cancelButton.setBackground(new Color(0xFF3333));
        this.cancelButton.setFocusable(false);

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
        gbc.gridx++;

        gbc.gridwidth = 2;

        gbc.insets = new Insets(10, 10, 30, 10);

        this.add(formLabel, gbc);

        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridwidth = 1;

        // Row 1
        gbc.gridy++;
        gbc.gridx = 0;

        this.add(this.titleLabel, gbc);

        gbc.gridx = 1;
        if (this.updatingMode) {
            this.titleTextField.setText(this.libraryItem.getTitle());
        }

        this.add(this.titleTextField, gbc);

        // Row 2
        gbc.gridy++;
        gbc.gridx = 0;

        this.add(this.releaseYearLabel, gbc);

        gbc.gridx = 1;
        if (this.updatingMode) {
            this.releaseYearTextField.setText(String.valueOf(this.libraryItem.getReleaseYear()));
        }

        this.add(this.releaseYearTextField, gbc);

        // Row 3
        gbc.gridy++;
        gbc.gridx = 0;

        this.add(this.priceLabel, gbc);

        gbc.gridx = 1;
        if (this.updatingMode) {
            this.priceTextField.setText(String.valueOf(this.libraryItem.getPrice()));
        }

        this.add(this.priceTextField, gbc);

        // Add the remaining labels and text fields based on the specific libraryItem
        // type
        if (this.libraryItemType == "Book") {
            gbc.gridy++;
            gbc.gridx = 0;

            this.add(this.authorLabel, gbc);

            gbc.gridx = 1;
            if (this.updatingMode) {
                this.authorTextField.setText(((Book) this.libraryItem).getAuthor());
            }

            this.add(this.authorTextField, gbc);

            gbc.gridy++;
            gbc.gridx = 0;

            this.add(this.genreLabel, gbc);

            gbc.gridx = 1;
            if (this.updatingMode) {
                this.genreTextField.setText(((Book) this.libraryItem).getGenre());
            }

            this.add(this.genreTextField, gbc);

            gbc.gridy++;
            gbc.gridx = 0;

            this.add(this.ISBNLabel, gbc);

            gbc.gridx = 1;
            if (this.updatingMode) {
                this.ISBNTextField.setText(((Book) this.libraryItem).getISBN());
            }

            this.add(this.ISBNTextField, gbc);
        } else if (this.libraryItemType == "Magazine") {
            gbc.gridy++;
            gbc.gridx = 0;

            this.add(this.issueNumberLabel, gbc);

            gbc.gridx = 1;
            if (this.updatingMode) {
                this.issueNumberTextField.setText(((Magazine) this.libraryItem).getIssueNumber());
            }

            this.add(this.issueNumberTextField, gbc);
        } else {
            gbc.gridy++;
            gbc.gridx = 0;

            this.add(this.directorLabel, gbc);

            gbc.gridx = 1;
            if (this.updatingMode) {
                this.directorTextField.setText(((DVD) this.libraryItem).getDirector());
            }

            this.add(this.directorTextField, gbc);

        }

        gbc.gridy++;
        gbc.insets = new Insets(20, 10, 10, 10);

        gbc.gridx = 0;
        this.add(this.cancelButton, gbc);

        gbc.gridx = 1;
        this.add(this.submitButton, gbc);

        // Add ActionListener to the submit and cancel buttons
        this.submitButton.addActionListener(this);
        this.cancelButton.addActionListener(this);

        // Add DocumentListeners to text fields to enable the submit button dynamically
        // based on how the text fields are filled
        DocumentListener documentListener = new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                checkFields();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                checkFields();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                checkFields();
            }
        };

        // Attach the DocumentListener to all text fields
        this.titleTextField.getDocument().addDocumentListener(documentListener);
        this.releaseYearTextField.getDocument().addDocumentListener(documentListener);
        this.priceTextField.getDocument().addDocumentListener(documentListener);

        if (this.libraryItemType == "Book") {
            this.authorTextField.getDocument().addDocumentListener(documentListener);
            this.genreTextField.getDocument().addDocumentListener(documentListener);
            this.ISBNTextField.getDocument().addDocumentListener(documentListener);
        } else if (this.libraryItemType == "Magazine") {
            this.issueNumberTextField.getDocument().addDocumentListener(documentListener);
        } else {
            this.directorTextField.getDocument().addDocumentListener(documentListener);
        }

        // Make the form window visible
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        /*
         * If the submit button is pressed, close this form window, handle actions with
         * the libraryItem in the database and send the adminstrator to the table
         * frame/window again so that they see the table with its changes
         */

        try {
            if (e.getSource() == this.submitButton) {
                if (this.updatingMode) {
                    this.libraryItemsController.update(this.libraryItemId, this.libraryItem);
                } else {
                    this.libraryItemsController.add(this.libraryItem);
                }
            }
            this.dispose();
            new LibraryItemTableFrame();
        } catch (Exception ex) {
            this.errorMessageLabel.setText(ex.getMessage());
            this.submitButton.setEnabled(false);
        }
    }

    // Validate how the form fields are filled
    private void checkFields() {
        // Check if all fields have been filled
        boolean allFieldsFilled = !this.titleTextField.getText().trim().isEmpty() &&
                !this.releaseYearTextField.getText().trim().isEmpty() &&
                !this.priceTextField.getText().trim().isEmpty();

        if (this.libraryItemType == "Book") {
            allFieldsFilled = !this.authorTextField.getText().trim().isEmpty() &&
                    !this.genreTextField.getText().trim().isEmpty() &&
                    !this.ISBNTextField.getText().trim().isEmpty();
        } else if (this.libraryItemType == "Magazine") {
            allFieldsFilled = !this.issueNumberTextField.getText().trim().isEmpty();
        } else {
            allFieldsFilled = !this.directorTextField.getText().trim().isEmpty();
        }

        // Enable the submit button only if all the form fields are filled
        this.submitButton.setEnabled(allFieldsFilled);

        if (allFieldsFilled) {
            updateLibraryItemFields();
        }
    }

    private void updateLibraryItemFields() {
        try {
            // Use the setters to update the libraryItem property of this class
            this.libraryItem.setTitle(this.titleTextField.getText());
            this.libraryItem.setReleaseYear(Integer.parseInt(this.releaseYearTextField.getText()));
            this.libraryItem.setPrice(Float.parseFloat(this.priceTextField.getText()));

            // Check for the library item type to do the rest of the updates
            if (this.libraryItemType == "Book") {
                ((Book) this.libraryItem).setAuthor(this.authorTextField.getText());
                ((Book) this.libraryItem).setGenre(this.genreTextField.getText());
                ((Book) this.libraryItem).setISBN(this.ISBNTextField.getText());
            } else if (this.libraryItemType == "Magazine") {
                ((Magazine) this.libraryItem).setIssueNumber(this.issueNumberTextField.getText());
            } else {
                ((DVD) this.libraryItem).setDirector(this.directorTextField.getText());
            }

            // If no more exceptions are thrown and this line is reached, delete the error
            // message
            this.errorMessageLabel.setText("");
        } catch (Exception e) {
            this.errorMessageLabel.setText(e.getMessage());
            this.submitButton.setEnabled(false);
            // e.printStackTrace();
        }
    }

}
