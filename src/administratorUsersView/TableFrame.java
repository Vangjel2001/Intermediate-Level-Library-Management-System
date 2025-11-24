package administratorUsersView;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

import administrator.HomePageFrame;
import controllers.UsersController;
import models.User;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TableFrame extends JFrame implements ActionListener {

    // Label to show Error Messages
    private JLabel errorMessageLabel;

    // Buttons to add, delete or update users
    private JButton addButton;
    private JButton deleteButton;
    private JButton updateButton;

    // ArrayList to store all the users that are in the database
    private ArrayList<User> users;

    private UsersController usersController;

    public TableFrame() {

        // Add an error message above the form if the form validation fails
        this.errorMessageLabel = new JLabel();
        this.errorMessageLabel.setForeground(Color.RED);

        try {
            this.usersController = new UsersController();
            this.users = this.usersController.getAll();
        } catch (Exception e) {
            e.printStackTrace();
            this.errorMessageLabel.setText(e.getMessage());
        }

        // Set frame properties
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 800);

        this.setTitle("Users");
        this.getContentPane().setBackground(Color.WHITE);

        // Set a Grid (Row and Column) type layout
        this.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        // Set margins between components
        gbc.insets = new Insets(10, 10, 10, 10);

        // Create fonts
        Font tableHeadFont = new Font("Helvetica Neue", Font.BOLD, 16);
        Font tableBodyFont = new Font("Helvetica Neue", Font.PLAIN, 16);
        Font buttonFont = new Font("Helvetica Neue", Font.PLAIN, 13);

        // Style and initialize add button
        this.addButton = new JButton("Add User");

        this.addButton.setFocusable(false);
        this.addButton.setBackground(new Color(0xFFB266));
        this.addButton.setFont(buttonFont);

        JLabel tableLabel = new JLabel("Users");
        tableLabel.setFont(new Font("Helvetica Neue", Font.BOLD, 24));

        JLabel actionsLabel = new JLabel("Actions");
        actionsLabel.setFont(tableHeadFont);

        JLabel userIdLabel = new JLabel("User ID");
        userIdLabel.setFont(tableHeadFont);

        JLabel userNameLabel = new JLabel("Name");
        userNameLabel.setFont(tableHeadFont);

        JLabel userPasswordLabel = new JLabel("Password");
        userPasswordLabel.setFont(tableHeadFont);

        JLabel userEmailLabel = new JLabel("Email");
        userEmailLabel.setFont(tableHeadFont);

        JLabel userIdValueLabel = new JLabel();
        JLabel userNameValueLabel = new JLabel();
        JLabel userPasswordValueLabel = new JLabel();
        JLabel userEmailValueLabel = new JLabel();

        // Organizing components
        gbc.gridx = -1;
        gbc.gridy = -1;
        gbc.gridwidth = 2;

        // Row 0
        gbc.gridx++;
        gbc.gridy++;
        this.add(this.errorMessageLabel, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 6;

        gbc.insets = new Insets(10, 10, 40, 10);

        this.add(tableLabel, gbc);

        if (this.users != null) {
            gbc.gridwidth = 1;
            gbc.insets = new Insets(10, 10, 10, 10);

            gbc.gridy++;

            gbc.gridx = 0;
            this.add(userIdLabel, gbc);

            gbc.gridx = 1;
            this.add(userNameLabel, gbc);

            gbc.gridx = 2;
            this.add(userPasswordLabel, gbc);

            gbc.gridx = 3;
            this.add(userEmailLabel, gbc);

            gbc.gridwidth = 2;

            gbc.gridx = 4;
            this.add(actionsLabel, gbc);

            gbc.gridwidth = 1;

            for (User user : this.users) {
                // Add the user ID value
                gbc.gridy++;

                gbc.gridx = 0;

                userIdValueLabel = new JLabel(String.valueOf(user.getUserId()));
                userIdValueLabel.setFont(tableBodyFont);

                this.add(userIdValueLabel, gbc);

                // Add the username value
                gbc.gridx++;

                userNameValueLabel = new JLabel(user.getUserName());
                userNameValueLabel.setFont(tableBodyFont);

                this.add(userNameValueLabel, gbc);

                // Add the password Value Of The User
                gbc.gridx++;

                userPasswordValueLabel = new JLabel(user.getUserPassword());
                userPasswordValueLabel.setFont(tableBodyFont);

                this.add(userPasswordValueLabel, gbc);

                // Add the Email Value of the user
                gbc.gridx++;

                userEmailValueLabel = new JLabel(user.getUserEmail());
                userEmailValueLabel.setFont(tableBodyFont);

                this.add(userEmailValueLabel, gbc);

                // Add the Update Button
                gbc.gridx++;

                this.updateButton = new JButton("Update");

                // Style the button
                updateButton.setFocusable(false);
                updateButton.setFont(buttonFont);
                updateButton.setBackground(new Color(0xFFFF33));

                // Setup the update button functionality in the method below the constructor
                this.setupUpdateButton(user);

                this.add(this.updateButton, gbc);

                // Add the Delete button
                gbc.gridx++;

                this.deleteButton = new JButton("Delete");

                // Style the delete button
                deleteButton.setFocusable(false);
                deleteButton.setFont(buttonFont);
                deleteButton.setBackground(new Color(0xFF3333));

                // Setup the delete button functionality in the method below the constructor
                this.setupDeleteButton(user);

                // Add the delete button
                this.add(this.deleteButton, gbc);

            }
        }
        gbc.insets = new Insets(30, 10, 10, 10);

        // Below the table add the Add button and the Back button
        gbc.gridy++;

        gbc.gridx = 0;
        gbc.gridwidth = 3;

        JButton backButton = new JButton("Back");
        backButton.setFocusable(false);
        backButton.setFont(buttonFont);
        backButton.setBackground(new Color(0xFF3333));

        this.add(backButton, gbc);

        backButton.addActionListener(this);

        gbc.gridx = 4;
        gbc.gridwidth = 3;
        this.add(this.addButton, gbc);

        // Add ActionListener to the Add button
        this.addButton.addActionListener(this);

        // Make the frame/window visible
        this.setVisible(true);
    }

    // Handles delete button functionality
    private void setupDeleteButton(User user) {
        deleteButton.addActionListener(e -> {
            this.dispose(); // Close this window
            new DeleteFrame(user); // Open the delete frame/window
        });
    }

    // Handles update button functionality
    private void setupUpdateButton(User user) {
        this.updateButton.addActionListener(e -> {
            this.dispose(); // Close this window
            new FormFrame(user); // Open the update frame/window
        });
    }

    // Handles add and cancel buttons functionality
    @Override
    public void actionPerformed(ActionEvent e) {
        // If the add button is pressed, close this window and open the Add Form Window
        if (e.getSource() == this.addButton) {
            this.dispose();
            new FormFrame(null);
        } else {
            this.dispose();
            new HomePageFrame();
        }
    }

}
