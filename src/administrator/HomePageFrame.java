package administrator;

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

import administratorLibraryItemsView.LibraryItemTableFrame;
import administratorUsersView.TableFrame;

// The app landing page class
public class HomePageFrame extends JFrame implements ActionListener {

    // Buttons to send the user to the users table or the library items table
    private JButton usersTableButton;
    private JButton libraryItemsButton;

    public HomePageFrame() {

        // Styling for the buttons
        Font buttonFont = new Font("Helvetica Neue", Font.PLAIN, 13);

        // Setting window size, title, close operation and background color
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(900, 800);
        this.setTitle("Home");
        this.getContentPane().setBackground(Color.WHITE);

        // Setting a layout of rows and columns
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Setting component distance margins
        gbc.insets = new Insets(10, 10, 10, 10);

        this.libraryItemsButton = new JButton("View Library Items");
        this.libraryItemsButton.setFocusable(false);
        this.libraryItemsButton.setBackground(new Color(0xFFB266));
        this.libraryItemsButton.setFont(buttonFont);

        this.usersTableButton = new JButton("View Users");
        this.usersTableButton.setFocusable(false);
        this.usersTableButton.setBackground(new Color(0xFFB266));
        this.usersTableButton.setFont(buttonFont);

        JLabel homePageLabel = new JLabel("Welcome To The Library Management System!");
        homePageLabel.setFont(new Font("Helvetica Neue", Font.BOLD, 20));

        // Positioning frame components
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        this.add(homePageLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;

        this.add(this.libraryItemsButton, gbc);

        gbc.gridx = 1;
        this.add(this.usersTableButton, gbc);

        this.usersTableButton.addActionListener(this);
        this.libraryItemsButton.addActionListener(this);

        // Makes the frame visible
        this.setVisible(true);
    }

    // Handles buttons' functionality
    @Override
    public void actionPerformed(ActionEvent e) {
        // Close this window and go to the users table
        if (e.getSource() == this.usersTableButton) {
            this.dispose();
            new TableFrame();
        } else {
            // Close this window and go to the library items table
            this.dispose();
            new LibraryItemTableFrame();
        }
    }

}