import java.util.ArrayList;
import java.util.Scanner;

public class RentalSystem {
    private ArrayList<Vehicle> vehicles;
    private Scanner scanner;

    public RentalSystem() {
        vehicles = new ArrayList<>();
        scanner = new Scanner(System.in);

        // Add some vehicles
        vehicles.add(new Car("Toyota Camry", 50));
        vehicles.add(new Bike("Yamaha R15", 20));
        vehicles.add(new Truck("Ford F-150", 100));
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n--- Vehicle Rental System ---");
            System.out.println("1. Show Available Vehicles");
            System.out.println("2. Rent a Vehicle");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    showVehicles();
                    break;
                case 2:
                    rentVehicle();
                    break;
                case 3:
                    System.out.println("Thank you for using the Vehicle Rental System!");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private void showVehicles() {
        System.out.println("\nAvailable Vehicles:");
        for (int i = 0; i < vehicles.size(); i++) {
            System.out.println((i + 1) + ". " + vehicles.get(i));
        }
    }

    private void rentVehicle() {
        showVehicles();
        System.out.print("\nEnter vehicle number to rent: ");
        int number = scanner.nextInt();
        scanner.nextLine();

        if (number < 1 || number > vehicles.size()) {
            System.out.println("Invalid vehicle number!");
            return;
        }

        Vehicle selectedVehicle = vehicles.get(number - 1);
        System.out.print("Enter number of days: ");
        int days = scanner.nextInt();
        scanner.nextLine();

        if (days <= 0) {
            System.out.println("Invalid number of days!");
            return;
        }

        double total = selectedVehicle.getRatePerDay() * days;
        System.out.println("You rented " + selectedVehicle.getModel() +
                " (" + selectedVehicle.getType() + ") for " + days + " days.");
        System.out.println("Total cost: $" + total);
    }
}
