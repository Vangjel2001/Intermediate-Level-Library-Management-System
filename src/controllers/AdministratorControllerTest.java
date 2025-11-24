package controllers;

import java.util.ArrayList;

import models.Administrator;

public class AdministratorControllerTest {
    public static void main(String[] args) {

        try {
            AdministratorController administratorController = new AdministratorController();

            // Testing add/Create functionality
            Administrator administrator = new Administrator("Admin", "admin123");

            administratorController.addDefaultAdministrator(administrator);

            // Testing the get all administrators functionality
            ArrayList<Administrator> allAdministrators = new ArrayList<Administrator>();
            allAdministrators = administratorController.getAllAdministrators();

            System.out.println("\nAdministrator table initial state:\n");
            for (Administrator admin : allAdministrators) {
                System.out.println(admin);
            }

            // Testing the update functionality
            Administrator updatedAdministrator = new Administrator("Admin", "admin123?;../");
            administratorController.updateAdministrator("Admin", updatedAdministrator);

            allAdministrators = administratorController.getAllAdministrators();

            System.out.println("\nAdministrator table state after update operation:\n");
            for (Administrator admin : allAdministrators) {
                System.out.println(admin);
            }

            /*
             * // Testing the drop tables functionality
             * administratorController.dropTablesIfTheyExist();
             * 
             * allAdministrators = administratorController.getAllAdministrators();
             * System.out.
             * println("\nAdministrator Table State After Drop Tables Operation:\n");
             * 
             * if (allAdministrators != null) {
             * for (Administrator admin : allAdministrators) {
             * System.out.println(admin);
             * }
             * } else {
             * System.out.println("The administrator table does not exist anymore.");
             * }
             */
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
