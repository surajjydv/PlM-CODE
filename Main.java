import java.util.Scanner;

/**
 * Represents a vehicle with a license plate number.
 * Demonstrates Encapsulation.
 */
class Vehicle {
    private String licensePlate;

    public Vehicle(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getLicensePlate() {
        return licensePlate;
    }
}

/**
 * Represents a single parking spot.
 * Manages whether the spot is occupied and by which vehicle.
 * Demonstrates Encapsulation and Association.
 */
class ParkingSpot {
    private int spotNumber;
    private boolean isOccupied;
    private Vehicle vehicle;

    public ParkingSpot(int spotNumber) {
        this.spotNumber = spotNumber;
        this.isOccupied = false;
        this.vehicle = null;
    }

    public int getSpotNumber() {
        return spotNumber;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.isOccupied = true;
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.isOccupied = false;
    }

    public void displaySpotStatus() {
        System.out.print("Spot " + spotNumber + ": ");
        if (isOccupied) {
            System.out.println("Occupied by vehicle with license plate: " + vehicle.getLicensePlate());
        } else {
            System.out.println("Empty");
        }
    }
}

/**
 * Manages the entire parking lot, including all parking spots.
 * Demonstrates Aggregation.
 */
class ParkingLot {
    private ParkingSpot[] spots;
    private int capacity;

    public ParkingLot(int capacity) {
        this.capacity = capacity;
        this.spots = new ParkingSpot[capacity];
        for (int i = 0; i < capacity; i++) {
            spots[i] = new ParkingSpot(i + 1);
        }
    }

    public boolean parkVehicle(Vehicle vehicle) {
        for (int i = 0; i < capacity; i++) {
            if (!spots[i].isOccupied()) {
                spots[i].parkVehicle(vehicle);
                System.out.println("Vehicle with license plate " + vehicle.getLicensePlate() + " parked at spot " + (i + 1));
                return true;
            }
        }
        System.out.println("Sorry, the parking lot is full.");
        return false;
    }

    public boolean removeVehicle(String licensePlate) {
        for (int i = 0; i < capacity; i++) {
            if (spots[i].isOccupied() && spots[i].getVehicle().getLicensePlate().equalsIgnoreCase(licensePlate)) {
                spots[i].removeVehicle();
                System.out.println("Vehicle with license plate " + licensePlate + " removed from spot " + (i + 1));
                return true;
            }
        }
        System.out.println("Vehicle with license plate " + licensePlate + " not found.");
        return false;
    }

    public void displayParkingStatus() {
        System.out.println("\n--- Parking Lot Status ---");
        for (int i = 0; i < capacity; i++) {
            spots[i].displaySpotStatus();
        }
        System.out.println("--------------------------");
    }
}

/**
 * Main class to run the Parking Lot Management system.
 * Handles user interaction.
 */
public class ParkingLotManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ParkingLot parkingLot = new ParkingLot(10); // A parking lot with 10 spots

        while (true) {
            System.out.println("\n===== Parking Lot Management System =====");
            System.out.println("1. Park a Vehicle");
            System.out.println("2. Remove a Vehicle");
            System.out.println("3. View Parking Status");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter vehicle license plate: ");
                    String licensePlateToPark = scanner.nextLine();
                    Vehicle vehicleToPark = new Vehicle(licensePlateToPark);
                    parkingLot.parkVehicle(vehicleToPark);
                    break;
                case 2:
                    System.out.print("Enter vehicle license plate to remove: ");
                    String licensePlateToRemove = scanner.nextLine();
                    parkingLot.removeVehicle(licensePlateToRemove);
                    break;
                case 3:
                    parkingLot.displayParkingStatus();
                    break;
                case 4:
                    System.out.println("Thank you for using the system!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
