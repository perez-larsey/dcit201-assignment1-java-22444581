// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 2: Inheritance (Vehicles) - IntercityBus class

public class IntercityBus extends Vehicle {

    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    // calculateFare() is not overridden here, so the Vehicle fare is used

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}