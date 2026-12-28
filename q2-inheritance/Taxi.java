// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 2: Inheritance (Vehicles) - Taxi class

public class Taxi extends Vehicle {

    private static final int TAXI_CAPACITY = 4;
    private static final double AC_SURCHARGE = 0.20;

    private final boolean airConditioned;

    // A taxi always has 4 seats, so the capacity is not a parameter
    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        // Start with the normal Vehicle fare, then add 20% for air-conditioning
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare + fare * AC_SURCHARGE;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}