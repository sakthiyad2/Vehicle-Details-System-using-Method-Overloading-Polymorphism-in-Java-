import java.util.Scanner;

class MyVehicle {
    public void displayDetails(String model, String type, double mileage, double fuelCapacity, int seats) {
        System.out.println("\n----- Car Details -----");
        System.out.println("Model: " + model);
        System.out.println("Type: " + type);
        System.out.println("Seats: " + seats);
        System.out.println("Mileage: " + mileage);
        System.out.println("Fuel Capacity: " + fuelCapacity);
    }

    public void displayDetails(String model, String type, double mileage, double fuelCapacity, boolean pillionSeat) {
        System.out.println("\n----- Bike Details -----");
        System.out.println("Model: " + model);
        System.out.println("Type: " + type);
        System.out.println("Pillion Seat: " + (pillionSeat ? "Yes" : "No"));
        System.out.println("Mileage: " + mileage);
        System.out.println("Fuel Capacity: " + fuelCapacity);
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        Scanner S = new Scanner(System.in);
        MyVehicle v = new MyVehicle();

        System.out.println("Choose Vehicle Type: 1 for Car, 2 for Bike");
        int choice = S.nextInt();
        S.nextLine(); 

        if (choice == 1) {
            System.out.println("Enter Car Model:");
            String carModel = S.nextLine();
            System.out.println("Enter Car Type:");
            String carType = S.nextLine();
            System.out.println("Enter Car Mileage:");
            double carMileage = S.nextDouble();
            System.out.println("Enter Car Fuel Capacity:");
            double carFuel = S.nextDouble();
            System.out.println("Enter Number of Seats:");
            int seats = S.nextInt();

            v.displayDetails(carModel, carType, carMileage, carFuel, seats);
        } else if (choice == 2) {
            S.nextLine(); // Clear buffer
            System.out.println("Enter Bike Model:");
            String bikeModel = S.nextLine();
            System.out.println("Enter Bike Type:");
            String bikeType = S.nextLine();
            System.out.println("Enter Bike Mileage:");
            double bikeMileage = S.nextDouble();
            System.out.println("Enter Bike Fuel Capacity:");
            double bikeFuel = S.nextDouble();
            System.out.println("Does it have Pillion Seat? (true/false)");
            boolean pillion = S.nextBoolean();

            v.displayDetails(bikeModel, bikeType, bikeMileage, bikeFuel, pillion);
        } else {
            System.out.println("Invalid choice! Please enter 1 for Car or 2 for Bike.");
        }

        S.close();
    }
}