// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 3: Polymorphism (Staff Payroll) - test program

import java.util.Locale;

public class PayrollTest {

    public static void main(String[] args) {
        // One of each type, stored in a single Employee[] array
        Employee[] staff = {
            new Employee("Kim Berry", "S001", 3000.0),
            new HourlyEmployee("Tilly Green", "H001", 20.0, 170),
            new CommissionEmployee("Sol Kish", "C001", 1000.0, 8000.0, 0.05),
            new Intern("Lilly Hathe", "I001")
        };

        System.out.println("=== Employees ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println();
        System.out.println("=== Total payroll ===");
        System.out.printf(Locale.US, "GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println();
        System.out.println("=== Bonus for Tilly Green ===");
        Employee tilly = staff[1];
        System.out.printf(Locale.US, "10%% bonus, calculateBonus(e): GHS %.2f%n",
                Payroll.calculateBonus(tilly));
        System.out.printf(Locale.US, "15%% bonus, calculateBonus(e, 15): GHS %.2f%n",
                Payroll.calculateBonus(tilly, 15));

        System.out.println();
        System.out.println("=== Describe ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}