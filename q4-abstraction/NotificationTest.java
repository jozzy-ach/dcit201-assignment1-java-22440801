// Name: Acheampong Jozzy Akua | Student ID: 22440801 | Question: Q4 - Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "This is a long SMS message containing more than 160 characters. "
                + "It should be charged for two complete or partial SMS blocks because "
                + "the total length is greater than 160 characters.";

        service.add(new SmsNotification("0241234567", "Lecture starts at 9 AM."));
        service.add(new EmailNotification("ama@example.com", "Submit the report today."));
        service.add(new PushNotification("tok_device1234", "New campus notice."));
        service.add(new SmsNotification("12345", "Invalid SMS recipient."));
        service.add(new SmsNotification("0507654321", longSms));

        double totalCost = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", totalCost);
        service.scheduleAll("2026-12-27 08:30");
    }
}
