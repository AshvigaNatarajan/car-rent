package car.main;

import car.service.CarService;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final CarService carService = new CarService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Car Rental System ===");

        boolean running = true;
        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. List Cars");
            System.out.println("2. Rent a Car");
            System.out.println("3. Return a Car");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            switch (scanner.nextLine()) {
                case "1" -> listCars();
                case "2" -> rentCar();
                case "3" -> returnCar();
                case "4" -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void listCars() {
        List<Car> cars = carService.listCars();
        System.out.println("\nAvailable Cars:");
        for (Car c : cars) {
            System.out.println(c);
            if (!c.isAvailable()) {
                System.out.println("  Rented on: " + c.getRentDate());
                System.out.println("  Return date: " + c.getReturnDate());
                System.out.println("  Total: ₹" + c.getTotalPrice());
            }
        }
    }

    private static void rentCar() {
        try {
            System.out.print("Enter car ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter rent date (dd-mm-yyyy): ");
            String rentDate = scanner.nextLine();
            System.out.print("Enter number of days: ");
            int days = Integer.parseInt(scanner.nextLine());
            carService.rentCar(id, rentDate, days);
            System.out.println("Car rented successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void returnCar() {
        try {
            System.out.print("Enter car ID to return: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter return date (dd-mm-yyyy): ");
            String returnDate = scanner.nextLine();
            carService.returnCar(id, returnDate);
            System.out.println("Car returned successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
