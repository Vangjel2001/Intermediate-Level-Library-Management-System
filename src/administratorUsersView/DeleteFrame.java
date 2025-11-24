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

import controllers.UsersController;
import models.User;

public class DeleteFrame extends JFrame implements ActionListener {

    // Label to show error messages
    private JLabel errorMessageLabel;

    private UsersController usersController;

    // User coming from the table frame
    private User userToBeDeleted;

    // Delete and Cancel buttons
    private JButton deleteButton;
    private JButton cancelButton;

    public DeleteFrame(User userToBeDeleted) {

        // Initializing the usersController and User properties
        this.userToBeDeleted = userToBeDeleted;

        try {
            this.usersController = new UsersController();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // The window will completely close when the 'X' button is clicked instead of
        // running in the background
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Setting an appropriate window size
        this.setSize(600, 700);

        // Setting the frame title and background color
        this.setTitle("Delete User");
        this.getContentPane().setBackground(Color.WHITE);

        // Organizing the window layout in a row and column format
        this.setLayout(new GridBagLayout());

        // Positioning constraints for each component that will be displayed in the
        // window/frame layout
        GridBagConstraints gbc = new GridBagConstraints();
        // Top, Left, Bottom, Right margins for each window element (button, label, text
        // field etc..)
        gbc.insets = new Insets(10, 10, 10, 10);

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

        // Row 1

        gbc.gridy++;

        gbc.gridx = 0;

        gbc.gridwidth = 2;

        JLabel deletePageLabel1 = new JLabel("Are you sure you want to delete the");
        deletePageLabel1.setFont(new Font("Helvetica Neue", Font.BOLD, 24));

        this.add(deletePageLabel1, gbc);

        // Row 2
        gbc.gridy++;

        gbc.gridx = 0;

        gbc.insets = new Insets(10, 10, 30, 10);

        JLabel deletePageLabel2 = new JLabel("user with the following information:");
        deletePageLabel2.setFont(new Font("Helvetica Neue", Font.BOLD, 24));

        this.add(deletePageLabel2, gbc);

        gbc.gridwidth = 1;

        gbc.insets = new Insets(10, 10, 10, 10);

        // Row 3

        gbc.gridy++;

        gbc.gridx = 0;

        JLabel userIdLabel = new JLabel("User ID:");
        userIdLabel.setFont(regularFont);

        this.add(userIdLabel, gbc);

        gbc.gridx = 1;

        JLabel userIdValueLabel = new JLabel(String.valueOf(userToBeDeleted.getUserId()));
        userIdValueLabel.setFont(regularFont);

        this.add(userIdValueLabel, gbc);

        // Row 4
        gbc.gridy++;
        gbc.gridx = 0;

        JLabel userNameLabel = new JLabel("Username:");
        userNameLabel.setFont(regularFont);

        this.add(userNameLabel, gbc);

        gbc.gridx = 1;

        JLabel userNameValueLabel = new JLabel(userToBeDeleted.getUserName());
        userNameValueLabel.setFont(regularFont);

        this.add(userNameValueLabel, gbc);

        // Row 5
        gbc.gridy++;
        gbc.gridx = 0;

        JLabel userPasswordLabel = new JLabel("Password: ");
        userPasswordLabel.setFont(regularFont);

        this.add(userPasswordLabel, gbc);

        gbc.gridx = 1;

        JLabel userPasswordValueLabel = new JLabel(userToBeDeleted.getUserPassword());
        userPasswordValueLabel.setFont(regularFont);

        this.add(userPasswordValueLabel, gbc);

        // Row 6
        gbc.gridy++;
        gbc.gridx = 0;

        JLabel userEmailLabel = new JLabel("Email:");
        userEmailLabel.setFont(regularFont);

        this.add(userEmailLabel, gbc);

        gbc.gridx = 1;

        JLabel userEmailValueLabel = new JLabel(userToBeDeleted.getUserEmail());
        userEmailValueLabel.setFont(regularFont);

        this.add(userEmailValueLabel, gbc);

        // Row 7
        gbc.gridy++;
        gbc.gridx = 0;

        gbc.insets = new Insets(20, 10, 10, 10);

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

        // Add ActionListeners to the delete and cancel buttons
        this.deleteButton.addActionListener(this);
        this.cancelButton.addActionListener(this);

        // Make the frame visible
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // If the delete button is pressed, close this window, delete the user from the
        // database and send the administrator to the table frame to see the new table
        // after the
        // user gets deleted
        if (e.getSource() == this.deleteButton) {
            try {
                this.usersController.delete(this.userToBeDeleted.getUserId());
                this.dispose();
                new TableFrame();
            } catch (Exception ex) {
                this.errorMessageLabel.setText(ex.getMessage());
            }
        } else if (e.getSource() == this.cancelButton) {
            // If the cancel button is pressed, close this window and send the user to the
            // table frame
            this.dispose();
            new TableFrame();
        }
    }
}