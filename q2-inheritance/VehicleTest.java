// Name: Acheampong Jozzy Akua | Student ID: 22440801 | Question: Q2 - Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 2.50, "Circle-Madina"),
            new Taxi("GR-5678-25", 8.00, true),
            new IntercityBus("GT-4321-26", 45, 100.00, "STC"),
            new VipBus("GT-8765-27", 50, 120.00, "VIP Express", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.printf("%s | Fare for 20 km: GHS %.2f%n",
                    vehicle.getDetails(), vehicle.calculateFare(20.0));
        }
    }
}
