
class Vehicle {

    String registrationNumber;
    String vehicleType;

    static int totalVehicles = 0;

    Vehicle(String number, String type) {
        registrationNumber = number;
        vehicleType = type;

        totalVehicles++;
    }

    void displayDetails() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("-------------------------");
    }

    static void displayTotalVehicles() {
        System.out.println("Total Registered Vehicles: " + totalVehicles);
    }

    static void compareCategory(Vehicle v1, Vehicle v2) {
        if (v1.vehicleType.equalsIgnoreCase(v2.vehicleType)) {
            System.out.println("Both vehicles belong to the same category.");
        } else {
            System.out.println("Vehicles belong to different categories.");
        }
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");

        System.out.println("VEHICLE DETAILS");
        System.out.println("===============");

        v1.displayDetails();
        v2.displayDetails();
        v3.displayDetails();

        Vehicle.displayTotalVehicles();

        System.out.println("\nCATEGORY COMPARISON");

        Vehicle.compareCategory(v1, v2);
        Vehicle.compareCategory(v1, v3);
    }
}
