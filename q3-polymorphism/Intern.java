// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 3: Polymorphism (Staff Payroll) - Intern class

public class Intern extends Employee {

    private static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    // calculatePay() is inherited: the stipend is the pay

    @Override
    public String getRole() {
        return "Intern";
    }
}