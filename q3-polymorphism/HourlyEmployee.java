// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 3: Polymorphism (Staff Payroll) - HourlyEmployee class

public class HourlyEmployee extends Employee {

    private static final int NORMAL_HOURS = 160;
    private static final double OVERTIME_MULTIPLIER = 1.5;

    private final double hourlyRate;
    private final int hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, int hoursWorked) {
        super(name, staffId, 0.0);  // hourly staff have no monthly salary
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        int normalHours = Math.min(hoursWorked, NORMAL_HOURS);
        int extraHours = Math.max(hoursWorked - NORMAL_HOURS, 0);
        return normalHours * hourlyRate + extraHours * hourlyRate * OVERTIME_MULTIPLIER;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}