// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 3: Polymorphism (Staff Payroll) - Employee class

import java.util.Locale;

public class Employee {

    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    // Subclasses override this when they are paid differently
    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        // Calls getRole() and calculatePay(), so each subclass shows its own role and pay
        return String.format(Locale.US, "%s | %s | %s | GHS %.2f",
                staffId, name, getRole(), calculatePay());
    }
}