// Name: Acheampong Jozzy Akua | Student ID: 22440801 | Question: Q3 - Polymorphism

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

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return staffId + " | " + name + " | " + getRole()
                + " | Pay: GHS " + String.format("%.2f", calculatePay());
    }
}
