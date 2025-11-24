package controllers;

import java.util.ArrayList;

import models.Book;
import models.DVD;
import models.LibraryItem;
import models.Magazine;

// Run this test class after the UsersControllerTestClass
public class LibraryItemsControllerTest {

    public static void main(String[] args) {
        try {
            // Initialize controller
            LibraryItemsController libraryItemsController = new LibraryItemsController();

            // Testing add/Create functionality
            LibraryItem book = new Book("Java Programming", 2005, (float) 14.2, true,
                    "Daniel Lang", "Education",
                    "122-23456-34-42-1");
            LibraryItem dvd = new DVD("Dragon Ball Garlic Jr.", 1994, (float) 9.7, true,
                    "Akira Toriyama");
            LibraryItem magazine = new Magazine("National Geographic", 1985, 10, true,
                    "90 Christmas Edition");

            libraryItemsController.add(book);
            libraryItemsController.add(dvd);
            libraryItemsController.add(magazine);

            // Testing the get all library items functionality
            ArrayList<LibraryItem> libraryItems = new ArrayList<LibraryItem>();
            libraryItems = libraryItemsController.getAll();

            System.out.println("\nLibrary Items table initial state:\n");
            for (LibraryItem item : libraryItems) {
                System.out.println(item);
            }

            // Testing the get library item by id functionality
            System.out.println("\nDetails of Library Item with ID 1: " + libraryItemsController.getById(1) + "\n");

            // Testing the delete functionality
            System.out.println("\nDeleting Library Item with id 2...\n");
            libraryItemsController.delete(2);

            libraryItems = libraryItemsController.getAll();

            System.out.println("\nLibrary Items table after delete operation:\n");
            for (LibraryItem item : libraryItems) {
                System.out.println(item);
            }

            // Testing the update functionality
            System.out.println("\nUpdating Library Item with id 3...\n");

            libraryItemsController.update(3, new Magazine("National Geographic", 1985, 10, true,
                    "90 New Year Edition"));

            libraryItems = libraryItemsController.getAll();

            System.out.println("\nLibrary Items table after update operation:\n");
            for (LibraryItem item : libraryItems) {
                System.out.println(item);
            }

            // Testing borrow item functionality
            libraryItemsController.borrowItem(1, 1);
            System.out.println("\nLibrary Items table after borrow operation:\n");
            for (LibraryItem item : libraryItemsController.getAll()) {
                System.out.println(item);
            }

            // Testing return item functionality
            libraryItemsController.returnItem(1);
            System.out.println("\nLibrary Items table after return operation:\n");
            for (LibraryItem item : libraryItemsController.getAll()) {
                System.out.println(item);
            }

            /*
             * // Testing the delete table functionality
             * libraryItemsController.dropTablesIfTheyExist();
             * 
             * libraryItems = libraryItemsController.getAll();
             * 
             * System.out.
             * println("\nLibrary Items table ending state (The table should not exist anymore):\n"
             * );
             * 
             * if (libraryItems != null) {
             * for (LibraryItem item : libraryItems) {
             * System.out.println(item);
             * }
             * } else {
             * System.out.println("Library Items Table Does Not Exist.");
             * }
             */
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
