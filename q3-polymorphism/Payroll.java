// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 3: Polymorphism (Staff Payroll) - Payroll class

import java.util.Locale;

public class Payroll {

    private static final double DEFAULT_BONUS_PERCENT = 10;

    // Adds up the pay of every employee in the array
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();  // the right calculatePay() runs for each object
        }
        return total;
    }

    // Bonus of 10% of the employee's pay
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, DEFAULT_BONUS_PERCENT);
    }

    // Bonus of the given percent of the employee's pay (15 means 15%)
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    // Uses instanceof pattern matching to describe each kind of employee
    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return String.format(Locale.US, "%s sold GHS %.2f worth of goods.",
                    e.getName(), c.getSalesTotal());
        } else {
            return String.format(Locale.US, "%s is on a fixed amount of GHS %.2f.",
                    e.getName(), e.calculatePay());
        }
    }
}