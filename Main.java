import java.time.Year;
import java.util.Scanner;

// Main program
public class Main {

    // User input
    static Scanner input = new Scanner(System.in);

    // Rental system
    static RentalManagement rental = new RentalManagement();

    public static void main(String[] args) {

        // Starting cars
        rental.addVehicle(new Vehicle("Camry", "Toyota", 2024, true, 150.0));
        rental.addVehicle(new Vehicle("Taurus", "Ford", 2023, true, 130.0));
        rental.addVehicle(new Vehicle("Accord", "Honda", 2025, false, 170.0));

        showMainMenu();
    }

    
    // Menus
    

    // Main menu
    static void showMainMenu() {
        while (true) {
            System.out.println("\n=== Welcome to Vehicle Rental System ===");
            System.out.println("Select your role:");
            System.out.println("1. Agent");
            System.out.println("2. Client");
            System.out.println("3. Exit");

            int choice = readInt("Enter your choice: ", 1, 3);

            switch (choice) {
                case 1 -> showAgentMenu();
                case 2 -> showClientMenu();
                case 3 -> {
                    System.out.println("Thank you for using the Vehicle Rental System.");
                    System.out.println("Goodbye!");
                    return;
                }
            }
        }
    }

    // Agent menu
    static void showAgentMenu() {
        while (true) {
            System.out.println("\n--- Agent ---");
            System.out.println("1. Add a New Vehicle");
            System.out.println("2. Display Available Vehicles");
            System.out.println("3. Search for a Vehicle");
            System.out.println("4. Rent a Vehicle");
            System.out.println("5. Return a Vehicle");
            System.out.println("6. Back to Main Menu");

            int choice = readInt("Enter your choice: ", 1, 6);

            switch (choice) {
                case 1 -> addVehicle();
                case 2 -> rental.displayAvailableVehicles();
                case 3 -> agentSearch();
                case 4 -> rentVehicle();
                case 5 -> {
                    String name = readText("Enter the vehicle name to return: ");
                    rental.returnVehicle(name);
                }
                case 6 -> {
                    return; // Back to main menu
                }
            }
        }
    }

    // Client menu
    static void showClientMenu() {
        while (true) {
            System.out.println("\n--- Client ---");
            System.out.println("1. Search for a Vehicle by name");
            System.out.println("2. Search for a Vehicle by brand");
            System.out.println("3. Back to Main Menu");

            int choice = readInt("Enter your choice: ", 1, 3);

            if (choice == 3) {
                return; // Back to main menu
            }
            searchBy(choice);
        }
    }

    
    // Actions
    

    // Add a car
    static void addVehicle() {
        System.out.println("\nEnter the details of the new vehicle:");
        String name = readText("Vehicle name (model): ");
        String brand = readText("Vehicle brand: ");
        int maxYear = Year.now().getValue() + 1; // Allow next year
        int year = readInt("Manufacturing year (1990-" + maxYear + "): ", 1990, maxYear);
        boolean insurance = readYesNo("Insurance included? (yes/no): ");
        double rate = readPositiveDouble("Daily rental rate (SAR): ");

        Vehicle vehicle = new Vehicle(name, brand, year, insurance, rate);
        if (rental.addVehicle(vehicle)) {
            System.out.println("Vehicle added successfully: " + brand + " " + name);
        }
    }

    // Rent a car
    static void rentVehicle() {
        String name = readText("Enter the vehicle name to rent: ");
        int days = readInt("Number of rental days (1-365): ", 1, 365);
        rental.rentVehicle(name, days);
    }

    // Agent search
    static void agentSearch() {
        System.out.println("\n1. Search by Name");
        System.out.println("2. Search by Brand");
        int choice = readInt("Enter your choice: ", 1, 2);
        searchBy(choice);
    }

    // Search by name or brand
    static void searchBy(int choice) {
        if (choice == 1) {
            rental.searchByName(readText("Enter the vehicle name: "));
        } else {
            rental.searchByBrand(readText("Enter the vehicle brand: "));
        }
    }

    
    // Input checks
    

    // Read input
    static String readLine() {
        if (!input.hasNextLine()) {
            System.out.println("\nNo more input. Exiting the program.");
            System.exit(0);
        }
        return input.nextLine().trim();
    }

    // Check whole number
    static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = readLine();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Invalid input: please enter a number from "
                        + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: \"" + line + "\" is not a whole number.");
            }
        }
    }

    // Check positive price
    static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = readLine();
            try {
                double value = Double.parseDouble(line);
                if (Double.isFinite(value) && value > 0) {
                    return value;
                }
                System.out.println("Invalid input: the rate must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: \"" + line + "\" is not a valid number.");
            }
        }
    }

    // Read yes or no
    static boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = readLine().toLowerCase();
            switch (line) {
                case "yes", "y", "true" -> {
                    return true;
                }
                case "no", "n", "false" -> {
                    return false;
                }
                default -> System.out.println("Invalid input: please type yes or no.");
            }
        }
    }

    // Check empty text
    static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = readLine();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Invalid input: this field cannot be empty.");
        }
    }
}
