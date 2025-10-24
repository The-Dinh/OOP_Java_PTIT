package abc;

import java.util.*;

class Vehicle {
    private String vin;
    private String manufacturer;
    private int year;
    private double cost;
    private String color;

    public Vehicle(String vin, String manufacturer, int year, double cost, String color) {
        this.vin = vin;
        this.manufacturer = manufacturer;
        this.year = year;
        this.cost = cost;
        this.color = color;
    }

    public String getVin() {
        return vin;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getYear() {
        return year;
    }

    public double getCost() {
        return cost;
    }

    public String getColor() {
        return color;
    }

    @Override
    public String toString() {
        return String.format("%-10s %-15s %-6d %-10.2f %-10s", 
                              vin, manufacturer, year, cost, color);
    }
}

public class VehicleManagement {
    static Scanner sc = new Scanner(System.in);
    static List<Vehicle> vehicles = new ArrayList<>();

    
    public static void inputVehicles() {
        System.out.print("Enter number of vehicles: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter vehicle " + (i + 1));
            System.out.print("VIN: ");
            String vin = sc.nextLine();
            System.out.print("Manufacturer: ");
            String manu = sc.nextLine();
            System.out.print("Year: ");
            int year = sc.nextInt();
            System.out.print("Cost: ");
            double cost = sc.nextDouble();
            sc.nextLine();
            System.out.print("Color: ");
            String color = sc.nextLine();

            vehicles.add(new Vehicle(vin, manu, year, cost, color));
        }
    }

    
    public static void viewVehicles() {
        System.out.printf("\n%-10s %-15s %-6s %-10s %-10s\n", "VIN", "Manufacturer", "Year", "Cost", "Color");
        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
        System.out.println("Total vehicles: " + vehicles.size());
    }

    
    public static void searchByAttribute() {
        System.out.print("\nSearch by (manufacturer/year/cost/color): ");
        String type = sc.next().toLowerCase();
        sc.nextLine();

        switch (type) {
            case "manufacturer":
                System.out.print("Enter manufacturer (exact or part): ");
                String manu = sc.nextLine().toLowerCase();
                vehicles.stream()
                        .filter(v -> v.getManufacturer().toLowerCase().contains(manu))
                        .forEach(System.out::println);
                break;
            case "year":
                System.out.print("Enter year: ");
                int year = sc.nextInt();
                vehicles.stream()
                        .filter(v -> v.getYear() == year)
                        .forEach(System.out::println);
                break;
            case "cost":
                System.out.print("Enter cost: ");
                double cost = sc.nextDouble();
                vehicles.stream()
                        .filter(v -> v.getCost() == cost)
                        .forEach(System.out::println);
                break;
            case "color":
                System.out.print("Enter color (exact or part): ");
                String color = sc.nextLine().toLowerCase();
                vehicles.stream()
                        .filter(v -> v.getColor().toLowerCase().contains(color))
                        .forEach(System.out::println);
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    
    public static void searchByRange() {
        System.out.print("\nSearch range by (year/cost): ");
        String type = sc.next().toLowerCase();

        System.out.print("From: ");
        double from = sc.nextDouble();
        System.out.print("To: ");
        double to = sc.nextDouble();

        switch (type) {
            case "year":
                vehicles.stream()
                        .filter(v -> v.getYear() >= from && v.getYear() <= to)
                        .forEach(System.out::println);
                break;
            case "cost":
                vehicles.stream()
                        .filter(v -> v.getCost() >= from && v.getCost() <= to)
                        .forEach(System.out::println);
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    
    public static void sortVehicles() {
        System.out.print("\nSort by (manufacturer/year/cost/color): ");
        String type = sc.next().toLowerCase();

        switch (type) {
            case "manufacturer":
                vehicles.sort(Comparator.comparing(Vehicle::getManufacturer));
                break;
            case "year":
                vehicles.sort(Comparator.comparingInt(Vehicle::getYear));
                break;
            case "cost":
                vehicles.sort(Comparator.comparingDouble(Vehicle::getCost));
                break;
            case "color":
                vehicles.sort(Comparator.comparing(Vehicle::getColor));
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }
        viewVehicles();
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Vehicle Management System ---");
            System.out.println("1. Input data of vehicles");
            System.out.println("2. View list of vehicles");
            System.out.println("3. Search by attribute");
            System.out.println("4. Search by range");
            System.out.println("5. Sort vehicles");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: inputVehicles(); break;
                case 2: viewVehicles(); break;
                case 3: searchByAttribute(); break;
                case 4: searchByRange(); break;
                case 5: sortVehicles(); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}