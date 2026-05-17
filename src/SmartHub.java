import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SmartHub {
    public static void main(String[] args) {
        // ARRAYLIST & POLYMORPHISM: Storing different subclasses in a single list of the Superclass type
        ArrayList<SmartDevice> homeDevices = new ArrayList<>();
        Scanner scanner = new Scanner(System.in); // USER INPUT

        // Adding some default devices
        homeDevices.add(new SmartLight("Living Room Light", 80));
        homeDevices.add(new SmartThermostat("Hallway Thermo", 72.5));

        boolean systemRunning = true;

        System.out.println("=== Welcome to the Smart Hub OS ===");

        while (systemRunning) {
            System.out.println("\n1. View All Devices");
            System.out.println("2. Add a New Smart Light");
            System.out.println("3. Exit System");
            System.out.print("Select an option: ");

            // EXCEPTION HANDLING (try-catch block)
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume the newline character

                switch (choice) {
                    case 1:
                        System.out.println("\n--- Device Status ---");
                        // POLYMORPHISM: Calling showStatus() on the abstract reference.
                        // Java knows which specific overridden method to execute at runtime.
                        for (SmartDevice device : homeDevices) {
                            device.showStatus();
                        }
                        break;

                    case 2:
                        System.out.print("Enter a name/ID for the new light: ");
                        String id = scanner.nextLine();
                        System.out.print("Enter brightness (0-100): ");
                        int bright = scanner.nextInt();

                        // If user enters 150, the SmartLight class throws an IllegalArgumentException
                        SmartLight newLight = new SmartLight(id, bright);
                        homeDevices.add(newLight);
                        System.out.println("✅ " + id + " successfully added!");
                        break;

                    case 3:
                        System.out.println("Shutting down Smart Hub. Goodbye!");
                        systemRunning = false;
                        break;

                    default:
                        System.out.println("⚠️ Invalid option. Please choose 1, 2, or 3.");
                }

            } catch (InputMismatchException e) {
                // Catches the error if a user types text when asked for an integer
                System.out.println("❌ ERROR: Invalid input type. Please enter a number.");
                scanner.nextLine(); // Clear the bad input from the scanner buffer
            } catch (IllegalArgumentException e) {
                // Catches the validation error thrown from our Encapsulated setter in SmartLight
                System.out.println("❌ ERROR: " + e.getMessage());
            } catch (Exception e) {
                // A generic catch-all for any unforeseen errors
                System.out.println("❌ AN UNEXPECTED ERROR OCCURRED: " + e.getMessage());
            }
        }

        scanner.close(); // Prevent memory leaks
    }
}