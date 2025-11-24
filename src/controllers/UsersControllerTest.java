package controllers;

import java.util.ArrayList;
import models.User;

// Run this test class before other test classes
public class UsersControllerTest {
    public static void main(String[] args) {

        try {
            // Initialize controller
            UsersController usersController = new UsersController();

            // Testing add/Create functionality
            User firstUser = new User("denih", "denideni2001", "deni@gmail.com");
            User secondUser = new User("test123", "test123123", "test@example.com");
            User thirdUser = new User("shkelqim12", "java4life", "cimicimi@yahoo.com");

            usersController.add(firstUser);
            usersController.add(secondUser);
            usersController.add(thirdUser);

            // Testing the get all users functionality
            ArrayList<User> allUsers = new ArrayList<User>();
            allUsers = usersController.getAll();

            System.out.println("\nUser table initial state:\n");
            for (User user : allUsers) {
                System.out.println(user);
            }

            // Testing the get User by id functionality
            System.out.println("\nDetails of User with ID 1: " + usersController.getById(1) + "\n");

            // Testing the delete functionality
            System.out.println("\nDeleting User with id 2...\n");
            usersController.delete(2);

            allUsers = usersController.getAll();

            System.out.println("\nUsers table after delete operation:\n");
            for (User user : allUsers) {
                System.out.println(user); // Can be changed to use functional programming
            }

            // Testing the update functionality
            System.out.println("\nUpdating User with id 3...\n");

            User thirdUserUpdated = new User("shkelqim12", "C++4life", "cimicimi@yahoo.com");
            usersController.update(3, thirdUserUpdated);

            allUsers = usersController.getAll();

            System.out.println("\nUsers table after update operation:\n");
            for (User user : allUsers) {
                System.out.println(user); // Can be changed to use functional programming
            }

            /*
             * // Testing the drop tables functionality
             * usersController.dropTablesIfTheyExist();
             * 
             * allUsers = usersController.getAll();
             * 
             * System.out.
             * println("\nUsers table ending state (The table should not exist anymore):\n"
             * );
             * 
             * if (allUsers != null) {
             * for (User user : allUsers) {
             * System.out.println(user); // Can be changed to use functional programming
             * }
             * } else {
             * System.out.println("\nUsers table does not exist.\n");
             * }
             */
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
