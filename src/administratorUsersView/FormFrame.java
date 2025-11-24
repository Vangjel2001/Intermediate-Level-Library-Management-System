package administratorUsersView;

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

import controllers.UsersController;
import models.User;

public class FormFrame extends JFrame implements ActionListener {

    // Shows error messages above the form
    private JLabel errorMessageLabel;

    // Buttons to submit the form or go back to the table frame/window
    private JButton submitButton;
    private JButton cancelButton;

    // Shows wether this form serves to add a user or update a user
    private boolean updatingMode;

    // Instance variables for the form text fields
    private JTextField userNameTextField;
    private JTextField userPasswordTextField;
    private JTextField userEmailTextField;

    // If the form is in updating mode, this stores the user id, otherwise it is set
    // to 0
    private int userId;

    // If the form is in updating mode, this stores the user that needs to be
    // updated, otherwise it stores the user that needs to be added
    private User user;

    private UsersController usersController;

    public FormFrame(User user) {
        // Check if the form window has been opened to update or to add a user and set
        // the class field values accordingly
        this.user = user;

        if (this.user == null) {
            this.user = new User("sampleName", "samplePassword", "sampleEmail@yahoo.com");
            this.userId = 0;
            this.updatingMode = false;
        } else {
            this.userId = this.user.getUserId();
            this.updatingMode = true;
        }

        try {
            // Invoking the UsersController constructor
            usersController = new UsersController();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // The window will completely close when the 'X' button is clicked instead of
        // running in the background
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Setting an appropriate window size
        this.setSize(600, 600);

        // Set a window icon

        // Setting the window's title and background color
        if (updatingMode) {
            this.setTitle("Update User");
        } else {
            this.setTitle("Add User");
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

        // Create Font styles for the frame components
        Font regularFont = new Font("Helvetica Neue", Font.PLAIN, 16);
        Font buttonFont = new Font("Helvetica Neue", Font.PLAIN, 13);

        // Create Labels

        String formLabelTxt;

        if (updatingMode) {
            formLabelTxt = "Update User";
        } else {
            formLabelTxt = "Add User";
        }

        JLabel formLabel = new JLabel(formLabelTxt);
        formLabel.setFont(new Font("Helvetica Neue", Font.BOLD, 24));

        JLabel userNameLabel = new JLabel("Username*");
        userNameLabel.setFont(regularFont);

        JLabel userPasswordLabel = new JLabel("Password*");
        userPasswordLabel.setFont(regularFont);

        JLabel userEmailLabel = new JLabel("Email*");
        userEmailLabel.setFont(regularFont);

        // Create text fields with the specified columnspan in the parameter for the
        // form
        this.userNameTextField = new JTextField(25);
        this.userNameTextField.setFont(regularFont);

        this.userPasswordTextField = new JTextField(25);
        this.userPasswordTextField.setFont(regularFont);

        this.userEmailTextField = new JTextField(25);
        this.userEmailTextField.setFont(regularFont);

        // Form submit Button is initially disabled because the form is unfilled
        String submitButtonTxt;

        if (this.updatingMode) {
            submitButtonTxt = "Update User";
        } else {
            submitButtonTxt = "Add User";
        }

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

        gbc.gridy++;
        gbc.gridx++;
        gbc.gridwidth = 2;

        this.errorMessageLabel = new JLabel();
        this.errorMessageLabel.setForeground(Color.RED);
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

        this.add(userNameLabel, gbc);

        gbc.gridx = 1;
        if (this.updatingMode) {
            userNameTextField.setText(this.user.getUserName());
        }

        this.add(this.userNameTextField, gbc);

        // Row 2
        gbc.gridy++;
        gbc.gridx = 0;

        this.add(userPasswordLabel, gbc);

        gbc.gridx = 1;
        if (this.updatingMode) {
            this.userPasswordTextField.setText(this.user.getUserPassword());
        }

        this.add(this.userPasswordTextField, gbc);

        // Row 3
        gbc.gridy++;
        gbc.gridx = 0;
        this.add(userEmailLabel, gbc);

        gbc.gridx = 1;
        if (this.updatingMode) {
            this.userEmailTextField.setText(this.user.getUserEmail());
        }

        this.add(userEmailTextField, gbc);

        // Row 4
        // Add the cancel and submit buttons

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
        this.userNameTextField.getDocument().addDocumentListener(documentListener);
        this.userPasswordTextField.getDocument().addDocumentListener(documentListener);
        this.userEmailTextField.getDocument().addDocumentListener(documentListener);

        // Make the form window visible
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // If the submit button is pressed, close this form window, handle actions with
        // the user
        // in the
        // database and send the adminstrator to the table frame/window again so that
        // they see
        // the table with its changes
        if (e.getSource() == this.submitButton) {
            try {
                if (this.updatingMode) {
                    this.usersController.update(this.userId, user);
                } else {
                    this.usersController.add(user);
                }
                this.dispose();
                new TableFrame();
            } catch (Exception ex) {
                this.errorMessageLabel.setText(ex.getMessage());
                this.submitButton.setEnabled(false);
            }

        } else if (e.getSource() == this.cancelButton) {
            // If the cancel button is pressed, close this window and send the administrator
            // back to the table frame
            this.dispose();
            new TableFrame();
        }
    }

    // Validate how the form fields are filled
    private void checkFields() {
        // Check if all fields have been filled
        boolean allFieldsFilled = !this.userNameTextField.getText().trim().isEmpty()
                && !this.userPasswordTextField.getText().trim().isEmpty()
                && !this.userEmailTextField.getText().trim().isEmpty();

        // Enable the submit button only if all the form fields are filled
        this.submitButton.setEnabled(allFieldsFilled);

        if (allFieldsFilled) {
            updateUserFields(this.userNameTextField, this.userPasswordTextField, this.userEmailTextField, this.userId);
        }
    }

    private void updateUserFields(JTextField userNameTextField, JTextField userPasswordTextField,
            JTextField userEmailTextField, int userId) {
        try {
            // Use the setters to update the User property of this class
            this.user.setUserName(userNameTextField.getText());
            this.user.setUserPassword(userPasswordTextField.getText());
            this.user.setUserEmail(userEmailTextField.getText());
            this.user.setUserId(userId);
            this.errorMessageLabel.setText("");
        } catch (Exception e) {
            // Handle invalid formats by disabling the submit button
            this.errorMessageLabel.setText(e.getMessage());
            this.submitButton.setEnabled(false);
            e.printStackTrace();
        }
    }

}
