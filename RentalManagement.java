import java.util.ArrayList;

// Manage rental cars
public class RentalManagement {

    // List of cars
    private final ArrayList<Vehicle> vehicles = new ArrayList<>();

    // Table format
    private static final String ROW_FORMAT = "%-3s %-12s %-10s %-6s %-10s %-12s %-10s%n";

    // Add a car
    public boolean addVehicle(Vehicle vehicle) {
        if (vehicle == null || isBlank(vehicle.getName()) || isBlank(vehicle.getBrand())) {
            System.out.println("Error: a vehicle must have a name and a brand.");
            return false;
        }
        vehicles.add(vehicle);
        return true;
    }

    // Show available cars
    public void displayAvailableVehicles() {
        ArrayList<Vehicle> availableList = new ArrayList<>();

        // Check availability
        for (Vehicle vehicle : vehicles) {
            if (Boolean.TRUE.equals(vehicle.getAvailable())) {
                availableList.add(vehicle);
            }
        }

        if (availableList.isEmpty()) {
            System.out.println("No vehicles are currently available.");
        } else {
            System.out.println("Available vehicles (" + availableList.size() + "):");
            printTable(availableList);
        }
    }

    // Search by car name
    public void searchByName(String name) {
        searchVehicles(name, true);
    }

    // Search by brand
    public void searchByBrand(String brand) {
        searchVehicles(brand, false);
    }

    // Rent a car
    public boolean rentVehicle(String name, int days) {
        if (isBlank(name)) {
            System.out.println("Error: please enter a vehicle name.");
            return false;
        }
        if (days <= 0) {
            System.out.println("Error: the number of days must be at least 1.");
            return false;
        }

        boolean exists = false; // Check if car exists

        for (Vehicle vehicle : vehicles) {
            if (sameText(vehicle.getName(), name)) {
                exists = true;
                // Rent only available cars
                if (Boolean.TRUE.equals(vehicle.getAvailable())) {
                    vehicle.setAvailable(false);
                    System.out.println("Rented: " + vehicle.getBrand() + " "
                            + vehicle.getName() + " for " + days + " day(s).");

                    // Calculate cost
                    if (vehicle.getDailyRate() != null) {
                        double total = vehicle.getDailyRate() * days;
                        System.out.printf("Total cost: %.2f SAR (%.2f SAR x %d day(s))%n",
                                total, vehicle.getDailyRate(), days);
                    }
                    if (Boolean.FALSE.equals(vehicle.getInsuranceIncluded())) {
                        System.out.println("Note: insurance is NOT included"
                                + " with this vehicle.");
                    }
                    return true;
                }
            }
        }

        // Rental failed
        if (exists) {
            System.out.println("Sorry, \"" + name.trim()
                    + "\" is already rented and not available right now.");
        } else {
            System.out.println("Error: no vehicle named \"" + name.trim() + "\" was found.");
        }
        return false;
    }

    // Return a car
    public boolean returnVehicle(String name) {
        if (isBlank(name)) {
            System.out.println("Error: please enter a vehicle name.");
            return false;
        }

        boolean exists = false; // Check if car exists

        for (Vehicle vehicle : vehicles) {
            if (sameText(vehicle.getName(), name)) {
                exists = true;
                // Return only rented cars
                if (Boolean.FALSE.equals(vehicle.getAvailable())) {
                    vehicle.setAvailable(true);
                    System.out.println("Returned: " + vehicle.getBrand() + " "
                            + vehicle.getName() + ". It is now available for rent.");
                    return true;
                }
            }
        }

        // Return failed
        if (exists) {
            System.out.println("Error: \"" + name.trim() + "\" is not currently rented.");
        } else {
            System.out.println("Error: no vehicle named \"" + name.trim() + "\" was found.");
        }
        return false;
    }

    // Search by name or brand
    private void searchVehicles(String query, boolean byName) {
        if (isBlank(query)) {
            System.out.println("Error: search text cannot be empty.");
            return;
        }

        ArrayList<Vehicle> results = new ArrayList<>();
        String text = query.trim().toLowerCase();

        for (Vehicle vehicle : vehicles) {
            String value = byName ? vehicle.getName() : vehicle.getBrand();
            if (value != null && value.toLowerCase().contains(text)) {
                results.add(vehicle);
            }
        }

        if (results.isEmpty()) {
            System.out.println("No matching vehicles found for \"" + query.trim() + "\".");
        } else {
            System.out.println(results.size() + " result(s) for \"" + query.trim() + "\":");
            printTable(results);
        }
    }

    // Show car table
    private void printTable(ArrayList<Vehicle> list) {
        System.out.printf(ROW_FORMAT,
                "#", "Name", "Brand", "Year", "Insurance", "Rate/Day", "Status");
        System.out.println("-".repeat(69));

        int number = 1;
        for (Vehicle v : list) {
            // Empty value
            System.out.printf(ROW_FORMAT,
                    number++,
                    v.getName(),
                    v.getBrand(),
                    v.getYear() == null ? "-" : v.getYear(),
                    v.getInsuranceIncluded() == null ? "-"
                            : (v.getInsuranceIncluded() ? "Included" : "No"),
                    v.getDailyRate() == null ? "-"
                            : String.format("%.2f SAR", v.getDailyRate()),
                    Boolean.TRUE.equals(v.getAvailable()) ? "Available" : "Rented");
        }
    }

    // Check missing text
    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    // Compare names
    private boolean sameText(String value, String query) {
        return value != null && value.trim().equalsIgnoreCase(query.trim());
    }
}
