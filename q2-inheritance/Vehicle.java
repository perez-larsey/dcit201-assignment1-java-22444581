// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 2: Inheritance (Vehicles) - Vehicle class

public class Vehicle {

    public static final double RATE_PER_KM = 1.50;

    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    // final: subclasses cannot change how the registration number is returned
    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }
}