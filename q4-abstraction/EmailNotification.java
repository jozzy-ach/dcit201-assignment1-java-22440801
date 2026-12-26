// Name: Acheampong Jozzy Akua | Student ID: 22440801 | Question: Q4 - Abstraction

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }

        int atIndex = getRecipient().indexOf('@');
        int dotIndex = getRecipient().indexOf('.', atIndex + 1);
        return atIndex > 0 && dotIndex > atIndex + 1
                && dotIndex < getRecipient().length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled Email to " + getRecipient() + " at " + dateTime;
    }
}
