import java.util.ArrayList;
import java.util.Scanner;

public class FleetApp {

    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println("\nFleet Management System");
            System.out.println("1. Print all vehicles");
            System.out.println("2. Add new car");
            System.out.println("3. Add new bus");
            System.out.println("4. Show total yearly insurance fees");
            System.out.println("5. Show vehicles older than N years");
            System.out.println("6. Perform service for all vehicles");
            System.out.println("7. Quit");
            System.out.print("Choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> printAllVehicles();
                case "2" -> addCar();
                case "3" -> addBus();
                case "4" -> showTotalInsurance();
                case "5" -> showOlderVehicles();
                case "6" -> performService();
                case "7" -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void printAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet");
            return;
        }
        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
    }

    private void addCar() {
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Year: ");
        int year = Integer.parseInt(scanner.nextLine());
        System.out.print("Base price: ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.print("Number of doors: ");
        int doors = Integer.parseInt(scanner.nextLine());

        vehicles.add(new Car(model, year, price, doors));
    }

    private void addBus() {
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Year: ");
        int year = Integer.parseInt(scanner.nextLine());
        System.out.print("Base price: ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.print("Passenger capacity: ");
        int capacity = Integer.parseInt(scanner.nextLine());

        vehicles.add(new Bus(model, year, price, capacity));
    }

    private void showTotalInsurance() {
        double total = 0;
        for (Vehicle v : vehicles) {
            total += v.calculateInsuranceFee();
        }
        System.out.println("Total insurance fee: " + total);
    }

    private void showOlderVehicles() {
        System.out.print("Current year: ");
        int currentYear = Integer.parseInt(scanner.nextLine());
        System.out.print("Older than N years: ");
        int n = Integer.parseInt(scanner.nextLine());

        for (Vehicle v : vehicles) {
            if (v.getAge(currentYear) > n) {
                System.out.println(v);
            }
        }
    }

    private void performService() {
        for (Vehicle v : vehicles) {
            if (v instanceof Servicable) {
                Servicable s = (Servicable) v;
                s.performService();
            }
        }
    }

    public static void main(String[] args) {
        new FleetApp().run();
    }
}
