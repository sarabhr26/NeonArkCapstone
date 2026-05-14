package com.neonark.menu;

import com.neonark.client.ApiClient;

import java.util.Scanner;

/*
 * Main CLI menu for Neon Ark.
 */
public class MainMenu {

    private final Scanner scanner;

    private final ApiClient apiClient;

    /*
     * Constructor.
     */
    public MainMenu() {

        this.scanner = new Scanner(System.in);

        this.apiClient = new ApiClient();
    }

    /*
     * Start CLI loop.
     */
    public void start() {

        boolean running = true;

        while (running) {

            printMenu();

            System.out.print(
                    "Select an option: "
            );

            String input =
                    scanner.nextLine();

            switch (input) {
                case "8":
                    viewAllUsers();
                    break;
                case "7":
                    findCreaturesByFeedingTime();
                    break;
                case "6":
                    viewCreatureObservations();
                    break;
                case "5":
                    removeCreature();
                    break;
                case "4":
                    renameCreature();
                    break;
                case "3":
                    registerNewCreature();
                    break;
                case "2":
                    viewCreatureById();
                    break;

                case "1":
                    listAllCreatures();
                    break;

                case "0":
                    running = exitSystem();
                    break;

                default:
                    System.out.println(
                            "\nInvalid option.\n"
                    );
            }
        }
    }

    /*
     * Print CLI menu.
     */
    private void printMenu() {

        System.out.println(
                "\n====================================="
        );

        System.out.println(
                "       NEON ARK CLI SYSTEM"
        );

        System.out.println(
                "====================================="
        );

        System.out.println(
                "1. List all creatures"
        );

        System.out.println(
                "2. View creature by ID"
        );

        System.out.println(
                "3. Register new creature"
        );

        System.out.println(
                "4. Rename creature"
        );

        System.out.println(
                "5. Remove creature"
        );

        System.out.println(
                "6. View creature observations/notes"
        );

        System.out.println(
                "7. Find creatures by feeding time"
        );

        System.out.println(
                "\n--- Admin Only ---"
        );

        System.out.println(
                "8. View all system users"
        );

        System.out.println(
                "\n0. Exit"
        );

        System.out.println(
                "-------------------------------------"
        );
    }

    /*
     * Menu option #1.
     */
    private void listAllCreatures() {

        try {

            String response =
                    apiClient.get(
                            "/api/creatures"
                    );

            System.out.println(
                    "\n=== Creature List ==="
            );

            System.out.println(response);

        } catch (Exception e) {

            System.out.println(
                    "\nError contacting server."
            );
        }
    }
    /*
     * Menu option #2.
     */
    private void viewCreatureById() {

        try {

            System.out.print(
                    "\nEnter creature ID: "
            );

            String id =
                    scanner.nextLine();

            String response =
                    apiClient.get(
                            "/api/creatures/" + id
                    );

            System.out.println(
                    "\n=== Creature Details ==="
            );

            System.out.println(response);

        } catch (Exception e) {

            System.out.println(
                    "\nError contacting server."
            );
        }
    }
    /*
     * Menu option #3.
     */
    /*
     * Menu option #3.
     */
    private void registerNewCreature() {

        try {

            System.out.print(
                    "\nEnter creature name: "
            );

            String name =
                    scanner.nextLine();

            System.out.print(
                    "Enter status (ACTIVE or INTAKE): "
            );

            String status =
                    scanner.nextLine();

            System.out.print(
                    "Enter habitat ID: "
            );

            String habitatId =
                    scanner.nextLine();

            String jsonBody =
                    "{"
                            + "\"name\":\"" + name + "\","
                            + "\"status\":\"" + status + "\","
                            + "\"habitatId\":" + habitatId
                            + "}";

            String response =
                    apiClient.post(
                            "/api/creatures",
                            jsonBody
                    );

            System.out.println(
                    "\n=== Creature Registered ==="
            );

            System.out.println(response);

        } catch (Exception e) {

            System.out.println(
                    "\nError creating creature."
            );
        }
    }
    /*
     * Menu option #4.
     */
    private void renameCreature() {

        try {

            System.out.print("\nEnter creature ID: ");
            String id = scanner.nextLine();

            System.out.print("Enter new creature name: ");
            String newName = scanner.nextLine();

            System.out.print("Confirm rename? (yes/no): ");
            String confirm = scanner.nextLine();

            if (!confirm.equalsIgnoreCase("yes")) {
                System.out.println("\nRename cancelled.");
                return;
            }

            String jsonBody =
                    "{"
                            + "\"name\":\"" + newName + "\""
                            + "}";

            String response =
                    apiClient.put(
                            "/api/creatures/" + id + "/name",
                            jsonBody
                    );

            System.out.println("\n=== Creature Renamed ===");
            System.out.println(response);

        } catch (Exception e) {

            System.out.println("\nError renaming creature.");
        }
    }
    /*
     * Menu option #5.
     */
    private void removeCreature() {

        try {

            System.out.print("\nEnter creature ID to remove: ");
            String id = scanner.nextLine();

            System.out.print("Confirm removal? (yes/no): ");
            String confirm = scanner.nextLine();

            if (!confirm.equalsIgnoreCase("yes")) {
                System.out.println("\nRemoval cancelled.");
                return;
            }

            String response =
                    apiClient.delete(
                            "/api/creatures/" + id
                    );

            System.out.println("\n=== Creature Removed ===");
            System.out.println(response);

        } catch (Exception e) {

            System.out.println("\nError removing creature.");
        }
    }
    /*
     * Menu option #6.
     */
    private void viewCreatureObservations() {

        try {

            System.out.print("\nEnter creature ID: ");
            String id = scanner.nextLine();

            String response =
                    apiClient.get(
                            "/api/creatures/" + id + "/observations"
                    );

            System.out.println("\n=== Creature Observations ===");
            System.out.println(response);

        } catch (Exception e) {

            System.out.println("\nError loading observations.");
        }
    }
    /*
     * Menu option #7.
     */
    private void findCreaturesByFeedingTime() {

        try {

            System.out.print("\nEnter feeding time (HH:MM): ");
            String time = scanner.nextLine();

            String response =
                    apiClient.get(
                            "/api/feedings?time=" + time
                    );

            System.out.println("\n=== Feeding Schedule ===");
            System.out.println(response);

        } catch (Exception e) {

            System.out.println("\nError loading feeding schedule.");
        }
    }
    /*
     * Menu option #8.
     */
    private void viewAllUsers() {

        try {

            String response =
                    apiClient.get(
                            "/api/admin/users"
                    );

            System.out.println(
                    "\n=== System Users ==="
            );

            System.out.println(response);

        } catch (Exception e) {

            System.out.println(
                    "\nError loading users."
            );
        }
    }

    /*
     * Exit confirmation.
     */
    private boolean exitSystem() {

        System.out.print(
                "\nAre you sure you want to exit? (yes/no): "
        );

        String confirm =
                scanner.nextLine();

        return !confirm.equalsIgnoreCase(
                "yes"
        );
    }
}
