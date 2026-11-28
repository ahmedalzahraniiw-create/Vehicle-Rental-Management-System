// Car information
public class Vehicle {

    private String name;               // Car model
    private String brand;              // Car brand
    private Boolean available;         // Rental status
    private Integer year;              // Model year
    private Boolean insuranceIncluded; // Insurance
    private Double dailyRate;          // Price per day

    // Create a car
    public Vehicle(String name, String brand) {
        this.name = name;
        this.brand = brand;
        this.available = true;
    }

    // Add full car details
    public Vehicle(String name, String brand, int year,
                   boolean insuranceIncluded, double dailyRate) {
        this(name, brand);
        this.year = year;
        this.insuranceIncluded = insuranceIncluded;
        this.dailyRate = dailyRate;
    }

    // Getters and setters

    // Get car name
    public String getName() {
        return name;
    }

    // Change car name
    public void setName(String name) {
        this.name = name;
    }

    // Get brand
    public String getBrand() {
        return brand;
    }

    // Change brand
    public void setBrand(String brand) {
        this.brand = brand;
    }

    // Check availability
    public Boolean getAvailable() {
        return available;
    }

    // Update availability
    public void setAvailable(Boolean available) {
        this.available = available;
    }

    // Get year
    public Integer getYear() {
        return year;
    }

    // Change year
    public void setYear(Integer year) {
        this.year = year;
    }

    // Check insurance
    public Boolean getInsuranceIncluded() {
        return insuranceIncluded;
    }

    // Update insurance
    public void setInsuranceIncluded(Boolean insuranceIncluded) {
        this.insuranceIncluded = insuranceIncluded;
    }

    // Get daily rate
    public Double getDailyRate() {
        return dailyRate;
    }

    // Change daily rate
    public void setDailyRate(Double dailyRate) {
        this.dailyRate = dailyRate;
    }
}
