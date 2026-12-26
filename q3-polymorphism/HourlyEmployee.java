// Name: Acheampong Jozzy Akua | Student ID: 22440801 | Question: Q3 - Polymorphism

public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160.0) {
            return hourlyRate * hoursWorked;
        }
        return hourlyRate * 160.0 + hourlyRate * 1.5 * (hoursWorked - 160.0);
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
