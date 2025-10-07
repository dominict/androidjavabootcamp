// Author: Prof. Dominic Thomas
// Course: Mastering Java Fundamentals and OOP
// Assignment: Vehicle → Car → ElectricCar Hierarchy

// -----------------------------
// Base Class: Vehicle
// -----------------------------
class Vehicle {
    protected String brand;
    protected int year;
    protected double mileage;

    // Constructor
    public Vehicle(String brand, int year, double mileage) {
        this.brand = brand;
        this.year = year;
        this.mileage = mileage;
    }

    // Method to start the vehicle
    public void start() {
        System.out.println(brand + " vehicle is starting...");
    }

    // Method to stop the vehicle
    public void stop() {
        System.out.println(brand + " vehicle is stopping.");
    }

    // Display basic vehicle info
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year + ", Mileage: " + mileage + " km");
    }
}

// -----------------------------
// Subclass: Car (inherits from Vehicle)
// -----------------------------
class Car extends Vehicle {
    protected int doors;
    protected String fuelType;

    // Constructor uses super() to reuse Vehicle initialization
    public Car(String brand, int year, double mileage, int doors, String fuelType) {
        super(brand, year, mileage); // Reuse Vehicle constructor
        this.doors = doors;
        this.fuelType = fuelType;
    }

    // Override start method
    @Override
    public void start() {
        System.out.println("The " + brand + " car's engine is now running.");
    }

    // Additional Car method
    public void honk() {
        System.out.println("Beep! Beep!");
    }

    // Display car-specific info
    @Override
    public void displayInfo() {
        super.displayInfo(); // Reuse Vehicle method
        System.out.println("Doors: " + doors + ", Fuel Type: " + fuelType);
    }
}

// -----------------------------
// Subclass: ElectricCar (inherits from Car)
// -----------------------------
class ElectricCar extends Car {
    private int batteryCapacity; // in kWh
    private int range;           // in kilometers

    // Constructor reuses Car constructor with super()
    public ElectricCar(String brand, int year, double mileage, int doors, int batteryCapacity, int range) {
        super(brand, year, mileage, doors, "Electric");
        this.batteryCapacity = batteryCapacity;
        this.range = range;
    }

    // Override start method for electric behavior
    @Override
    public void start() {
        System.out.println("The " + brand + " electric car powers on silently. Ready to drive!");
    }

    // Additional ElectricCar method
    public void charge() {
        System.out.println("Charging the " + brand + " electric car (" + batteryCapacity + " kWh battery)...");
    }

    // Display extended ElectricCar info
    @Override
    public void displayInfo() {
        super.displayInfo(); // Reuse Car displayInfo
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh, Range: " + range + " km");
    }
}

// -----------------------------
// Main Class: Test the Hierarchy
// -----------------------------
public class ElectricCarExample {
    public static void main(String[] args) {
        // Create a Vehicle
        Vehicle vehicle = new Vehicle("Generic", 2015, 120000);
        vehicle.displayInfo();
        vehicle.start();
        vehicle.stop();

        System.out.println("\n---------------------------");

        // Create a Car
        Car car = new Car("Toyota", 2020, 45000, 4, "Gasoline");
        car.displayInfo();
        car.start();
        car.honk();
        car.stop();

        System.out.println("\n---------------------------");

        // Create an ElectricCar
        ElectricCar tesla = new ElectricCar("Tesla", 2023, 15000, 4, 75, 350);
        tesla.displayInfo();
        tesla.start();
        tesla.charge();
        tesla.stop();
    }
}
