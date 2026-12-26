// Name: Acheampong Jozzy Akua | Student ID: 22440801 | Question: Q1 - Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Boateng", "0507654321", "4321");

        System.out.println("Valid deposit: " + ama.deposit(1500.0));
        System.out.println("Invalid deposit: " + ama.deposit(0.0));
        System.out.println("Wrong-PIN withdrawal: " + ama.withdraw(200.0, "9999"));
        System.out.println("Successful withdrawal: " + ama.withdraw(300.0, "1234"));
        System.out.println("Transfer: " + ama.transfer(kojo, 200.0, "1234"));
        System.out.println("Withdrawal larger than balance: " + ama.withdraw(2000.0, "1234"));
        System.out.println("Withdrawal breaking daily limit: " + ama.withdraw(5000.0, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "5678"));

        try {
            new MoMoWallet("Invalid User", "123456789", "1234");
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid phone caught: " + error.getMessage());
        }

        System.out.println("\nAma: " + ama);
        System.out.println("Kojo: " + kojo);
    }
}
