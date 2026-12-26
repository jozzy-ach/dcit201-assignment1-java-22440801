// Name: Acheampong Jozzy Akua | Student ID: 22440801 | Question: Q3 - Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "STF001", 3500.0),
            new HourlyEmployee("Kojo Boateng", "STF002", 30.0, 170.0),
            new CommissionEmployee("Akua Owusu", "STF003", 2500.0, 12000.0, 0.05),
            new Intern("Yaw Asare", "STF004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for Kojo: GHS %.2f%n",
                Payroll.calculateBonus(staff[1]));
        System.out.printf("15%% bonus for Kojo: GHS %.2f%n",
                Payroll.calculateBonus(staff[1], 15.0));

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
